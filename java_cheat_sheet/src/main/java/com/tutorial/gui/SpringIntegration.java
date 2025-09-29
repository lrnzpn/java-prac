package com.tutorial.gui;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * This class demonstrates how to integrate Spring Framework with GUI applications.
 * It shows how to use Spring's dependency injection with Swing components.
 */
@SpringBootApplication
public class SpringIntegration {

    public static void main(String[] args) {
        // Launch Spring application
        ConfigurableApplicationContext context = SpringApplication.run(SpringIntegration.class, args);
        
        // Use SwingUtilities to ensure GUI runs on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            // Get our main frame from the Spring context
            MainFrame mainFrame = context.getBean(MainFrame.class);
            mainFrame.setVisible(true);
        });
    }
    
    /**
     * Define a service bean that will be injected into our GUI components
     */
    @Bean
    public UserService userService() {
        return new UserServiceImpl();
    }
    
    /**
     * Define a data repository bean
     */
    @Bean
    public UserRepository userRepository() {
        return new InMemoryUserRepository();
    }
}

/**
 * Main application frame managed by Spring
 */
@Component
class MainFrame extends JFrame {
    
    private final UserService userService;
    
    // Constructor injection of UserService
    public MainFrame(UserService userService) {
        this.userService = userService;
        initializeUI();
    }
    
    private void initializeUI() {
        setTitle("Spring-Managed Swing Application");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Create tabbed pane
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("User Management", createUserPanel());
        tabbedPane.addTab("About", createAboutPanel());
        
        getContentPane().add(tabbedPane);
    }
    
    private JPanel createUserPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Form panel
        JPanel formPanel = new JPanel(new GridLayout(3, 2, 5, 5));
        
        JLabel idLabel = new JLabel("User ID:");
        JTextField idField = new JTextField();
        
        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField();
        
        JLabel emailLabel = new JLabel("Email:");
        JTextField emailField = new JTextField();
        
        formPanel.add(idLabel);
        formPanel.add(idField);
        formPanel.add(nameLabel);
        formPanel.add(nameField);
        formPanel.add(emailLabel);
        formPanel.add(emailField);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        
        JButton createButton = new JButton("Create");
        JButton findButton = new JButton("Find");
        JButton updateButton = new JButton("Update");
        JButton deleteButton = new JButton("Delete");
        
