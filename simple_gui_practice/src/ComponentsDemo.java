import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * ComponentsDemo - Demonstrates various Swing components
 * This class shows how to create and use common Swing components:
 * - Labels
 * - Buttons
 * - Text fields
 * - Check boxes
 * - Radio buttons
 * - Combo boxes
 * - Panels with different layouts
 */
public class ComponentsDemo {
    
    private JFrame frame;
    private JTextField textField;
    private JTextArea textArea;
    private JLabel statusLabel;
    
    public static void main(String[] args) {
        // Create the application on the Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(() -> {
            ComponentsDemo demo = new ComponentsDemo();
            demo.createAndShowGUI();
        });
    }
    
    private void createAndShowGUI() {
        // Create and set up the window
        frame = new JFrame("Swing Components Demo");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 500);
        frame.setLocationRelativeTo(null);
        
        // Create the main content pane with BorderLayout
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Add components to the content pane
        mainPanel.add(createInputPanel(), BorderLayout.NORTH);
        mainPanel.add(createCenterPanel(), BorderLayout.CENTER);
        mainPanel.add(createStatusPanel(), BorderLayout.SOUTH);
        
        // Add the main panel to the frame
        frame.getContentPane().add(mainPanel);
        
        // Display the window
        frame.setVisible(true);
    }
    
    private JPanel createInputPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panel.setBorder(BorderFactory.createTitledBorder("Input Section"));
        
        // Label
        JLabel label = new JLabel("Enter text:");
        panel.add(label);
        
        // Text field
        textField = new JTextField(20);
        panel.add(textField);
        
        // Button
        JButton submitButton = new JButton("Submit");
        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String text = textField.getText();
                if (!text.isEmpty()) {
                    textArea.append(text + "\\n");
                    textField.setText("");
                    statusLabel.setText("Text submitted: " + text);
                } else {
                    statusLabel.setText("Please enter some text");
                }
            }
        });
        panel.add(submitButton);
        
        // Clear button
        JButton clearButton = new JButton("Clear");
        clearButton.addActionListener(e -> {
            textField.setText("");
            textArea.setText("");
            statusLabel.setText("All text cleared");
        });
        panel.add(clearButton);
        
        return panel;
    }
    
    private JPanel createCenterPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        // Create a tabbed pane
        JTabbedPane tabbedPane = new JTabbedPane();
        
        // Tab 1: Text Area
        JPanel textPanel = new JPanel(new BorderLayout());
        textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(textArea);
        textPanel.add(scrollPane, BorderLayout.CENTER);
        tabbedPane.addTab("Text Output", textPanel);
        
        // Tab 2: Selection Components
        tabbedPane.addTab("Selection Components", createSelectionPanel());
        
        // Tab 3: Other Components
        tabbedPane.addTab("Other Components", createMiscPanel());
        
        panel.add(tabbedPane, BorderLayout.CENTER);
        return panel;
    }
    
    private JPanel createSelectionPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Checkboxes
        JPanel checkBoxPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        checkBoxPanel.setBorder(BorderFactory.createTitledBorder("Checkboxes"));
        
        JCheckBox option1 = new JCheckBox("Option 1");
        JCheckBox option2 = new JCheckBox("Option 2");
        JCheckBox option3 = new JCheckBox("Option 3");
        
        option1.addItemListener(e -> updateStatus("Checkbox: Option 1 " + 
                                                (e.getStateChange() == ItemEvent.SELECTED ? "selected" : "deselected")));
        option2.addItemListener(e -> updateStatus("Checkbox: Option 2 " + 
                                                (e.getStateChange() == ItemEvent.SELECTED ? "selected" : "deselected")));
        option3.addItemListener(e -> updateStatus("Checkbox: Option 3 " + 
                                                (e.getStateChange() == ItemEvent.SELECTED ? "selected" : "deselected")));
        
        checkBoxPanel.add(option1);
        checkBoxPanel.add(option2);
        checkBoxPanel.add(option3);
        panel.add(checkBoxPanel);
        
        // Radio buttons
        JPanel radioPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        radioPanel.setBorder(BorderFactory.createTitledBorder("Radio Buttons"));
        
        ButtonGroup group = new ButtonGroup();
        JRadioButton radio1 = new JRadioButton("Choice A");
        JRadioButton radio2 = new JRadioButton("Choice B");
        JRadioButton radio3 = new JRadioButton("Choice C");
        
        radio1.addActionListener(e -> updateStatus("Radio button: Choice A selected"));
        radio2.addActionListener(e -> updateStatus("Radio button: Choice B selected"));
        radio3.addActionListener(e -> updateStatus("Radio button: Choice C selected"));
        
        group.add(radio1);
        group.add(radio2);
        group.add(radio3);
        
        radioPanel.add(radio1);
        radioPanel.add(radio2);
        radioPanel.add(radio3);
        panel.add(radioPanel);
        
        // Combo box
        JPanel comboPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        comboPanel.setBorder(BorderFactory.createTitledBorder("Combo Box"));
        
        String[] items = {"Item 1", "Item 2", "Item 3", "Item 4", "Item 5"};
        JComboBox<String> comboBox = new JComboBox<>(items);
        comboBox.addActionListener(e -> updateStatus("Combo box: " + comboBox.getSelectedItem() + " selected"));
        
        comboPanel.add(new JLabel("Select an item:"));
        comboPanel.add(comboBox);
        panel.add(comboPanel);
        
        return panel;
    }
    
    private JPanel createMiscPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Slider
        JPanel sliderPanel = new JPanel(new BorderLayout());
        sliderPanel.setBorder(BorderFactory.createTitledBorder("Slider"));
        
        JSlider slider = new JSlider(JSlider.HORIZONTAL, 0, 100, 50);
        slider.setMajorTickSpacing(20);
        slider.setMinorTickSpacing(5);
        slider.setPaintTicks(true);
        slider.setPaintLabels(true);
        slider.addChangeListener(e -> updateStatus("Slider value: " + slider.getValue()));
        
        sliderPanel.add(slider, BorderLayout.CENTER);
        panel.add(sliderPanel);
        
        // Progress bar
        JPanel progressPanel = new JPanel(new BorderLayout(10, 10));
        progressPanel.setBorder(BorderFactory.createTitledBorder("Progress Bar"));
        
        JProgressBar progressBar = new JProgressBar(0, 100);
        progressBar.setValue(0);
        progressBar.setStringPainted(true);
        
        JButton startButton = new JButton("Start Progress");
        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                startButton.setEnabled(false);
                new Thread(() -> {
                    for (int i = 0; i <= 100; i++) {
                        final int value = i;
                        SwingUtilities.invokeLater(() -> {
                            progressBar.setValue(value);
                            if (value == 100) {
                                startButton.setEnabled(true);
                                updateStatus("Progress completed");
                            }
                        });
                        try {
                            Thread.sleep(50);
                        } catch (InterruptedException ex) {
                            ex.printStackTrace();
                        }
                    }
                }).start();
            }
        });
        
        progressPanel.add(progressBar, BorderLayout.CENTER);
        progressPanel.add(startButton, BorderLayout.SOUTH);
        panel.add(progressPanel);
        
        return panel;
    }
    
    private JPanel createStatusPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Status"));
        
        statusLabel = new JLabel("Ready");
        statusLabel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        panel.add(statusLabel, BorderLayout.CENTER);
        
        return panel;
    }
    
    private void updateStatus(String message) {
        statusLabel.setText(message);
    }
}
