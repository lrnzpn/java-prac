package com.tutorial.projects;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * To-Do List Application
 * 
 * This application demonstrates a simple To-Do List manager using:
 * - Java Swing for the GUI
 * - Spring Framework for dependency injection
 * - MVC pattern for separation of concerns
 */
@SpringBootApplication
public class TodoListApp {

    public static void main(String[] args) {
        // Launch Spring application with headless mode disabled
        System.setProperty("java.awt.headless", "false");
        ConfigurableApplicationContext context = SpringApplication.run(TodoListApp.class, args);
        
        // Use SwingUtilities to ensure GUI runs on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            TodoFrame todoFrame = context.getBean(TodoFrame.class);
            todoFrame.setVisible(true);
        });
    }
}

/**
 * The main frame of the application
 */
@Component
class TodoFrame extends JFrame {
    
    private final TodoService todoService;
    private TodoTableModel tableModel;
    private JTable todoTable;
    private JTextField titleField;
    private JTextArea descriptionArea;
    private JComboBox<String> priorityComboBox;
    private JTextField dueDateField;
    private JCheckBox completedCheckBox;
    private JButton addButton;
    private JButton updateButton;
    private JButton deleteButton;
    private JButton clearButton;
    
    // Constructor injection of TodoService
    public TodoFrame(TodoService todoService) {
        this.todoService = todoService;
        initializeUI();
        loadTodos();
    }
    
