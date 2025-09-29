import javax.swing.*;
import java.awt.*;

/**
 * LayoutsDemo - Demonstrates various layout managers in Swing
 * This class shows how to use different layout managers:
 * - FlowLayout
 * - BorderLayout
 * - GridLayout
 * - BoxLayout
 * - GridBagLayout
 */
public class LayoutsDemo {
    
    public static void main(String[] args) {
        // Create the application on the Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(() -> {
            createAndShowGUI();
        });
    }
    
    private static void createAndShowGUI() {
        // Create and set up the window
        JFrame frame = new JFrame("Layout Managers Demo");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.setLocationRelativeTo(null);
        
        // Create tabbed pane to show different layouts
        JTabbedPane tabbedPane = new JTabbedPane();
        
        // Add tabs for each layout
        tabbedPane.addTab("Flow Layout", createFlowLayoutPanel());
        tabbedPane.addTab("Border Layout", createBorderLayoutPanel());
        tabbedPane.addTab("Grid Layout", createGridLayoutPanel());
        tabbedPane.addTab("Box Layout", createBoxLayoutPanel());
        tabbedPane.addTab("GridBag Layout", createGridBagLayoutPanel());
        
        // Add the tabbed pane to the frame
        frame.getContentPane().add(tabbedPane);
        
        // Display the window
        frame.setVisible(true);
    }
    
    private static JPanel createFlowLayoutPanel() {
        JPanel panel = new JPanel();
        panel.setBorder(BorderFactory.createTitledBorder("FlowLayout Example"));
        
        // FlowLayout arranges components in a row, wrapping to the next line as needed
        panel.setLayout(new FlowLayout());
        
        // Add explanation
        JTextArea explanation = new JTextArea(
            "FlowLayout arranges components in a row from left to right, " +
            "wrapping to the next line when there's no more room. " +
            "It's the default layout for JPanel."
        );
        explanation.setEditable(false);
        explanation.setLineWrap(true);
        explanation.setWrapStyleWord(true);
        explanation.setBackground(panel.getBackground());
        explanation.setFont(new Font("SansSerif", Font.PLAIN, 12));
        explanation.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        panel.add(explanation);
        
        // Add buttons to demonstrate the layout
        for (int i = 1; i <= 10; i++) {
            panel.add(new JButton("Button " + i));
        }
        
        return panel;
    }
    
    private static JPanel createBorderLayoutPanel() {
        JPanel panel = new JPanel();
        panel.setBorder(BorderFactory.createTitledBorder("BorderLayout Example"));
        
        // BorderLayout divides the container into five areas: NORTH, SOUTH, EAST, WEST, and CENTER
        panel.setLayout(new BorderLayout(10, 10));
        
        // Add explanation
        JTextArea explanation = new JTextArea(
            "BorderLayout divides the container into five areas: " +
            "NORTH (top), SOUTH (bottom), EAST (right), WEST (left), and CENTER. " +
            "It's the default layout for JFrame."
        );
        explanation.setEditable(false);
        explanation.setLineWrap(true);
        explanation.setWrapStyleWord(true);
        explanation.setBackground(panel.getBackground());
        explanation.setFont(new Font("SansSerif", Font.PLAIN, 12));
        panel.add(explanation, BorderLayout.NORTH);
        
        // Add components to demonstrate the layout
        panel.add(new JButton("NORTH"), BorderLayout.NORTH);
        panel.add(new JButton("SOUTH"), BorderLayout.SOUTH);
        panel.add(new JButton("EAST"), BorderLayout.EAST);
        panel.add(new JButton("WEST"), BorderLayout.WEST);
        panel.add(new JButton("CENTER"), BorderLayout.CENTER);
        
        return panel;
    }
    
    private static JPanel createGridLayoutPanel() {
        JPanel panel = new JPanel();
        panel.setBorder(BorderFactory.createTitledBorder("GridLayout Example"));
        
        // GridLayout arranges components in a grid of equally sized cells
        panel.setLayout(new GridLayout(3, 4, 10, 10));
        
        // Add explanation
        JTextArea explanation = new JTextArea(
            "GridLayout arranges components in a grid of equally sized cells. " +
            "All components are given the same size. " +
            "It's useful for creating forms or calculator-like interfaces."
        );
        explanation.setEditable(false);
        explanation.setLineWrap(true);
        explanation.setWrapStyleWord(true);
        explanation.setBackground(panel.getBackground());
        explanation.setFont(new Font("SansSerif", Font.PLAIN, 12));
        panel.add(explanation);
        
        // Add buttons to demonstrate the layout
        for (int i = 1; i <= 11; i++) {
            panel.add(new JButton("Button " + i));
        }
        
        return panel;
    }
    
    private static JPanel createBoxLayoutPanel() {
        JPanel panel = new JPanel();
        panel.setBorder(BorderFactory.createTitledBorder("BoxLayout Example"));
        
        // BoxLayout arranges components either vertically or horizontally
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        
        // Add explanation
        JTextArea explanation = new JTextArea(
            "BoxLayout arranges components either vertically (Y_AXIS) or horizontally (X_AXIS). " +
            "Components can have different sizes along the axis perpendicular to the layout axis. " +
            "It's useful for creating toolbars or stacking components."
        );
        explanation.setEditable(false);
        explanation.setLineWrap(true);
        explanation.setWrapStyleWord(true);
        explanation.setBackground(panel.getBackground());
        explanation.setFont(new Font("SansSerif", Font.PLAIN, 12));
        explanation.setMaximumSize(new Dimension(Short.MAX_VALUE, 100));
        explanation.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(explanation);
        panel.add(Box.createVerticalStrut(10));
        
        // Add components to demonstrate the layout
        JButton button1 = new JButton("Button 1 (Default Size)");
        button1.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(button1);
        panel.add(Box.createVerticalStrut(10));
        
        JButton button2 = new JButton("Button 2 (Wider)");
        button2.setAlignmentX(Component.LEFT_ALIGNMENT);
        button2.setMaximumSize(new Dimension(300, 30));
        panel.add(button2);
        panel.add(Box.createVerticalStrut(10));
        
        JButton button3 = new JButton("Button 3 (Even Wider)");
        button3.setAlignmentX(Component.LEFT_ALIGNMENT);
        button3.setMaximumSize(new Dimension(400, 30));
        panel.add(button3);
        
        // Add horizontal box layout example
        panel.add(Box.createVerticalStrut(20));
        JLabel label = new JLabel("Horizontal BoxLayout Example:");
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(label);
        
        JPanel horizontalPanel = new JPanel();
        horizontalPanel.setLayout(new BoxLayout(horizontalPanel, BoxLayout.X_AXIS));
        horizontalPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        horizontalPanel.add(new JButton("Left"));
        horizontalPanel.add(Box.createHorizontalStrut(10));
        horizontalPanel.add(new JButton("Middle"));
        horizontalPanel.add(Box.createHorizontalStrut(10));
        horizontalPanel.add(new JButton("Right"));
        panel.add(horizontalPanel);
        
        return panel;
    }
    
    private static JPanel createGridBagLayoutPanel() {
        JPanel panel = new JPanel();
        panel.setBorder(BorderFactory.createTitledBorder("GridBagLayout Example"));
        
        // GridBagLayout is the most flexible but complex layout manager
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        
        // Add explanation
        JTextArea explanation = new JTextArea(
            "GridBagLayout is the most flexible but complex layout manager. " +
            "It allows components to span multiple rows or columns and have different sizes. " +
            "It's useful for creating complex forms and professional-looking UIs."
        );
        explanation.setEditable(false);
        explanation.setLineWrap(true);
        explanation.setWrapStyleWord(true);
        explanation.setBackground(panel.getBackground());
        explanation.setFont(new Font("SansSerif", Font.PLAIN, 12));
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 3;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(0, 0, 10, 0);
        panel.add(explanation, gbc);
        
        // Add components to demonstrate the layout
        
        // First row
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 0.25;
        gbc.weighty = 0.25;
        gbc.insets = new Insets(5, 5, 5, 5);
        panel.add(new JButton("1,1"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 0.5;
        panel.add(new JButton("1,2"), gbc);
        
        gbc.gridx = 2;
        gbc.weightx = 0.25;
        panel.add(new JButton("1,3"), gbc);
        
        // Second row
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.weightx = 0.75;
        gbc.weighty = 0.5;
        panel.add(new JButton("2,1-2"), gbc);
        
        gbc.gridx = 2;
        gbc.gridwidth = 1;
        gbc.weightx = 0.25;
        panel.add(new JButton("2,3"), gbc);
        
        // Third row
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        gbc.weightx = 0.25;
        gbc.weighty = 0.25;
        panel.add(new JButton("3,1"), gbc);
        
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        gbc.weightx = 0.75;
        panel.add(new JButton("3,2-3"), gbc);
        
        return panel;
    }
}
