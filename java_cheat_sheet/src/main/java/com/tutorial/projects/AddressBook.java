package com.tutorial.projects;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Address Book Application
 * 
 * This application demonstrates an address book manager using:
 * - Java Swing for the GUI
 * - Spring Framework for dependency injection
 * - MVC pattern for separation of concerns
 * - File I/O for data persistence
 */
@SpringBootApplication
public class AddressBook {

    public static void main(String[] args) {
        // Launch Spring application with headless mode disabled
        System.setProperty("java.awt.headless", "false");
        ConfigurableApplicationContext context = SpringApplication.run(AddressBook.class, args);
        
        // Use SwingUtilities to ensure GUI runs on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            AddressBookFrame addressBookFrame = context.getBean(AddressBookFrame.class);
            addressBookFrame.setVisible(true);
        });
    }
    
    @Bean
    public String dataFilePath() {
        return System.getProperty("user.home") + File.separator + "addressbook.dat";
    }
}

/**
 * The main frame of the address book application
 */
@Component
class AddressBookFrame extends JFrame {
    
    private final ContactService contactService;
    
    private JTable contactTable;
    private ContactTableModel tableModel;
    private TableRowSorter<ContactTableModel> sorter;
    
    private JTextField searchField;
    private JTextField nameField;
    private JTextField phoneField;
    private JTextField emailField;
    private JTextArea addressArea;
    private JTextField cityField;
    private JTextField stateField;
    private JTextField zipField;
    private JComboBox<String> categoryComboBox;
    
    private JButton addButton;
    private JButton updateButton;
    private JButton deleteButton;
    private JButton clearButton;
    private JButton importButton;
    private JButton exportButton;
    
    // Constructor injection of ContactService
    public AddressBookFrame(ContactService contactService) {
        this.contactService = contactService;
        initializeUI();
        loadContacts();
    }
    
    private void initializeUI() {
        setTitle("Address Book");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Create the main panel with border layout
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        // Create the search panel
        JPanel searchPanel = createSearchPanel();
        
        // Create the table panel
        JPanel tablePanel = createTablePanel();
        
        // Create the form panel
        JPanel formPanel = createFormPanel();
        
        // Create the button panel
        JPanel buttonPanel = createButtonPanel();
        
        // Add panels to the main panel
        mainPanel.add(searchPanel, BorderLayout.NORTH);
        
        // Create a split pane for the table and form
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, tablePanel, formPanel);
        splitPane.setDividerLocation(400);
        mainPanel.add(splitPane, BorderLayout.CENTER);
        
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        // Add the main panel to the frame
        getContentPane().add(mainPanel);
        