    private void initializeUI() {
        setTitle("To-Do List Application");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Create the main panel with border layout
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Create the form panel
        JPanel formPanel = createFormPanel();
        
        // Create the table panel
        JPanel tablePanel = createTablePanel();
        
        // Create the button panel
        JPanel buttonPanel = createButtonPanel();
        
        // Add panels to the main panel
        mainPanel.add(formPanel, BorderLayout.NORTH);
        mainPanel.add(tablePanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        // Add the main panel to the frame
        getContentPane().add(mainPanel);
        
        // Add action listeners
        setupActionListeners();
    }
    
    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Task Details"));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Title
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(new JLabel("Title:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        titleField = new JTextField(20);
        panel.add(titleField, gbc);
        
        // Description
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.0;
        panel.add(new JLabel("Description:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        descriptionArea = new JTextArea(3, 20);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        JScrollPane descScrollPane = new JScrollPane(descriptionArea);
        panel.add(descScrollPane, gbc);
        
        // Priority
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.0;
        panel.add(new JLabel("Priority:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        String[] priorities = {"Low", "Medium", "High"};
        priorityComboBox = new JComboBox<>(priorities);
        panel.add(priorityComboBox, gbc);
        
        // Due Date
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0.0;
        panel.add(new JLabel("Due Date (yyyy-MM-dd):"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        dueDateField = new JTextField(10);
        dueDateField.setText(LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE));
        panel.add(dueDateField, gbc);
        
        // Completed
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.weightx = 0.0;
        panel.add(new JLabel("Completed:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        completedCheckBox = new JCheckBox();
        panel.add(completedCheckBox, gbc);
        
        return panel;
    }
    
    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Tasks"));
        
        // Create the table model
        tableModel = new TodoTableModel();
        
        // Create the table
        todoTable = new JTable(tableModel);
        todoTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        todoTable.setAutoCreateRowSorter(true);
        
        // Add the table to a scroll pane
        JScrollPane scrollPane = new JScrollPane(todoTable);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        
        addButton = new JButton("Add Task");
        updateButton = new JButton("Update Task");
        deleteButton = new JButton("Delete Task");
        clearButton = new JButton("Clear Form");
        
        panel.add(addButton);
        panel.add(updateButton);
        panel.add(deleteButton);
        panel.add(clearButton);
        
        return panel;
    }
    
    private void setupActionListeners() {
        // Add button
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Todo todo = getTodoFromForm();
                    todoService.addTodo(todo);
                    loadTodos();
                    clearForm();
                    JOptionPane.showMessageDialog(TodoFrame.this, 
                            "Task added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(TodoFrame.this, 
                            "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        // Update button
        updateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = todoTable.getSelectedRow();
                if (selectedRow >= 0) {
                    int modelRow = todoTable.convertRowIndexToModel(selectedRow);
                    Todo todo = getTodoFromForm();
                    todo.setId(tableModel.getTodoAt(modelRow).getId());
                    todoService.updateTodo(todo);
                    loadTodos();
                    clearForm();
                    JOptionPane.showMessageDialog(TodoFrame.this, 
                            "Task updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(TodoFrame.this, 
                            "Please select a task to update.", "Warning", JOptionPane.WARNING_MESSAGE);
                }
            }
        });
        
        // Delete button
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = todoTable.getSelectedRow();
                if (selectedRow >= 0) {
                    int modelRow = todoTable.convertRowIndexToModel(selectedRow);
                    int id = tableModel.getTodoAt(modelRow).getId();
                    int confirm = JOptionPane.showConfirmDialog(TodoFrame.this, 
                            "Are you sure you want to delete this task?", 
                            "Confirm Delete", JOptionPane.YES_NO_OPTION);
                    if (confirm == JOptionPane.YES_OPTION) {
                        todoService.deleteTodo(id);
                        loadTodos();
                        clearForm();
                        JOptionPane.showMessageDialog(TodoFrame.this, 
                                "Task deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(TodoFrame.this, 
                            "Please select a task to delete.", "Warning", JOptionPane.WARNING_MESSAGE);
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
        
        // Table selection listener
        todoTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = todoTable.getSelectedRow();
                if (selectedRow >= 0) {
                    int modelRow = todoTable.convertRowIndexToModel(selectedRow);
                    Todo todo = tableModel.getTodoAt(modelRow);
                    populateForm(todo);
                }
            }
        });
    }
    
    private Todo getTodoFromForm() {
        String title = titleField.getText().trim();
        if (title.isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }
        
        String description = descriptionArea.getText().trim();
        String priority = (String) priorityComboBox.getSelectedItem();
        
        LocalDate dueDate;
        try {
            dueDate = LocalDate.parse(dueDateField.getText().trim());
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid date format. Use yyyy-MM-dd");
        }
        
        boolean completed = completedCheckBox.isSelected();
        
        return new Todo(0, title, description, priority, dueDate, completed);
    }
    
    private void populateForm(Todo todo) {
        titleField.setText(todo.getTitle());
        descriptionArea.setText(todo.getDescription());
        priorityComboBox.setSelectedItem(todo.getPriority());
        dueDateField.setText(todo.getDueDate().format(DateTimeFormatter.ISO_LOCAL_DATE));
        completedCheckBox.setSelected(todo.isCompleted());
    }
    
    private void clearForm() {
        titleField.setText("");
        descriptionArea.setText("");
        priorityComboBox.setSelectedIndex(0);
        dueDateField.setText(LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE));
        completedCheckBox.setSelected(false);
        todoTable.clearSelection();
    }
    
    private void loadTodos() {
        List<Todo> todos = todoService.getAllTodos();
        tableModel.setTodos(todos);
    }
    
    /**
     * Table model for the Todo list
     */
    private class TodoTableModel extends AbstractTableModel {
        
        private final String[] columnNames = {"ID", "Title", "Description", "Priority", "Due Date", "Completed"};
        private List<Todo> todos = new ArrayList<>();
        
        public void setTodos(List<Todo> todos) {
            this.todos = new ArrayList<>(todos);
            fireTableDataChanged();
        }
        
        public Todo getTodoAt(int rowIndex) {
            return todos.get(rowIndex);
        }
        
        @Override
        public int getRowCount() {
            return todos.size();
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
            Todo todo = todos.get(rowIndex);
            switch (columnIndex) {
                case 0: return todo.getId();
                case 1: return todo.getTitle();
                case 2: return todo.getDescription();
                case 3: return todo.getPriority();
                case 4: return todo.getDueDate().format(DateTimeFormatter.ISO_LOCAL_DATE);
                case 5: return todo.isCompleted();
                default: return null;
            }
        }
        
        @Override
        public Class<?> getColumnClass(int columnIndex) {
            if (columnIndex == 5) {
                return Boolean.class;
            }
            return String.class;
        }
    }
}

/**
 * Todo entity class
 */
class Todo {
    private int id;
    private String title;
    private String description;
    private String priority;
    private LocalDate dueDate;
    private boolean completed;
    
    public Todo(int id, String title, String description, String priority, LocalDate dueDate, boolean completed) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.dueDate = dueDate;
        this.completed = completed;
    }
    
    // Getters and setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getPriority() {
        return priority;
    }
    
    public void setPriority(String priority) {
        this.priority = priority;
    }
    
    public LocalDate getDueDate() {
        return dueDate;
    }
    
    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
    
    public boolean isCompleted() {
        return completed;
    }
    
    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
    
    @Override
    public String toString() {
        return "Todo{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", priority='" + priority + '\'' +
                ", dueDate=" + dueDate +
                ", completed=" + completed +
                '}';
    }
}

/**
 * Todo service interface
 */
interface TodoService {
    List<Todo> getAllTodos();
    Todo getTodoById(int id);
    void addTodo(Todo todo);
    void updateTodo(Todo todo);
    void deleteTodo(int id);
    List<Todo> findByCompleted(boolean completed);
}

/**
 * Todo service implementation
 */
@Service
class TodoServiceImpl implements TodoService {
    
    private final TodoRepository todoRepository;
    
    // Constructor injection
    public TodoServiceImpl(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }
    
    @Override
    public List<Todo> getAllTodos() {
        return todoRepository.findAll();
    }
    
    @Override
    public Todo getTodoById(int id) {
        return todoRepository.findById(id);
    }
    
    @Override
    public void addTodo(Todo todo) {
        todoRepository.save(todo);
    }
    
    @Override
    public void updateTodo(Todo todo) {
        todoRepository.update(todo);
    }
    
    @Override
    public void deleteTodo(int id) {
        todoRepository.delete(id);
    }
    
    @Override
    public List<Todo> findByCompleted(boolean completed) {
        return todoRepository.findAll().stream()
                .filter(todo -> todo.isCompleted() == completed)
                .collect(Collectors.toList());
    }
}

/**
 * Todo repository interface
 */
interface TodoRepository {
    List<Todo> findAll();
    Todo findById(int id);
    void save(Todo todo);
    void update(Todo todo);
    void delete(int id);
}

/**
 * In-memory implementation of the todo repository
 */
@Repository
class InMemoryTodoRepository implements TodoRepository {
    
    private final List<Todo> todos = new ArrayList<>();
    private int nextId = 1;
    
    // Initialize with some sample data
    public InMemoryTodoRepository() {
        todos.add(new Todo(nextId++, "Complete Java tutorial", 
                "Finish the Spring GUI tutorial", "High", 
                LocalDate.now().plusDays(1), false));
        todos.add(new Todo(nextId++, "Buy groceries", 
                "Milk, eggs, bread, and vegetables", "Medium", 
                LocalDate.now().plusDays(2), false));
        todos.add(new Todo(nextId++, "Pay bills", 
                "Electricity and water bills", "High", 
                LocalDate.now().plusDays(5), false));
    }
    
    @Override
    public List<Todo> findAll() {
        return new ArrayList<>(todos);
    }
    
    @Override
    public Todo findById(int id) {
        return todos.stream()
                .filter(todo -> todo.getId() == id)
                .findFirst()
                .orElse(null);
    }
    
    @Override
    public void save(Todo todo) {
        todo.setId(nextId++);
        todos.add(todo);
    }
    
    @Override
    public void update(Todo todo) {
        for (int i = 0; i < todos.size(); i++) {
            if (todos.get(i).getId() == todo.getId()) {
                todos.set(i, todo);
                return;
            }
        }
    }
    
    @Override
    public void delete(int id) {
        todos.removeIf(todo -> todo.getId() == id);
    }
}
