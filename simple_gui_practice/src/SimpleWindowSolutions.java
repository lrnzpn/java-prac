import javax.swing.*;
import java.awt.*;

/**
 * SimpleWindowSolutions - A basic Swing window demonstration with solutions
 * This class shows how to create a simple GUI window using Swing
 */
public class SimpleWindowSolutions {
    
    public static void main(String[] args) {
        // Create the window on the Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(() -> {
            createAndShowGUI();
        });
    }
    
    private static void createAndShowGUI() {
        // Create and set up the window
        JFrame frame = new JFrame("Simple Window");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        
        // Center the window on the screen
        frame.setLocationRelativeTo(null);
        
        // Add a label to the content pane
        JLabel label = new JLabel("Hello, Swing World!");
        label.setHorizontalAlignment(JLabel.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 18));
        frame.getContentPane().add(label);
        
        // Display the window
        frame.setVisible(true);
        
        System.out.println("Window created successfully!");
    }
}