        buttonPanel.add(createButton);
        buttonPanel.add(findButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        
        // Result area
        JTextArea resultArea = new JTextArea(10, 40);
        resultArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(resultArea);
        
        // Add components to the main panel
        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(buttonPanel, BorderLayout.CENTER);
        panel.add(scrollPane, BorderLayout.SOUTH);
        
        // Add action listeners
        createButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(idField.getText());
                    String name = nameField.getText();
                    String email = emailField.getText();
                    
                    User user = new User(id, name, email);
                    userService.createUser(user);
                    
                    resultArea.setText("User created successfully:\n" + user);
                } catch (NumberFormatException ex) {
                    resultArea.setText("Error: Invalid ID format. Please enter a number.");
                } catch (Exception ex) {
                    resultArea.setText("Error: " + ex.getMessage());
                }
            }
        });
        
        findButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(idField.getText());
                    User user = userService.findUserById(id);
                    
                    if (user != null) {
                        nameField.setText(user.getName());
                        emailField.setText(user.getEmail());
                        resultArea.setText("User found:\n" + user);
                    } else {
                        resultArea.setText("User not found with ID: " + id);
                    }
                } catch (NumberFormatException ex) {
                    resultArea.setText("Error: Invalid ID format. Please enter a number.");
                } catch (Exception ex) {
                    resultArea.setText("Error: " + ex.getMessage());
                }
            }
        });
        
        updateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(idField.getText());
                    String name = nameField.getText();
                    String email = emailField.getText();
                    
                    User user = new User(id, name, email);
                    boolean updated = userService.updateUser(user);
                    
                    if (updated) {
                        resultArea.setText("User updated successfully:\n" + user);
                    } else {
                        resultArea.setText("User not found with ID: " + id);
                    }
                } catch (NumberFormatException ex) {
                    resultArea.setText("Error: Invalid ID format. Please enter a number.");
                } catch (Exception ex) {
                    resultArea.setText("Error: " + ex.getMessage());
                }
            }
        });
        
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(idField.getText());
                    boolean deleted = userService.deleteUser(id);
                    
                    if (deleted) {
                        nameField.setText("");
                        emailField.setText("");
                        resultArea.setText("User deleted successfully with ID: " + id);
                    } else {
                        resultArea.setText("User not found with ID: " + id);
                    }
                } catch (NumberFormatException ex) {
                    resultArea.setText("Error: Invalid ID format. Please enter a number.");
                } catch (Exception ex) {
                    resultArea.setText("Error: " + ex.getMessage());
                }
            }
        });
        
        return panel;
    }
    
    private JPanel createAboutPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Spring Integration with Swing");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        
        JTextArea infoArea = new JTextArea();
        infoArea.setEditable(false);
        infoArea.setLineWrap(true);
        infoArea.setWrapStyleWord(true);
        infoArea.setFont(new Font("Arial", Font.PLAIN, 14));
        infoArea.setText(
            "This application demonstrates how to integrate Spring Framework with a Swing GUI application.\n\n" +
            "Key concepts demonstrated:\n" +
            "- Using Spring Boot to bootstrap the application\n" +
            "- Dependency injection in Swing components\n" +
            "- Service and repository pattern\n" +
            "- Separation of concerns\n\n" +
            "The application uses Spring's @Component annotation to manage the JFrame and injects " +
            "the UserService using constructor injection. The UserService is defined as a Spring bean " +
            "and uses the UserRepository to perform CRUD operations."
        );
        
        JScrollPane scrollPane = new JScrollPane(infoArea);
        
        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
}

/**
 * User model class
 */
class User {
    private int id;
    private String name;
    private String email;
    
    public User(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }
    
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
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    @Override
    public String toString() {
        return "User{id=" + id + ", name='" + name + "', email='" + email + "'}";
    }
}

/**
 * User service interface
 */
interface UserService {
    void createUser(User user);
    User findUserById(int id);
    boolean updateUser(User user);
    boolean deleteUser(int id);
}

/**
 * User service implementation
 */
class UserServiceImpl implements UserService {
    
    private UserRepository userRepository;
    
    // Constructor injection
    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    
    // Default constructor for when we create it manually
    public UserServiceImpl() {
        this.userRepository = new InMemoryUserRepository();
    }
    
    @Override
    public void createUser(User user) {
        // Add validation logic here
        if (user.getName() == null || user.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("User name cannot be empty");
        }
        if (user.getEmail() == null || user.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("User email cannot be empty");
        }
        
        userRepository.save(user);
    }
    
    @Override
    public User findUserById(int id) {
        return userRepository.findById(id);
    }
    
    @Override
    public boolean updateUser(User user) {
        // Add validation logic here
        if (user.getName() == null || user.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("User name cannot be empty");
        }
        if (user.getEmail() == null || user.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("User email cannot be empty");
        }
        
        return userRepository.update(user);
    }
    
    @Override
    public boolean deleteUser(int id) {
        return userRepository.delete(id);
    }
}

/**
 * User repository interface
 */
interface UserRepository {
    void save(User user);
    User findById(int id);
    boolean update(User user);
    boolean delete(int id);
}

/**
 * In-memory implementation of the user repository
 */
class InMemoryUserRepository implements UserRepository {
    
    private java.util.Map<Integer, User> users = new java.util.HashMap<>();
    
    @Override
    public void save(User user) {
        users.put(user.getId(), user);
    }
    
    @Override
    public User findById(int id) {
        return users.get(id);
    }
    
    @Override
    public boolean update(User user) {
        if (users.containsKey(user.getId())) {
            users.put(user.getId(), user);
            return true;
        }
        return false;
    }
    
    @Override
    public boolean delete(int id) {
        return users.remove(id) != null;
    }
}
