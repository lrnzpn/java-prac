import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * A simple GUI application that doesn't require Maven to run.
 * You can compile and run this directly with:
 * 
 * javac SimpleGUI.java
 * java SimpleGUI
 */
public class SimpleGUI {
    private JFrame frame;
    private JTextField inputField;
    private JTextArea outputArea;
    private JButton addButton;
    private JButton clearButton;
    
    public static void main(String[] args) {
        // Use SwingUtilities to ensure GUI runs on the Event Dispatch Thread
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new SimpleGUI().createAndShowGUI();
            }
        });
    }
    
    private void createAndShowGUI() {
        // Create the main window
        frame = new JFrame("Simple GUI Demo");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 400);
        frame.setLayout(new BorderLayout(10, 10));
        
        // Create a panel for the input section
        JPanel inputPanel = new JPanel(new BorderLayout(5, 5));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Add components to the input panel
        JLabel inputLabel = new JLabel("Enter text:");
        inputField = new JTextField(20);
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        
        addButton = new JButton("Add");
        clearButton = new JButton("Clear");
        
        buttonPanel.add(addButton);
        buttonPanel.add(clearButton);
        
        inputPanel.add(inputLabel, BorderLayout.WEST);
        inputPanel.add(inputField, BorderLayout.CENTER);
        inputPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        // Create the output area
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        
        // Add components to the main frame
        frame.add(inputPanel, BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);
        
        // Add event listeners
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String text = inputField.getText().trim();
                if (!text.isEmpty()) {
                    outputArea.append(text + "\n");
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
        
        // Set the window to be visible
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
