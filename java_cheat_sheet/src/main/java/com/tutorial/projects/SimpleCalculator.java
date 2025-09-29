package com.tutorial.projects;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Stack;

/**
 * Simple Calculator Application
 * 
 * This application demonstrates a basic calculator using:
 * - Java Swing for the GUI
 * - Spring Framework for dependency injection
 * - MVC pattern for separation of concerns
 */
@SpringBootApplication
public class SimpleCalculator {

    public static void main(String[] args) {
        // Launch Spring application with headless mode disabled
        System.setProperty("java.awt.headless", "false");
        ConfigurableApplicationContext context = SpringApplication.run(SimpleCalculator.class, args);
        
        // Use SwingUtilities to ensure GUI runs on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            CalculatorFrame calculatorFrame = context.getBean(CalculatorFrame.class);
            calculatorFrame.setVisible(true);
        });
    }
}

/**
 * The main frame of the calculator application
 */
@Component
class CalculatorFrame extends JFrame {
    
    private final CalculatorService calculatorService;
    
    private JTextField displayField;
    private JPanel buttonPanel;
    
    private boolean startNewInput = true;
    private String currentOperation = "";
    private double firstOperand = 0;
    private double secondOperand = 0;
    private double memory = 0;
    
    // Constructor injection of CalculatorService
    public CalculatorFrame(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
        initializeUI();
    }
    
    private void initializeUI() {
        setTitle("Simple Calculator");
        setSize(350, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Create the main panel with border layout
        JPanel mainPanel = new JPanel(new BorderLayout(5, 5));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Create the display field
        displayField = new JTextField("0");
        displayField.setFont(new Font("Arial", Font.BOLD, 24));
        displayField.setHorizontalAlignment(JTextField.RIGHT);
        displayField.setEditable(false);
        displayField.setBackground(Color.WHITE);
        displayField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY, 1),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)));
        
        // Create the button panel
        buttonPanel = createButtonPanel();
        
        // Add components to the main panel
        mainPanel.add(displayField, BorderLayout.NORTH);
        mainPanel.add(buttonPanel, BorderLayout.CENTER);
        
        // Add the main panel to the frame
        getContentPane().add(mainPanel);
    }
    
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new GridLayout(6, 4, 5, 5));
        
        // Row 1: Memory and clear buttons
        addButton(panel, "MC", e -> memoryClear());
        addButton(panel, "MR", e -> memoryRecall());
        addButton(panel, "M+", e -> memoryAdd());
        addButton(panel, "M-", e -> memorySubtract());
        
        // Row 2: Clear and basic operations
        addButton(panel, "C", e -> clear());
        addButton(panel, "CE", e -> clearEntry());
        addButton(panel, "±", e -> negate());
        addButton(panel, "√", e -> squareRoot());
        
        // Row 3: Numbers and operations
        addButton(panel, "7", e -> appendDigit("7"));
        addButton(panel, "8", e -> appendDigit("8"));
        addButton(panel, "9", e -> appendDigit("9"));
        addButton(panel, "÷", e -> setOperation("/"));
        
        // Row 4: Numbers and operations
        addButton(panel, "4", e -> appendDigit("4"));
        addButton(panel, "5", e -> appendDigit("5"));
        addButton(panel, "6", e -> appendDigit("6"));
        addButton(panel, "×", e -> setOperation("*"));
        
        // Row 5: Numbers and operations
        addButton(panel, "1", e -> appendDigit("1"));
        addButton(panel, "2", e -> appendDigit("2"));
        addButton(panel, "3", e -> appendDigit("3"));
        addButton(panel, "-", e -> setOperation("-"));
        
        // Row 6: Numbers and operations
        addButton(panel, "0", e -> appendDigit("0"));
        addButton(panel, ".", e -> appendDecimal());
        addButton(panel, "=", e -> calculate());
        addButton(panel, "+", e -> setOperation("+"));
        
        return panel;
    }
    
    private void addButton(JPanel panel, String text, ActionListener listener) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        
        // Style the button based on its function
        if (text.matches("[0-9]")) {
            button.setBackground(new Color(240, 240, 240));
        } else if (text.equals("=")) {
            button.setBackground(new Color(100, 149, 237)); // Cornflower blue
            button.setForeground(Color.WHITE);
        } else if (text.matches("[+\\-×÷]")) {
            button.setBackground(new Color(220, 220, 220));
        } else {
            button.setBackground(new Color(200, 200, 200));
        }
        
        button.addActionListener(listener);
        panel.add(button);
    }
    
    private void appendDigit(String digit) {
        if (startNewInput) {
            displayField.setText(digit);
            startNewInput = false;
        } else {
            String currentText = displayField.getText();
            if (currentText.equals("0")) {
                displayField.setText(digit);
            } else {
                displayField.setText(currentText + digit);
            }
        }
    }
    
    private void appendDecimal() {
        if (startNewInput) {
            displayField.setText("0.");
            startNewInput = false;
        } else {
            String currentText = displayField.getText();
            if (!currentText.contains(".")) {
                displayField.setText(currentText + ".");
            }
        }
    }
    
    private void setOperation(String operation) {
        try {
            if (!currentOperation.isEmpty()) {
                calculate();
            }
            
            firstOperand = Double.parseDouble(displayField.getText());
            currentOperation = operation;
            startNewInput = true;
        } catch (NumberFormatException e) {
            displayError("Invalid number");
        }
    }
    
    private void calculate() {
        try {
            if (currentOperation.isEmpty()) {
                return;
            }
            
            secondOperand = Double.parseDouble(displayField.getText());
            double result = calculatorService.calculate(firstOperand, secondOperand, currentOperation);
            displayField.setText(formatResult(result));
            
            firstOperand = result;
            currentOperation = "";
            startNewInput = true;
        } catch (NumberFormatException e) {
            displayError("Invalid number");
        } catch (ArithmeticException e) {
            displayError(e.getMessage());
        }
    }
    
    private void clear() {
        displayField.setText("0");
        currentOperation = "";
        firstOperand = 0;
        secondOperand = 0;
        startNewInput = true;
    }
    
    private void clearEntry() {
        displayField.setText("0");
        startNewInput = true;
    }
    
    private void negate() {
        try {
            double value = Double.parseDouble(displayField.getText());
            value = -value;
            displayField.setText(formatResult(value));
        } catch (NumberFormatException e) {
            displayError("Invalid number");
        }
    }
    
    private void squareRoot() {
        try {
            double value = Double.parseDouble(displayField.getText());
            double result = calculatorService.squareRoot(value);
            displayField.setText(formatResult(result));
            startNewInput = true;
        } catch (NumberFormatException e) {
            displayError("Invalid number");
        } catch (ArithmeticException e) {
            displayError(e.getMessage());
        }
    }
    
    private void memoryClear() {
        memory = 0;
    }
    
    private void memoryRecall() {
        displayField.setText(formatResult(memory));
        startNewInput = true;
    }
    
    private void memoryAdd() {
        try {
            double value = Double.parseDouble(displayField.getText());
            memory += value;
        } catch (NumberFormatException e) {
            displayError("Invalid number");
        }
    }
    
    private void memorySubtract() {
        try {
            double value = Double.parseDouble(displayField.getText());
            memory -= value;
        } catch (NumberFormatException e) {
            displayError("Invalid number");
        }
    }
    
    private String formatResult(double result) {
        // Remove trailing zeros for whole numbers
        if (result == (long) result) {
            return String.format("%d", (long) result);
        } else {
            return String.format("%.10g", result);
        }
    }
    
    private void displayError(String message) {
        displayField.setText("Error");
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
        clear();
    }
}

