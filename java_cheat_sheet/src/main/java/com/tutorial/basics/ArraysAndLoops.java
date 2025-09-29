package com.tutorial.basics;

import java.util.Arrays;

/**
 * This class demonstrates arrays and different types of loops in Java.
 * It covers array creation, manipulation, and traversal using various loop constructs.
 */
public class ArraysAndLoops {

    public static void main(String[] args) {
        System.out.println("Java Arrays and Loops");
        System.out.println("====================\n");
        
        // One-dimensional arrays
        demonstrateOneDimensionalArrays();
        
        // Two-dimensional arrays (matrices)
        demonstrateTwoDimensionalArrays();
        
        // Multi-dimensional arrays
        demonstrateMultiDimensionalArrays();
        
        // Array utility methods
        demonstrateArrayUtilities();
        
        // Different types of loops with arrays
        demonstrateLoopsWithArrays();
    }
    
    /**
     * Demonstrates one-dimensional arrays in Java
     */
    private static void demonstrateOneDimensionalArrays() {
        System.out.println("ONE-DIMENSIONAL ARRAYS");
        System.out.println("---------------------");
        
        // Array declaration and initialization
        
        // Method 1: Declaration and then initialization
        int[] numbers;          // Declaration
        numbers = new int[5];   // Initialization with size
        
        // Assigning values
        numbers[0] = 10;
        numbers[1] = 20;
        numbers[2] = 30;
        numbers[3] = 40;
        numbers[4] = 50;
        
        System.out.println("Array 'numbers' after assignment:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("numbers[" + i + "] = " + numbers[i]);
        }
        
        // Method 2: Declaration with initialization
        int[] primes = {2, 3, 5, 7, 11, 13};
        
        System.out.println("\nArray 'primes' using array literal:");
        for (int prime : primes) {
            System.out.print(prime + " ");
        }
        System.out.println();
        
        // Method 3: Declaration, allocation, and initialization in separate steps
        String[] fruits;                // Declaration
        fruits = new String[3];         // Allocation
        fruits[0] = "Apple";            // Initialization
        fruits[1] = "Banana";
        fruits[2] = "Cherry";
        
        System.out.println("\nArray 'fruits':");
        for (String fruit : fruits) {
            System.out.println(fruit);
        }
        
        // Method 4: Anonymous array
        System.out.println("\nAnonymous array:");
        printArray(new int[]{100, 200, 300});
        
        System.out.println();
    }
    
    /**
     * Helper method to print an array
     */
    private static void printArray(int[] arr) {
        for (int element : arr) {
            System.out.print(element + " ");
        }
        System.out.println();
    }
    
