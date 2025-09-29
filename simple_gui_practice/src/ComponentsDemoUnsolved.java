import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * ComponentsDemoUnsolved - Practice exercises for Swing components
 * This class provides a skeleton for creating a GUI with various Swing components
 * Complete the TODOs to make the application work properly
 */
public class ComponentsDemoUnsolved {
    
    private JFrame frame;
    private JTextField textField;
    private JTextArea textArea;
    private JLabel statusLabel;
    
    public static void main(String[] args) {
        // TODO: Create the application on the Event Dispatch Thread (EDT)
        // Hint: Use SwingUtilities.invokeLater() with a lambda expression
        
    }
    
    private void createAndShowGUI() {
        // TODO: Create a JFrame with the title "Swing Components Demo"
        frame = new JFrame("Swing Components Demo");
        
        // TODO: Set the default close operation to exit the application when the window is closed
        
        
        // TODO: Set the window size to 600x500 pixels
        
        
        // TODO: Center the window on the screen
        
        
        // TODO: Create the main content pane with BorderLayout and 10-pixel gaps
        JPanel mainPanel = new JPanel(/* Your code here */);
        
        // TODO: Add a 10-pixel empty border around the main panel
        
        
        // TODO: Add components to the content pane
        // Hint: Use the createInputPanel(), createCenterPanel(), and createStatusPanel() methods
        // with appropriate BorderLayout constraints
        
        
        // TODO: Add the main panel to the frame
        
        
        // TODO: Display the window
        
    }
    
    private JPanel createInputPanel() {
        // TODO: Create a panel with FlowLayout aligned to the left
        JPanel panel = new JPanel(/* Your code here */);
        
        // TODO: Add a titled border "Input Section" to the panel
        
        
        // TODO: Create and add a JLabel with text "Enter text:"
        
        
        // TODO: Create and initialize the textField as a JTextField with width 20
        
        
        // TODO: Create a "Submit" button
        JButton submitButton = new JButton("Submit");
        
        // TODO: Add an ActionListener to the submit button that:
        // 1. Gets the text from the text field
        // 2. If text is not empty, appends it to the textArea followed by a newline
        // 3. Clears the text field
        // 4. Updates the status label with "Text submitted: " + the submitted text
        // 5. If text is empty, updates the status label with "Please enter some text"
        submitButton.addActionListener(/* Your code here */);
        
        // TODO: Add the submit button to the panel
        
        
        // TODO: Create a "Clear" button that clears both the text field and text area
        // and updates the status label with "All text cleared"
        // Hint: Use a lambda expression for the ActionListener
        
        
        return panel;
    }
    
    private JPanel createCenterPanel() {
        // TODO: Create a panel with BorderLayout
        JPanel panel = new JPanel(/* Your code here */);
        
        // TODO: Create a tabbed pane
        JTabbedPane tabbedPane = new JTabbedPane();
        
        // TODO: Create a panel for the first tab (Text Output)
        JPanel textPanel = new JPanel(/* Your code here */);
        
        // TODO: Initialize the textArea, make it non-editable, and enable line wrapping
        textArea = new JTextArea();
        // Your code here
        
        // TODO: Add the textArea to a JScrollPane and add the scroll pane to the text panel
        
        
        // TODO: Add the text panel to the tabbed pane with the title "Text Output"
        
        
        // TODO: Add a second tab "Selection Components" using the createSelectionPanel() method
        
        
        // TODO: Add a third tab "Other Components" using the createMiscPanel() method
        
        
        // TODO: Add the tabbed pane to the center of the panel
        
        
        return panel;
    }
    
