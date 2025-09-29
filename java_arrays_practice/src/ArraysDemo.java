/**
 * ArraysDemo - A comprehensive demonstration of Java arrays
 * This class shows various operations with arrays including:
 * - Declaration and initialization
 * - Accessing and modifying elements
 * - Iterating through arrays
 * - Common array operations
 */
public class ArraysDemo {
    
    public static void main(String[] args) {
        System.out.println("===== JAVA ARRAYS PRACTICE =====\n");
        
        // 1. Array Declaration and Initialization
        demonstrateArrayDeclaration();
        
        // 2. Accessing and Modifying Elements
        demonstrateAccessingElements();
        
        // 3. Array Iteration
        demonstrateArrayIteration();
        
        // 4. Multi-dimensional Arrays
        demonstrateMultiDimensionalArrays();
        
        // 5. Common Array Operations
        demonstrateCommonOperations();
    }
    
    private static void demonstrateArrayDeclaration() {
        System.out.println("1. ARRAY DECLARATION AND INITIALIZATION");
        
        // Method 1: Declaration and then initialization
        int[] numbers;
        numbers = new int[5];  // Creates an array of 5 integers with default values (0)
        
        // Method 2: Declaration and initialization in one line
        String[] fruits = new String[3];
        fruits[0] = "Apple";
        fruits[1] = "Banana";
        fruits[2] = "Orange";
        
        // Method 3: Array literal
        double[] prices = {10.5, 20.75, 15.0, 30.25};
        
        // Print arrays
        System.out.println("Integer array (default values):");
        printArray(numbers);
        
        System.out.println("\nString array:");
        printArray(fruits);
        
        System.out.println("\nDouble array:");
        printArray(prices);
        
        System.out.println("\n");
    }
    
    private static void demonstrateAccessingElements() {
        System.out.println("2. ACCESSING AND MODIFYING ELEMENTS");
        
        int[] scores = {85, 90, 78, 92, 88};
        
        System.out.println("Original array:");
        printArray(scores);
        
        // Accessing elements
        System.out.println("\nFirst element: " + scores[0]);
        System.out.println("Third element: " + scores[2]);
        System.out.println("Last element: " + scores[scores.length - 1]);
        
        // Modifying elements
        scores[1] = 95;  // Change the second element
        scores[3] = 100; // Change the fourth element
        
        System.out.println("\nModified array:");
        printArray(scores);
        
        // Array length
        System.out.println("\nArray length: " + scores.length);
        
        System.out.println("\n");
    }
    
    private static void demonstrateArrayIteration() {
        System.out.println("3. ARRAY ITERATION");
        
        String[] colors = {"Red", "Green", "Blue", "Yellow", "Purple"};
        
        // Method 1: For loop with index
        System.out.println("Using traditional for loop:");
        for (int i = 0; i < colors.length; i++) {
            System.out.println("colors[" + i + "] = " + colors[i]);
        }
        
        // Method 2: Enhanced for loop (for-each)
        System.out.println("\nUsing enhanced for loop (for-each):");
        for (String color : colors) {
            System.out.println(color);
        }
        
        System.out.println("\n");
    }
    
    private static void demonstrateMultiDimensionalArrays() {
        System.out.println("4. MULTI-DIMENSIONAL ARRAYS");
        
        // 2D array (matrix)
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        
        System.out.println("2D array (3x3 matrix):");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
        
        // 3D array
        int[][][] cube = new int[2][2][2];
        cube[0][0][0] = 1;
        cube[0][0][1] = 2;
        cube[0][1][0] = 3;
        cube[0][1][1] = 4;
        cube[1][0][0] = 5;
        cube[1][0][1] = 6;
        cube[1][1][0] = 7;
        cube[1][1][1] = 8;
        
        System.out.println("\n3D array (2x2x2 cube):");
        for (int i = 0; i < cube.length; i++) {
            for (int j = 0; j < cube[i].length; j++) {
                for (int k = 0; k < cube[i][j].length; k++) {
                    System.out.println("cube[" + i + "][" + j + "][" + k + "] = " + cube[i][j][k]);
                }
            }
        }
        
        System.out.println("\n");
    }
    
    private static void demonstrateCommonOperations() {
        System.out.println("5. COMMON ARRAY OPERATIONS");
        
        int[] numbers = {5, 2, 9, 1, 7, 6, 3};
        
        System.out.println("Original array:");
        printArray(numbers);
        
        // Find minimum and maximum
        int min = findMin(numbers);
        int max = findMax(numbers);
        System.out.println("\nMinimum value: " + min);
        System.out.println("Maximum value: " + max);
        
        // Calculate sum and average
        int sum = calculateSum(numbers);
        double average = (double) sum / numbers.length;
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);
        
        // Sort the array
        sortArray(numbers);
        System.out.println("\nSorted array:");
        printArray(numbers);
        
        // Search for an element
        int searchValue = 7;
        int position = searchElement(numbers, searchValue);
        if (position != -1) {
            System.out.println("\nValue " + searchValue + " found at position " + position);
        } else {
            System.out.println("\nValue " + searchValue + " not found in the array");
        }
        
        System.out.println("\n");
    }
    
    // Helper methods for array operations
    
    private static void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.print("]");
    }
    
    private static void printArray(double[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.print("]");
    }
    
    private static void printArray(String[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print("\"" + arr[i] + "\"");
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.print("]");
    }
    
    private static int findMin(int[] arr) {
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        return min;
    }
    
    private static int findMax(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }
    
    private static int calculateSum(int[] arr) {
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return sum;
    }
    
    private static void sortArray(int[] arr) {
        // Simple bubble sort implementation
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Swap elements
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
    
    private static int searchElement(int[] arr, int value) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == value) {
                return i;
            }
        }
        return -1; // Element not found
    }
}
