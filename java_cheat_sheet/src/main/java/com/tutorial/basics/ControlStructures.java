package com.tutorial.basics;

import java.util.Scanner;

/**
 * This class demonstrates control structures in Java.
 * It covers conditional statements and loops.
 */
public class ControlStructures {

    public static void main(String[] args) {
        System.out.println("Java Control Structures");
        System.out.println("======================\n");
        
        // Conditional statements
        demonstrateConditionalStatements();
        
        // Switch statements
        demonstrateSwitchStatements();
        
        // Loops
        demonstrateLoops();
        
        // Break and continue
        demonstrateBreakAndContinue();
        
        // Interactive example
        interactiveExample();
    }
    
    /**
     * Demonstrates conditional statements in Java
     */
    private static void demonstrateConditionalStatements() {
        System.out.println("CONDITIONAL STATEMENTS");
        System.out.println("---------------------");
        
        int x = 10;
        int y = 20;
        
        // Simple if statement
        if (x < y) {
            System.out.println("x is less than y");
        }
        
        // If-else statement
        if (x > y) {
            System.out.println("x is greater than y");
        } else {
            System.out.println("x is not greater than y");
        }
        
        // If-else if-else statement
        if (x > y) {
            System.out.println("x is greater than y");
        } else if (x < y) {
            System.out.println("x is less than y");
        } else {
            System.out.println("x is equal to y");
        }
        
        // Nested if statements
        if (x <= y) {
            if (x < y) {
                System.out.println("x is less than y");
            } else {
                System.out.println("x is equal to y");
            }
        }
        
        // Conditional (ternary) operator
        String result = (x < y) ? "x is less than y" : "x is not less than y";
        System.out.println("Using ternary operator: " + result);
        
        System.out.println();
    }
    
    /**
     * Demonstrates switch statements in Java
     */
    private static void demonstrateSwitchStatements() {
        System.out.println("SWITCH STATEMENTS");
        System.out.println("----------------");
        
        int day = 3;
        
        // Traditional switch statement
        System.out.print("Day " + day + " is ");
        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
            case 7:
                System.out.println("Weekend");
                break;
            default:
                System.out.println("Invalid day");
        }
        
        // Switch expression (Java 12+)
        // Uncomment if using Java 12 or higher
        /*
        String dayName = switch (day) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            case 4 -> "Thursday";
            case 5 -> "Friday";
            case 6, 7 -> "Weekend";
            default -> "Invalid day";
        };
        System.out.println("Using switch expression: Day " + day + " is " + dayName);
        */
        
        // Switch with String (Java 7+)
        String month = "April";
        switch (month) {
            case "January":
            case "February":
            case "December":
                System.out.println(month + " is in Winter");
                break;
            case "March":
            case "April":
            case "May":
                System.out.println(month + " is in Spring");
                break;
            case "June":
            case "July":
            case "August":
                System.out.println(month + " is in Summer");
                break;
            case "September":
            case "October":
            case "November":
                System.out.println(month + " is in Fall");
                break;
            default:
                System.out.println("Invalid month");
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates loops in Java
     */
    private static void demonstrateLoops() {
        System.out.println("LOOPS");
        System.out.println("-----");
        
        // For loop
        System.out.println("For loop:");
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
        
        // Enhanced for loop (for-each)
        System.out.println("Enhanced for loop (for-each):");
        int[] numbers = {1, 2, 3, 4, 5};
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();
        
        // While loop
        System.out.println("While loop:");
        int i = 1;
        while (i <= 5) {
            System.out.print(i + " ");
            i++;
        }
        System.out.println();
        
        // Do-while loop
        System.out.println("Do-while loop:");
        i = 1;
        do {
            System.out.print(i + " ");
            i++;
        } while (i <= 5);
        System.out.println();
        
        // Nested loops
        System.out.println("Nested loops (creating a 3x3 pattern):");
        for (int row = 1; row <= 3; row++) {
            for (int col = 1; col <= 3; col++) {
                System.out.print("(" + row + "," + col + ") ");
            }
            System.out.println();
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates break and continue statements in Java
     */
    private static void demonstrateBreakAndContinue() {
        System.out.println("BREAK AND CONTINUE");
        System.out.println("-----------------");
        
        // Break statement
        System.out.println("Break example (stop at 3):");
        for (int i = 1; i <= 5; i++) {
            if (i == 3) {
                System.out.println("Breaking the loop at i = " + i);
                break;
            }
            System.out.println("i = " + i);
        }
        
        // Continue statement
        System.out.println("Continue example (skip 3):");
        for (int i = 1; i <= 5; i++) {
            if (i == 3) {
                System.out.println("Skipping i = " + i);
                continue;
            }
            System.out.println("i = " + i);
        }
        
        // Labeled break
        System.out.println("Labeled break example:");
        outerLoop:
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i == 2 && j == 2) {
                    System.out.println("Breaking outer loop at i = " + i + ", j = " + j);
                    break outerLoop;
                }
                System.out.println("i = " + i + ", j = " + j);
            }
        }
        
        System.out.println();
    }
    
    /**
     * Interactive example that uses control structures
     */
    private static void interactiveExample() {
        System.out.println("INTERACTIVE EXAMPLE");
        System.out.println("------------------");
        System.out.println("This example would normally use Scanner for input.");
        System.out.println("For demonstration, we'll simulate user input.");
        
        // Normally we would use:
        // Scanner scanner = new Scanner(System.in);
        // System.out.print("Enter a number between 1 and 10: ");
        // int number = scanner.nextInt();
        
        // Simulated input
        int number = 7;
        System.out.println("Simulated input: " + number);
        
        if (number < 1 || number > 10) {
            System.out.println("Number is out of range!");
        } else {
            System.out.println("You entered: " + number);
            
            if (number % 2 == 0) {
                System.out.println(number + " is even");
            } else {
                System.out.println(number + " is odd");
            }
            
            System.out.println("Counting from 1 to " + number + ":");
            for (int i = 1; i <= number; i++) {
                System.out.print(i + " ");
            }
            System.out.println();
        }
        
        // scanner.close(); // Would close the scanner if we were using it
        
        System.out.println();
    }
}