    private JPanel createSelectionPanel() {
        // TODO: Create a panel with vertical BoxLayout
        JPanel panel = new JPanel();
        // Your code here
        
        // TODO: Add a 10-pixel empty border around the panel
        
        
        // === Checkboxes Section ===
        // TODO: Create a panel for checkboxes with FlowLayout aligned to the left
        JPanel checkBoxPanel = new JPanel(/* Your code here */);
        
        // TODO: Add a titled border "Checkboxes" to the checkbox panel
        
        
        // TODO: Create three checkboxes with labels "Option 1", "Option 2", and "Option 3"
        
        
        // TODO: Add ItemListeners to each checkbox that update the status label
        // when the checkbox state changes
        // Example: "Checkbox: Option 1 selected" or "Checkbox: Option 1 deselected"
        
        
        // TODO: Add the checkboxes to the checkbox panel
        
        
        // TODO: Add the checkbox panel to the main panel
        
        
        // === Radio Buttons Section ===
        // TODO: Create a panel for radio buttons with FlowLayout aligned to the left
        JPanel radioPanel = new JPanel(/* Your code here */);
        
        // TODO: Add a titled border "Radio Buttons" to the radio panel
        
        
        // TODO: Create a ButtonGroup and three JRadioButtons with labels
        // "Choice A", "Choice B", and "Choice C"
        
        
        // TODO: Add ActionListeners to the radio buttons that update the status label
        // Example: "Radio button: Choice A selected"
        
        
        // TODO: Add the radio buttons to the button group and the radio panel
        
        
        // TODO: Add the radio panel to the main panel
        
        
        // === Combo Box Section ===
        // TODO: Create a panel for the combo box with FlowLayout aligned to the left
        JPanel comboPanel = new JPanel(/* Your code here */);
        
        // TODO: Add a titled border "Combo Box" to the combo panel
        
        
        // TODO: Create a combo box with items "Item 1" through "Item 5"
        
        
        // TODO: Add an ActionListener to the combo box that updates the status label
        // with the selected item
        
        
        // TODO: Add a label and the combo box to the combo panel
        
        
        // TODO: Add the combo panel to the main panel
        
        
        return panel;
    }
    
    private JPanel createMiscPanel() {
        // TODO: Create a panel with GridLayout with 2 rows, 1 column, and 10-pixel gaps
        JPanel panel = new JPanel(/* Your code here */);
        
        // TODO: Add a 10-pixel empty border around the panel
        
        
        // === Slider Section ===
        // TODO: Create a panel for the slider with BorderLayout
        JPanel sliderPanel = new JPanel(/* Your code here */);
        
        // TODO: Add a titled border "Slider" to the slider panel
        
        
        // TODO: Create a horizontal slider with range 0-100 and initial value 50
        JSlider slider = new JSlider(/* Your code here */);
        
        // TODO: Configure the slider to show major ticks at intervals of 20
        // and minor ticks at intervals of 5, and paint both ticks and labels
        
        
        // TODO: Add a ChangeListener to the slider that updates the status label
        // with the current slider value
        
        
        // TODO: Add the slider to the center of the slider panel
        
        
        // TODO: Add the slider panel to the main panel
        
        
        // === Progress Bar Section ===
        // TODO: Create a panel for the progress bar with BorderLayout and 10-pixel gaps
        JPanel progressPanel = new JPanel(/* Your code here */);
        
        // TODO: Add a titled border "Progress Bar" to the progress panel
        
        
        // TODO: Create a progress bar with range 0-100 and initial value 0
        // and configure it to show progress text
        
        
        // TODO: Create a "Start Progress" button that:
        // 1. Disables itself when clicked
        // 2. Starts a new thread that increments the progress bar from 0 to 100
        // 3. Updates the status label when progress completes
        // 4. Re-enables the button when done
        
        
        // TODO: Add the progress bar to the center and the button to the south
        // of the progress panel
        
        
        // TODO: Add the progress panel to the main panel
        
        
        return panel;
    }
    
    private JPanel createStatusPanel() {
        // TODO: Create a panel with BorderLayout
        JPanel panel = new JPanel(/* Your code here */);
        
        // TODO: Add a titled border "Status" to the panel
        
        
        // TODO: Initialize the status label with the text "Ready"
        statusLabel = new JLabel("Ready");
        
        // TODO: Add a 5-pixel empty border around the status label
        
        
        // TODO: Add the status label to the center of the panel
        
        
        return panel;
    }
    
    private void updateStatus(String message) {
        // TODO: Update the text of the status label with the given message
        
    }
}