        // Add action listeners
        setupActionListeners();
    }
    
    private JPanel createSearchPanel() {
        JPanel panel = new JPanel(new BorderLayout(5, 0));
        panel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        
        JLabel searchLabel = new JLabel("Search:");
        searchField = new JTextField();
        
        panel.add(searchLabel, BorderLayout.WEST);
        panel.add(searchField, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Contacts"));
        
        // Create the table model
        tableModel = new ContactTableModel();
        
        // Create the table
        contactTable = new JTable(tableModel);
        contactTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Create the sorter
        sorter = new TableRowSorter<>(tableModel);
        contactTable.setRowSorter(sorter);
        
        // Add the table to a scroll pane
        JScrollPane scrollPane = new JScrollPane(contactTable);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Contact Details"));
        
        JPanel formFieldsPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Name
        gbc.gridx = 0;
        gbc.gridy = 0;
        formFieldsPanel.add(new JLabel("Name:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        nameField = new JTextField(20);
        formFieldsPanel.add(nameField, gbc);
        
        // Phone
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.0;
        formFieldsPanel.add(new JLabel("Phone:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        phoneField = new JTextField(20);
        formFieldsPanel.add(phoneField, gbc);
        
        // Email
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.0;
        formFieldsPanel.add(new JLabel("Email:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        emailField = new JTextField(20);
        formFieldsPanel.add(emailField, gbc);
        
        // Address
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0.0;
        formFieldsPanel.add(new JLabel("Address:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        addressArea = new JTextArea(3, 20);
        addressArea.setLineWrap(true);
        JScrollPane addressScrollPane = new JScrollPane(addressArea);
        formFieldsPanel.add(addressScrollPane, gbc);
        
        // City
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.weightx = 0.0;
        formFieldsPanel.add(new JLabel("City:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        cityField = new JTextField(20);
        formFieldsPanel.add(cityField, gbc);
        
        // State
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.weightx = 0.0;
        formFieldsPanel.add(new JLabel("State:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        stateField = new JTextField(20);
        formFieldsPanel.add(stateField, gbc);
        
        // Zip
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.weightx = 0.0;
        formFieldsPanel.add(new JLabel("Zip:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        zipField = new JTextField(20);
        formFieldsPanel.add(zipField, gbc);
        
        // Category
        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.weightx = 0.0;
        formFieldsPanel.add(new JLabel("Category:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        String[] categories = {"Family", "Friend", "Work", "Other"};
        categoryComboBox = new JComboBox<>(categories);
        formFieldsPanel.add(categoryComboBox, gbc);
        
        panel.add(formFieldsPanel, BorderLayout.NORTH);
        
        return panel;
    }
    
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        
        addButton = new JButton("Add Contact");
        updateButton = new JButton("Update Contact");
        deleteButton = new JButton("Delete Contact");
        clearButton = new JButton("Clear Form");
        importButton = new JButton("Import");
        exportButton = new JButton("Export");
        
        panel.add(addButton);
        panel.add(updateButton);
        panel.add(deleteButton);
        panel.add(clearButton);
        panel.add(importButton);
        panel.add(exportButton);
        
        return panel;
    }
    
    private void setupActionListeners() {
        // Add button
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Contact contact = getContactFromForm();
                    contactService.addContact(contact);
                    loadContacts();
                    clearForm();
                    JOptionPane.showMessageDialog(AddressBookFrame.this, 
                            "Contact added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(AddressBookFrame.this, 
                            "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        // Update button
        updateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = contactTable.getSelectedRow();
                if (selectedRow >= 0) {
                    int modelRow = contactTable.convertRowIndexToModel(selectedRow);
                    Contact contact = getContactFromForm();
                    contact.setId(tableModel.getContactAt(modelRow).getId());
                    contactService.updateContact(contact);
                    loadContacts();
                    clearForm();
                    JOptionPane.showMessageDialog(AddressBookFrame.this, 
                            "Contact updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(AddressBookFrame.this, 
                            "Please select a contact to update.", "Warning", JOptionPane.WARNING_MESSAGE);
                }
            }
        });
        
        // Delete button
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = contactTable.getSelectedRow();
                if (selectedRow >= 0) {
                    int modelRow = contactTable.convertRowIndexToModel(selectedRow);
                    int id = tableModel.getContactAt(modelRow).getId();
                    int confirm = JOptionPane.showConfirmDialog(AddressBookFrame.this, 
                            "Are you sure you want to delete this contact?", 
                            "Confirm Delete", JOptionPane.YES_NO_OPTION);
                    if (confirm == JOptionPane.YES_OPTION) {
                        contactService.deleteContact(id);
                        loadContacts();
                        clearForm();
                        JOptionPane.showMessageDialog(AddressBookFrame.this, 
                                "Contact deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(AddressBookFrame.this, 
                            "Please select a contact to delete.", "Warning", JOptionPane.WARNING_MESSAGE);
                }
            }
        });
        
        // Clear button
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearForm();
            }
        });
        
        // Import button
        importButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFileChooser fileChooser = new JFileChooser();
                int result = fileChooser.showOpenDialog(AddressBookFrame.this);
                if (result == JFileChooser.APPROVE_OPTION) {
                    File file = fileChooser.getSelectedFile();
                    try {
                        contactService.importContacts(file.getAbsolutePath());
                        loadContacts();
                        JOptionPane.showMessageDialog(AddressBookFrame.this, 
                                "Contacts imported successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(AddressBookFrame.this, 
                                "Error importing contacts: " + ex.getMessage(), 
                                "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });
        
        // Export button
        exportButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFileChooser fileChooser = new JFileChooser();
                int result = fileChooser.showSaveDialog(AddressBookFrame.this);
                if (result == JFileChooser.APPROVE_OPTION) {
                    File file = fileChooser.getSelectedFile();
                    try {
                        contactService.exportContacts(file.getAbsolutePath());
                        JOptionPane.showMessageDialog(AddressBookFrame.this, 
                                "Contacts exported successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(AddressBookFrame.this, 
                                "Error exporting contacts: " + ex.getMessage(), 
                                "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });
        
        // Table selection listener
        contactTable.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    int selectedRow = contactTable.getSelectedRow();
                    if (selectedRow >= 0) {
                        int modelRow = contactTable.convertRowIndexToModel(selectedRow);
                        Contact contact = tableModel.getContactAt(modelRow);
                        populateForm(contact);
                    }
                }
            }
        });
        
        // Search field listener
        searchField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                filterContacts();
            }
            
            @Override
            public void removeUpdate(DocumentEvent e) {
                filterContacts();
            }
            
            @Override
            public void changedUpdate(DocumentEvent e) {
                filterContacts();
            }
        });
    }
    
    private void filterContacts() {
        String text = searchField.getText().trim().toLowerCase();
        if (text.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(RowFilter.regexFilter("(?i)" + text));
        }
    }
    
    private Contact getContactFromForm() {
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        
        String phone = phoneField.getText().trim();
        String email = emailField.getText().trim();
        String address = addressArea.getText().trim();
        String city = cityField.getText().trim();
        String state = stateField.getText().trim();
        String zip = zipField.getText().trim();
        String category = (String) categoryComboBox.getSelectedItem();
        
        return new Contact(0, name, phone, email, address, city, state, zip, category);
    }
    
    private void populateForm(Contact contact) {
        nameField.setText(contact.getName());
        phoneField.setText(contact.getPhone());
        emailField.setText(contact.getEmail());
        addressArea.setText(contact.getAddress());
        cityField.setText(contact.getCity());
        stateField.setText(contact.getState());
        zipField.setText(contact.getZip());
        categoryComboBox.setSelectedItem(contact.getCategory());
    }
    
    private void clearForm() {
        nameField.setText("");
        phoneField.setText("");
        emailField.setText("");
        addressArea.setText("");
        cityField.setText("");
        stateField.setText("");
        zipField.setText("");
        categoryComboBox.setSelectedIndex(0);
        contactTable.clearSelection();
    }
    
    private void loadContacts() {
        List<Contact> contacts = contactService.getAllContacts();
        tableModel.setContacts(contacts);
    }
    
    /**
     * Table model for the contact list
     */
    private class ContactTableModel extends AbstractTableModel {
        
        private final String[] columnNames = {"Name", "Phone", "Email", "Category"};
        private List<Contact> contacts = new ArrayList<>();
        
        public void setContacts(List<Contact> contacts) {
            this.contacts = new ArrayList<>(contacts);
            fireTableDataChanged();
        }
        
        public Contact getContactAt(int rowIndex) {
            return contacts.get(rowIndex);
        }
        
        @Override
        public int getRowCount() {
            return contacts.size();
        }
        
        @Override
        public int getColumnCount() {
            return columnNames.length;
        }
        
        @Override
        public String getColumnName(int column) {
            return columnNames[column];
        }
        
        @Override
        public Object getValueAt(int rowIndex, int columnIndex) {
            Contact contact = contacts.get(rowIndex);
            switch (columnIndex) {
                case 0: return contact.getName();
                case 1: return contact.getPhone();
                case 2: return contact.getEmail();
                case 3: return contact.getCategory();
                default: return null;
            }
        }
    }
}

/**
 * Contact entity class
 */
class Contact implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private int id;
    private String name;
    private String phone;
    private String email;
    private String address;
    private String city;
    private String state;
    private String zip;
    private String category;
    
    public Contact(int id, String name, String phone, String email, 
                  String address, String city, String state, String zip, String category) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.address = address;
        this.city = city;
        this.state = state;
        this.zip = zip;
        this.category = category;
    }
    
    // Getters and setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getAddress() {
        return address;
    }
    
    public void setAddress(String address) {
        this.address = address;
    }
    
    public String getCity() {
        return city;
    }
    
    public void setCity(String city) {
        this.city = city;
    }
    
    public String getState() {
        return state;
    }
    
    public void setState(String state) {
        this.state = state;
    }
    
    public String getZip() {
        return zip;
    }
    
    public void setZip(String zip) {
        this.zip = zip;
    }
    
    public String getCategory() {
        return category;
    }
    
    public void setCategory(String category) {
        this.category = category;
    }
    
    @Override
    public String toString() {
        return "Contact{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", phone='" + phone + '\'' +
                ", email='" + email + '\'' +
                ", category='" + category + '\'' +
                '}';
    }
}

/**
 * Contact service interface
 */
interface ContactService {
    List<Contact> getAllContacts();
    Contact getContactById(int id);
    void addContact(Contact contact);
    void updateContact(Contact contact);
    void deleteContact(int id);
    List<Contact> findByCategory(String category);
    void importContacts(String filePath) throws IOException;
    void exportContacts(String filePath) throws IOException;
}

/**
 * Contact service implementation
 */
@Service
class ContactServiceImpl implements ContactService {
    
    private final ContactRepository contactRepository;
    
    // Constructor injection
    public ContactServiceImpl(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }
    
    @Override
    public List<Contact> getAllContacts() {
        return contactRepository.findAll();
    }
    
    @Override
    public Contact getContactById(int id) {
        return contactRepository.findById(id);
    }
    
    @Override
    public void addContact(Contact contact) {
        contactRepository.save(contact);
    }
    
    @Override
    public void updateContact(Contact contact) {
        contactRepository.update(contact);
    }
    
    @Override
    public void deleteContact(int id) {
        contactRepository.delete(id);
    }
    
    @Override
    public List<Contact> findByCategory(String category) {
        return contactRepository.findAll().stream()
                .filter(contact -> contact.getCategory().equals(category))
                .collect(Collectors.toList());
    }
    
    @Override
    public void importContacts(String filePath) throws IOException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
            List<Contact> contacts = (List<Contact>) ois.readObject();
            for (Contact contact : contacts) {
                contactRepository.save(contact);
            }
        } catch (ClassNotFoundException e) {
            throw new IOException("Invalid file format", e);
        }
    }
    
    @Override
    public void exportContacts(String filePath) throws IOException {
        List<Contact> contacts = contactRepository.findAll();
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(contacts);
        }
    }
}

/**
 * Contact repository interface
 */
interface ContactRepository {
    List<Contact> findAll();
    Contact findById(int id);
    void save(Contact contact);
    void update(Contact contact);
    void delete(int id);
    void saveAll();
    void loadAll();
}

/**
 * File-based implementation of the contact repository
 */
@Repository
class FileContactRepository implements ContactRepository {
    
    private final List<Contact> contacts = new ArrayList<>();
    private int nextId = 1;
    private final String dataFilePath;
    
    // Constructor injection of data file path
    public FileContactRepository(String dataFilePath) {
        this.dataFilePath = dataFilePath;
        loadAll();
        
        // If no contacts were loaded, add some sample data
        if (contacts.isEmpty()) {
            addSampleData();
        }
    }
    
    private void addSampleData() {
        contacts.add(new Contact(nextId++, "John Doe", "555-123-4567", "john.doe@example.com",
                "123 Main St", "Anytown", "CA", "12345", "Friend"));
        contacts.add(new Contact(nextId++, "Jane Smith", "555-987-6543", "jane.smith@example.com",
                "456 Oak Ave", "Somewhere", "NY", "67890", "Work"));
        contacts.add(new Contact(nextId++, "Bob Johnson", "555-555-5555", "bob.johnson@example.com",
                "789 Pine Rd", "Nowhere", "TX", "54321", "Family"));
        saveAll();
    }
    
    @Override
    public List<Contact> findAll() {
        return new ArrayList<>(contacts);
    }
    
    @Override
    public Contact findById(int id) {
        return contacts.stream()
                .filter(contact -> contact.getId() == id)
                .findFirst()
                .orElse(null);
    }
    
    @Override
    public void save(Contact contact) {
        contact.setId(nextId++);
        contacts.add(contact);
        saveAll();
    }
    
    @Override
    public void update(Contact contact) {
        for (int i = 0; i < contacts.size(); i++) {
            if (contacts.get(i).getId() == contact.getId()) {
                contacts.set(i, contact);
                saveAll();
                return;
            }
        }
    }
    
    @Override
    public void delete(int id) {
        contacts.removeIf(contact -> contact.getId() == id);
        saveAll();
    }
    
    @Override
    public void saveAll() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(dataFilePath))) {
            oos.writeObject(contacts);
        } catch (IOException e) {
            System.err.println("Error saving contacts: " + e.getMessage());
        }
    }
    
    @Override
    @SuppressWarnings("unchecked")
    public void loadAll() {
        File file = new File(dataFilePath);
        if (!file.exists()) {
            return;
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            List<Contact> loadedContacts = (List<Contact>) ois.readObject();
            contacts.clear();
            contacts.addAll(loadedContacts);
            
            // Find the highest ID to set nextId
            nextId = contacts.stream()
                    .map(Contact::getId)
                    .max(Comparator.naturalOrder())
                    .orElse(0) + 1;
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading contacts: " + e.getMessage());
        }
    }
}
