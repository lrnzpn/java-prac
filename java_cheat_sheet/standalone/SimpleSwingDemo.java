import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * A standalone Swing GUI demo that demonstrates basic Swing components and layouts.
 * 
 * To compile and run:
 * javac standalone/SimpleSwingDemo.java
 * java -cp standalone SimpleSwingDemo
 */
public class SimpleSwingDemo {
    private JFrame frame;
    private JTabbedPane tabbedPane;
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new SimpleSwingDemo().createAndShowGUI();
            }
        });
    }
    
    private void createAndShowGUI() {
        // Create the main window
        frame = new JFrame("Swing Components Demo");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 500);
        
        // Create tabbed pane
        tabbedPane = new JTabbedPane();
        
        // Add tabs
        tabbedPane.addTab("Basic Components", createBasicComponentsPanel());
        tabbedPane.addTab("Layouts", createLayoutsPanel());
        tabbedPane.addTab("Event Handling", createEventHandlingPanel());
        tabbedPane.addTab("Multiple Checkboxes", createMultipleCheckboxesPanel());
        tabbedPane.addTab("UI Interaction Log", createInteractionLogPanel());
        
        // Add tabbed pane to frame
        frame.add(tabbedPane);
        
        // Display the window
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
    
    private JPanel createBasicComponentsPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Labels
        JLabel titleLabel = new JLabel("Basic Swing Components");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Text components
        JTextField textField = new JTextField(20);
        textField.setMaximumSize(new Dimension(Integer.MAX_VALUE, textField.getPreferredSize().height));
        textField.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JPasswordField passwordField = new JPasswordField(20);
        passwordField.setMaximumSize(new Dimension(Integer.MAX_VALUE, passwordField.getPreferredSize().height));
        passwordField.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JTextArea textArea = new JTextArea(5, 20);
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Selection components
        JCheckBox checkBox = new JCheckBox("Check Box");
        checkBox.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JRadioButton radioButton1 = new JRadioButton("Option 1");
        JRadioButton radioButton2 = new JRadioButton("Option 2");
        ButtonGroup group = new ButtonGroup();
        group.add(radioButton1);
        group.add(radioButton2);
        
        JPanel radioPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        radioPanel.add(radioButton1);
        radioPanel.add(radioButton2);
        radioPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        String[] items = {"Item 1", "Item 2", "Item 3", "Item 4"};
        JComboBox<String> comboBox = new JComboBox<>(items);
        comboBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, comboBox.getPreferredSize().height));
        comboBox.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JList<String> list = new JList<>(items);
        JScrollPane listScrollPane = new JScrollPane(list);
        listScrollPane.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Buttons
        JButton button = new JButton("Click Me");
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Add a label to show interaction results
        JLabel resultLabel = new JLabel("Click the button to see results");
        resultLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        resultLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        
        // Add action listener to button
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                resultLabel.setText("Button clicked at: " + new java.util.Date());
                System.out.println("Button clicked in Basic Components tab");
            }
        });
        
        // Add listeners to components to demonstrate interaction
        textField.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                resultLabel.setText("Text entered: " + textField.getText());
                System.out.println("Text field: User entered '" + textField.getText() + "'");
            }
        });
        
        checkBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                resultLabel.setText("Checkbox is now: " + (checkBox.isSelected() ? "checked" : "unchecked"));
                System.out.println("Checkbox state changed to: " + (checkBox.isSelected() ? "checked" : "unchecked"));
            }
        });
        
        comboBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                resultLabel.setText("Selected item: " + comboBox.getSelectedItem());
                System.out.println("ComboBox: Selected '" + comboBox.getSelectedItem() + "'");
            }
        });
        
        // Add components to panel with spacing
        panel.add(titleLabel);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(new JLabel("Text Field:"));
        panel.add(textField);
        panel.add(Box.createRigidArea(new Dimension(0, 5)));
        panel.add(new JLabel("Password Field:"));
        panel.add(passwordField);
        panel.add(Box.createRigidArea(new Dimension(0, 5)));
        panel.add(new JLabel("Text Area:"));
        panel.add(scrollPane);
        panel.add(Box.createRigidArea(new Dimension(0, 5)));
        panel.add(checkBox);
        panel.add(Box.createRigidArea(new Dimension(0, 5)));
        panel.add(new JLabel("Radio Buttons:"));
        panel.add(radioPanel);
        panel.add(Box.createRigidArea(new Dimension(0, 5)));
        panel.add(new JLabel("Combo Box:"));
        panel.add(comboBox);
        panel.add(Box.createRigidArea(new Dimension(0, 5)));
        panel.add(new JLabel("List:"));
        panel.add(listScrollPane);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(button);
        panel.add(resultLabel);
        
        return panel;
    }
    
    private JPanel createLayoutsPanel() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JTabbedPane layoutTabs = new JTabbedPane();
        
        // Flow Layout
        JPanel flowPanel = new JPanel(new FlowLayout());
        for (int i = 1; i <= 10; i++) {
            flowPanel.add(new JButton("Button " + i));
        }
        layoutTabs.addTab("FlowLayout", flowPanel);
        
        // Border Layout
        JPanel borderPanel = new JPanel(new BorderLayout(10, 10));
        borderPanel.add(new JButton("North"), BorderLayout.NORTH);
        borderPanel.add(new JButton("South"), BorderLayout.SOUTH);
        borderPanel.add(new JButton("East"), BorderLayout.EAST);
        borderPanel.add(new JButton("West"), BorderLayout.WEST);
        borderPanel.add(new JButton("Center"), BorderLayout.CENTER);
        layoutTabs.addTab("BorderLayout", borderPanel);
        
        // Grid Layout
        JPanel gridPanel = new JPanel(new GridLayout(3, 3, 5, 5));
        for (int i = 1; i <= 9; i++) {
            gridPanel.add(new JButton("" + i));
        }
        layoutTabs.addTab("GridLayout", gridPanel);
        
        // Box Layout
        JPanel boxPanel = new JPanel();
        boxPanel.setLayout(new BoxLayout(boxPanel, BoxLayout.Y_AXIS));
        for (int i = 1; i <= 5; i++) {
            JButton button = new JButton("Button " + i);
            button.setAlignmentX(Component.CENTER_ALIGNMENT);
            boxPanel.add(button);
            boxPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        }
        layoutTabs.addTab("BoxLayout", boxPanel);
        
        // GridBag Layout
        JPanel gridBagPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;
        gridBagPanel.add(new JButton("Button 1"), gbc);
        
        gbc.gridx = 1;
        gbc.gridy = 0;
        gridBagPanel.add(new JButton("Button 2"), gbc);
        
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        gridBagPanel.add(new JButton("Button 3 (spans 2 columns)"), gbc);
        
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.gridheight = 2;
        gbc.fill = GridBagConstraints.BOTH;
        gridBagPanel.add(new JButton("Button 4 (spans 2 rows)"), gbc);
        
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.gridheight = 1;
        gridBagPanel.add(new JButton("Button 5"), gbc);
        
        gbc.gridx = 1;
        gbc.gridy = 3;
        gridBagPanel.add(new JButton("Button 6"), gbc);
        
        layoutTabs.addTab("GridBagLayout", gridBagPanel);
        
        mainPanel.add(new JLabel("Different Layout Managers:"), BorderLayout.NORTH);
        mainPanel.add(layoutTabs, BorderLayout.CENTER);
        
        return mainPanel;
    }
    
    private JPanel createMultipleCheckboxesPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel titleLabel = new JLabel("Multiple Checkbox Selection Demo");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel instructionLabel = new JLabel("Select your favorite fruits:");
        instructionLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Create checkbox panel with grid layout
        JPanel checkboxPanel = new JPanel(new GridLayout(4, 2, 10, 5));
        checkboxPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        checkboxPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        
        // Create checkboxes
        JCheckBox appleCheckbox = new JCheckBox("Apple");
        JCheckBox orangeCheckbox = new JCheckBox("Orange");
        JCheckBox bananaCheckbox = new JCheckBox("Banana");
        JCheckBox grapeCheckbox = new JCheckBox("Grape");
        JCheckBox strawberryCheckbox = new JCheckBox("Strawberry");
        JCheckBox blueberryCheckbox = new JCheckBox("Blueberry");
        JCheckBox mangoCheckbox = new JCheckBox("Mango");
        JCheckBox pineappleCheckbox = new JCheckBox("Pineapple");
        
        // Add checkboxes to panel
        checkboxPanel.add(appleCheckbox);
        checkboxPanel.add(orangeCheckbox);
        checkboxPanel.add(bananaCheckbox);
        checkboxPanel.add(grapeCheckbox);
        checkboxPanel.add(strawberryCheckbox);
        checkboxPanel.add(blueberryCheckbox);
        checkboxPanel.add(mangoCheckbox);
        checkboxPanel.add(pineappleCheckbox);
        
        // Create result area
        JTextArea resultArea = new JTextArea(5, 20);
        resultArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(resultArea);
        scrollPane.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Create button
        JButton submitButton = new JButton("Show Selected Fruits");
        submitButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Add action listener to button
        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                StringBuilder selectedFruits = new StringBuilder("Selected fruits: ");
                boolean anySelected = false;
                int selectedCount = 0;
                
                // Check each checkbox and add selected fruits to the result
                if (appleCheckbox.isSelected()) {
                    selectedFruits.append("Apple, ");
                    anySelected = true;
                    selectedCount++;
                }
                if (orangeCheckbox.isSelected()) {
                    selectedFruits.append("Orange, ");
                    anySelected = true;
                    selectedCount++;
                }
                if (bananaCheckbox.isSelected()) {
                    selectedFruits.append("Banana, ");
                    anySelected = true;
                    selectedCount++;
                }
                if (grapeCheckbox.isSelected()) {
                    selectedFruits.append("Grape, ");
                    anySelected = true;
                    selectedCount++;
                }
                if (strawberryCheckbox.isSelected()) {
                    selectedFruits.append("Strawberry, ");
                    anySelected = true;
                    selectedCount++;
                }
                if (blueberryCheckbox.isSelected()) {
                    selectedFruits.append("Blueberry, ");
                    anySelected = true;
                    selectedCount++;
                }
                if (mangoCheckbox.isSelected()) {
                    selectedFruits.append("Mango, ");
                    anySelected = true;
                    selectedCount++;
                }
                if (pineappleCheckbox.isSelected()) {
                    selectedFruits.append("Pineapple, ");
                    anySelected = true;
                    selectedCount++;
                }
                
                // Remove trailing comma and space if any fruits were selected
                if (anySelected) {
                    selectedFruits.delete(selectedFruits.length() - 2, selectedFruits.length());
                } else {
                    selectedFruits.append("None");
                }
                
                // Display the result
                resultArea.setText(selectedFruits.toString());
                
                // Log the interaction
                System.out.println("Multiple Checkboxes: User selected " + selectedCount + " fruits: " + 
                                  (anySelected ? selectedFruits.toString().substring(16) : "None"));
            }
        });
        
        // Create select all/none buttons
        JPanel selectionButtonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        selectionButtonPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JButton selectAllButton = new JButton("Select All");
        selectAllButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                appleCheckbox.setSelected(true);
                orangeCheckbox.setSelected(true);
                bananaCheckbox.setSelected(true);
                grapeCheckbox.setSelected(true);
                strawberryCheckbox.setSelected(true);
                blueberryCheckbox.setSelected(true);
                mangoCheckbox.setSelected(true);
                pineappleCheckbox.setSelected(true);
            }
        });
        
        JButton selectNoneButton = new JButton("Select None");
        selectNoneButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                appleCheckbox.setSelected(false);
                orangeCheckbox.setSelected(false);
                bananaCheckbox.setSelected(false);
                grapeCheckbox.setSelected(false);
                strawberryCheckbox.setSelected(false);
                blueberryCheckbox.setSelected(false);
                mangoCheckbox.setSelected(false);
                pineappleCheckbox.setSelected(false);
            }
        });
        
        selectionButtonPanel.add(selectAllButton);
        selectionButtonPanel.add(selectNoneButton);
        
        // Add components to panel
        panel.add(titleLabel);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(instructionLabel);
        panel.add(checkboxPanel);
        panel.add(selectionButtonPanel);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(submitButton);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(scrollPane);
        
        return panel;
    }
    
    private JPanel createInteractionLogPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel titleLabel = new JLabel("UI Interaction Log");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        
        // Create a text area for logging
        final JTextArea logArea = new JTextArea(20, 40);
        logArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(logArea);
        
        // Create control panel
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton clearButton = new JButton("Clear Log");
        JButton testButton = new JButton("Generate Test Event");
        
        // Add action listeners
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                logArea.setText("");
            }
        });
        
        testButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                logEvent(logArea, "Test button clicked");
            }
        });
        
        // Redirect System.out to the log area
        System.setOut(new java.io.PrintStream(new java.io.OutputStream() {
            private StringBuilder buffer = new StringBuilder();
            
            @Override
            public void write(int b) {
                char c = (char) b;
                buffer.append(c);
                
                if (c == '\n') {
                    final String line = buffer.toString();
                    buffer = new StringBuilder();
                    
                    SwingUtilities.invokeLater(new Runnable() {
                        @Override
                        public void run() {
                            logEvent(logArea, line.trim());
                        }
                    });
                }
            }
        }));
        
        // Add components to control panel
        controlPanel.add(clearButton);
        controlPanel.add(testButton);
        
        // Add components to main panel
        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(controlPanel, BorderLayout.SOUTH);
        
        // Log initial message
        logEvent(logArea, "UI Interaction Log initialized");
        logEvent(logArea, "Interact with components in other tabs to see events here");
        
        return panel;
    }
    
    // Helper method to log events with timestamp
    private void logEvent(JTextArea logArea, String message) {
        String timestamp = new java.text.SimpleDateFormat("HH:mm:ss.SSS").format(new java.util.Date());
        logArea.append(timestamp + " - " + message + "\n");
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }
    
    private JPanel createEventHandlingPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel titleLabel = new JLabel("Event Handling Demo");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JTextField inputField = new JTextField(20);
        inputField.setMaximumSize(new Dimension(Integer.MAX_VALUE, inputField.getPreferredSize().height));
        inputField.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JTextArea outputArea = new JTextArea(10, 20);
        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JButton actionButton = new JButton("Add Text");
        JButton clearButton = new JButton("Clear");
        
        buttonPanel.add(actionButton);
        buttonPanel.add(clearButton);
        
        JCheckBox checkBox = new JCheckBox("Add timestamp");
        checkBox.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Add action listeners
        actionButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String text = inputField.getText().trim();
                if (!text.isEmpty()) {
                    if (checkBox.isSelected()) {
                        String timestampedText = System.currentTimeMillis() + ": " + text;
                        outputArea.append(timestampedText + "\n");
                        System.out.println("Event Handling: Added text with timestamp: '" + timestampedText + "'");
                    } else {
                        outputArea.append(text + "\n");
                        System.out.println("Event Handling: Added text: '" + text + "'");
                    }
                    inputField.setText("");
                    inputField.requestFocus();
                }
            }
        });
        
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                outputArea.setText("");
                inputField.requestFocus();
            }
        });
        
        // Add components to panel
        panel.add(titleLabel);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(new JLabel("Enter text:"));
        panel.add(inputField);
        panel.add(Box.createRigidArea(new Dimension(0, 5)));
        panel.add(checkBox);
        panel.add(Box.createRigidArea(new Dimension(0, 5)));
        panel.add(buttonPanel);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(new JLabel("Output:"));
        panel.add(scrollPane);
        
        return panel;
    }
}