    /**
     * Demonstrates two-dimensional arrays (matrices) in Java
     */
    private static void demonstrateTwoDimensionalArrays() {
        System.out.println("TWO-DIMENSIONAL ARRAYS (MATRICES)");
        System.out.println("--------------------------------");
        
        // Method 1: Declaration and initialization
        int[][] matrix = new int[3][3];
        
        // Filling the matrix
        int value = 1;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                matrix[i][j] = value++;
            }
        }
        
        System.out.println("3x3 Matrix:");
        printMatrix(matrix);
        
        // Method 2: Declaration with initialization
        int[][] irregularMatrix = {
            {1, 2, 3},
            {4, 5},
            {6, 7, 8, 9}
        };
        
        System.out.println("\nIrregular Matrix (jagged array):");
        printMatrix(irregularMatrix);
        
        // Common matrix operations
        System.out.println("\nMatrix diagonal elements:");
        for (int i = 0; i < matrix.length; i++) {
            System.out.print(matrix[i][i] + " ");
        }
        System.out.println();
        
        System.out.println();
    }
    
    /**
     * Helper method to print a matrix
     */
    private static void printMatrix(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
    
    /**
     * Demonstrates multi-dimensional arrays in Java
     */
    private static void demonstrateMultiDimensionalArrays() {
        System.out.println("MULTI-DIMENSIONAL ARRAYS");
        System.out.println("-----------------------");
        
        // 3D array example (cube)
        int[][][] cube = new int[3][3][3];
        
        // Fill the 3D array
        int value = 1;
        for (int i = 0; i < cube.length; i++) {
            for (int j = 0; j < cube[i].length; j++) {
                for (int k = 0; k < cube[i][j].length; k++) {
                    cube[i][j][k] = value++;
                }
            }
        }
        
        System.out.println("3D array (3x3x3 cube):");
        for (int i = 0; i < cube.length; i++) {
            System.out.println("Layer " + (i + 1) + ":");
            for (int j = 0; j < cube[i].length; j++) {
                for (int k = 0; k < cube[i][j].length; k++) {
                    System.out.print(cube[i][j][k] + " ");
                }
                System.out.println();
            }
            System.out.println();
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates array utility methods in Java
     */
    private static void demonstrateArrayUtilities() {
        System.out.println("ARRAY UTILITIES");
        System.out.println("--------------");
        
        int[] numbers = {5, 2, 9, 1, 7, 3};
        
        System.out.println("Original array: " + Arrays.toString(numbers));
        
        // Sorting
        Arrays.sort(numbers);
        System.out.println("Sorted array: " + Arrays.toString(numbers));
        
        // Binary search (works on sorted arrays)
        int index = Arrays.binarySearch(numbers, 7);
        System.out.println("Index of 7: " + index);
        
        // Fill
        int[] filledArray = new int[5];
        Arrays.fill(filledArray, 42);
        System.out.println("Filled array: " + Arrays.toString(filledArray));
        
        // Copy
        int[] copy = Arrays.copyOf(numbers, numbers.length);
        System.out.println("Copied array: " + Arrays.toString(copy));
        
        // Equals
        System.out.println("Arrays equal: " + Arrays.equals(numbers, copy));
        
        // 2D array toString
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}};
        System.out.println("2D array: " + Arrays.deepToString(matrix));
        
        System.out.println();
    }
    
    /**
     * Demonstrates different types of loops with arrays in Java
     */
    private static void demonstrateLoopsWithArrays() {
        System.out.println("LOOPS WITH ARRAYS");
        System.out.println("----------------");
        
        String[] colors = {"Red", "Green", "Blue", "Yellow", "Purple"};
        
        // 1. Standard for loop
        System.out.println("Standard for loop:");
        for (int i = 0; i < colors.length; i++) {
            System.out.println("Index " + i + ": " + colors[i]);
        }
        
        // 2. Enhanced for loop (for-each)
        System.out.println("\nEnhanced for loop (for-each):");
        for (String color : colors) {
            System.out.println(color);
        }
        
        // 3. While loop
        System.out.println("\nWhile loop:");
        int i = 0;
        while (i < colors.length) {
            System.out.println("Index " + i + ": " + colors[i]);
            i++;
        }
        
        // 4. Do-while loop
        System.out.println("\nDo-while loop:");
        i = 0;
        do {
            System.out.println("Index " + i + ": " + colors[i]);
            i++;
        } while (i < colors.length);
        
        // 5. Java 8 Stream forEach
        System.out.println("\nJava 8 Stream forEach:");
        Arrays.stream(colors).forEach(System.out::println);
        
        // Iterating through a 2D array (matrix)
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        
        System.out.println("\nIterating through a 2D array:");
        
        // Using nested for loops
        System.out.println("Using nested standard for loops:");
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                System.out.print(matrix[row][col] + " ");
            }
            System.out.println();
        }
        
        // Using nested enhanced for loops
        System.out.println("\nUsing nested enhanced for loops:");
        for (int[] row : matrix) {
            for (int element : row) {
                System.out.print(element + " ");
            }
            System.out.println();
        }
        
        System.out.println();
    }
}
