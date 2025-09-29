package com.tutorial.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * This class demonstrates the basics of Java Swing for GUI development.
 * It covers creating windows, adding components, and handling events.
 */
public class SwingBasics {

    public static void main(String[] args) {
        // Schedule a job for the event-dispatching thread to create and show the GUI
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                createAndShowGUI();
            }
        });
    }
    
    /**
     * Create and show the GUI
     */
    private static void createAndShowGUI() {
        System.out.println("Creating GUI...");
        
        // Basic window creation
        demonstrateBasicWindow();
        
        // Components demonstration
        demonstrateComponents();
        
        // Layout managers
        demonstrateLayouts();
        
        // Event handling
        demonstrateEventHandling();
    }
    
    /**
     * Demonstrates creating a basic Swing window
     */
    private static void demonstrateBasicWindow() {
        // Create the main window (JFrame)
        JFrame frame = new JFrame("Basic Swing Window");
        
        // Set the size of the window
        frame.setSize(400, 300);
        
        // Set the default close operation
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Center the window on the screen
        frame.setLocationRelativeTo(null);
        
        // Add a simple label
        JLabel label = new JLabel("Welcome to Java Swing!", JLabel.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 20));
        frame.getContentPane().add(label);
        
        // Make the window visible
        frame.setVisible(true);
    }
    
    /**
     * Demonstrates various Swing components
     */
    private static void demonstrateComponents() {
        // Create the main window
        JFrame frame = new JFrame("Swing Components");
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        
        // Create a panel with a border layout
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Create a panel for the top section
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        
        // Labels
        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField(20);
        
        topPanel.add(nameLabel);
        topPanel.add(nameField);
        
        // Create a panel for the center section
        JPanel centerPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        
        // Buttons
        JButton okButton = new JButton("OK");
        JButton cancelButton = new JButton("Cancel");
        
        // Checkbox
        JCheckBox checkBox = new JCheckBox("Subscribe to newsletter");
        
        // Radio buttons
        JRadioButton radioButton1 = new JRadioButton("Option 1", true);
        JRadioButton radioButton2 = new JRadioButton("Option 2");
        ButtonGroup radioGroup = new ButtonGroup();
        radioGroup.add(radioButton1);
        radioGroup.add(radioButton2);
        
        // Combo box (dropdown)
        String[] options = {"Select an option", "Option 1", "Option 2", "Option 3"};
        JComboBox<String> comboBox = new JComboBox<>(options);
        
        // Add components to the center panel
        centerPanel.add(checkBox);
        centerPanel.add(new JLabel()); // Empty cell
        centerPanel.add(radioButton1);
        centerPanel.add(radioButton2);
        centerPanel.add(new JLabel("Select an option:"));
        centerPanel.add(comboBox);
        centerPanel.add(okButton);
        centerPanel.add(cancelButton);
        
        // Create a panel for the bottom section
        JPanel bottomPanel = new JPanel(new BorderLayout());
        
        // Text area with scroll pane
        JTextArea textArea = new JTextArea(5, 30);
        textArea.setText("This is a text area.\nYou can write multiple lines of text here.");
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(textArea);
        
        bottomPanel.add(new JLabel("Comments:"), BorderLayout.NORTH);
        bottomPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Add all panels to the main panel
        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(centerPanel, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);
        
        // Add the main panel to the frame
        frame.getContentPane().add(panel);
        
        // Make the window visible
        frame.setVisible(true);
    }
    
    /**
     * Demonstrates various layout managers in Swing
     */
    private static void demonstrateLayouts() {
        // Create the main window
        JFrame frame = new JFrame("Layout Managers");
        frame.setSize(600, 500);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        
        // Create a tabbed pane to show different layouts
        JTabbedPane tabbedPane = new JTabbedPane();
        
        // 1. Flow Layout
        JPanel flowPanel = new JPanel(new FlowLayout());
        for (int i = 1; i <= 10; i++) {
            flowPanel.add(new JButton("Button " + i));
        }
        tabbedPane.addTab("Flow Layout", flowPanel);
        
        // 2. Border Layout
        JPanel borderPanel = new JPanel(new BorderLayout(10, 10));
        borderPanel.add(new JButton("North"), BorderLayout.NORTH);
        borderPanel.add(new JButton("South"), BorderLayout.SOUTH);
        borderPanel.add(new JButton("East"), BorderLayout.EAST);
        borderPanel.add(new JButton("West"), BorderLayout.WEST);
        borderPanel.add(new JButton("Center"), BorderLayout.CENTER);
        tabbedPane.addTab("Border Layout", borderPanel);
        
        // 3. Grid Layout
        JPanel gridPanel = new JPanel(new GridLayout(3, 3, 5, 5));
        for (int i = 1; i <= 9; i++) {
            gridPanel.add(new JButton("Button " + i));
        }
        tabbedPane.addTab("Grid Layout", gridPanel);
        
        // 4. Box Layout
        JPanel boxPanel = new JPanel();
        boxPanel.setLayout(new BoxLayout(boxPanel, BoxLayout.Y_AXIS));
        for (int i = 1; i <= 5; i++) {
            JButton button = new JButton("Button " + i);
            button.setAlignmentX(Component.CENTER_ALIGNMENT);
            boxPanel.add(button);
            boxPanel.add(Box.createRigidArea(new Dimension(0, 10))); // Add spacing
        }
        tabbedPane.addTab("Box Layout", boxPanel);
        
        // 5. GridBag Layout
        JPanel gridBagPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        
        // First row
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 0.5;
        gridBagPanel.add(new JButton("Button 1"), gbc);
        
        gbc.gridx = 1;
        gridBagPanel.add(new JButton("Button 2"), gbc);
        
        // Second row
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        gridBagPanel.add(new JButton("Button 3 (spans 2 columns)"), gbc);
        
        // Third row
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gridBagPanel.add(new JButton("Button 4"), gbc);
        
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 0.5;
        gbc.weighty = 1.0;
        gridBagPanel.add(new JButton("Button 5 (resizable)"), gbc);
        
        tabbedPane.addTab("GridBag Layout", gridBagPanel);
        
        // Add the tabbed pane to the frame
        frame.getContentPane().add(tabbedPane);
        
        // Make the window visible
        frame.setVisible(true);
    }
    
    /**
     * Demonstrates event handling in Swing
     */
    private static void demonstrateEventHandling() {
        // Create the main window
        JFrame frame = new JFrame("Event Handling");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        
        // Create a panel with a border layout
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Create components
        JTextField textField = new JTextField();
        JButton button = new JButton("Click Me");
        JLabel resultLabel = new JLabel("Enter text and click the button", JLabel.CENTER);
        
        // Add components to the panel
        panel.add(textField, BorderLayout.NORTH);
        panel.add(button, BorderLayout.CENTER);
        panel.add(resultLabel, BorderLayout.SOUTH);
        
        // Add event listener to the button using anonymous inner class
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String text = textField.getText();
                if (text.isEmpty()) {
                    resultLabel.setText("Please enter some text");
                } else {
                    resultLabel.setText("You entered: " + text);
                }
            }
        });
        
        // Alternative: Using lambda expression (Java 8+)
        // button.addActionListener(e -> {
        //     String text = textField.getText();
        //     if (text.isEmpty()) {
        //         resultLabel.setText("Please enter some text");
        //     } else {
        //         resultLabel.setText("You entered: " + text);
        //     }
        // });
        
        // Add the panel to the frame
        frame.getContentPane().add(panel);
        
        // Make the window visible
        frame.setVisible(true);
    }
}