/**
 * Calculator service interface
 */
interface CalculatorService {
    double calculate(double a, double b, String operation) throws ArithmeticException;
    double squareRoot(double a) throws ArithmeticException;
    double evaluateExpression(String expression) throws ArithmeticException;
}

/**
 * Calculator service implementation
 */
@Service
class CalculatorServiceImpl implements CalculatorService {
    
    @Override
    public double calculate(double a, double b, String operation) throws ArithmeticException {
        switch (operation) {
            case "+":
                return a + b;
            case "-":
                return a - b;
            case "*":
                return a * b;
            case "/":
                if (b == 0) {
                    throw new ArithmeticException("Division by zero");
                }
                return a / b;
            default:
                throw new ArithmeticException("Unknown operation: " + operation);
        }
    }
    
    @Override
    public double squareRoot(double a) throws ArithmeticException {
        if (a < 0) {
            throw new ArithmeticException("Cannot calculate square root of negative number");
        }
        return Math.sqrt(a);
    }
    
    @Override
    public double evaluateExpression(String expression) throws ArithmeticException {
        try {
            return evaluateInfixExpression(expression);
        } catch (Exception e) {
            throw new ArithmeticException("Invalid expression: " + e.getMessage());
        }
    }
    
    /**
     * Evaluates an infix expression using the Shunting Yard algorithm
     */
    private double evaluateInfixExpression(String expression) {
        // Implementation of the Shunting Yard algorithm
        Stack<Double> values = new Stack<>();
        Stack<Character> operators = new Stack<>();
        
        expression = expression.replaceAll("\\s+", "");
        
        for (int i = 0; i < expression.length(); i++) {
            char c = expression.charAt(i);
            
            if (Character.isDigit(c) || c == '.') {
                StringBuilder sb = new StringBuilder();
                while (i < expression.length() && (Character.isDigit(expression.charAt(i)) || expression.charAt(i) == '.')) {
                    sb.append(expression.charAt(i++));
                }
                i--;
                values.push(Double.parseDouble(sb.toString()));
            } else if (c == '(') {
                operators.push(c);
            } else if (c == ')') {
                while (operators.peek() != '(') {
                    values.push(applyOperation(operators.pop(), values.pop(), values.pop()));
                }
                operators.pop(); // Remove '('
            } else if (c == '+' || c == '-' || c == '*' || c == '/') {
                while (!operators.isEmpty() && hasPrecedence(c, operators.peek())) {
                    values.push(applyOperation(operators.pop(), values.pop(), values.pop()));
                }
                operators.push(c);
            }
        }
        
        while (!operators.isEmpty()) {
            values.push(applyOperation(operators.pop(), values.pop(), values.pop()));
        }
        
        return values.pop();
    }
    
    private boolean hasPrecedence(char op1, char op2) {
        if (op2 == '(' || op2 == ')') {
            return false;
        }
        return (op1 != '*' && op1 != '/') || (op2 != '+' && op2 != '-');
    }
    
    private double applyOperation(char operator, double b, double a) {
        switch (operator) {
            case '+': return a + b;
            case '-': return a - b;
            case '*': return a * b;
            case '/': 
                if (b == 0) {
                    throw new ArithmeticException("Division by zero");
                }
                return a / b;
        }
        return 0;
    }
}
