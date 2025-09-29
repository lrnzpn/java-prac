/**
 * ArraysExercisesUnsolved - Practice exercises for Java arrays
 * This class contains several exercises to practice array manipulation.
 * Try to solve these exercises on your own before checking the solutions.
 */
public class ArraysExercisesUnsolved {
    
    public static void main(String[] args) {
        System.out.println("===== JAVA ARRAYS EXERCISES (UNSOLVED) =====\n");
        
        // Easy exercises
        System.out.println("EASY EXERCISES:\n");
        
        // Exercise 1: Sum all elements in an array
        exerciseSumArray();
        
        // Exercise 2: Find the largest element in an array
        exerciseFindLargest();
        
        // Exercise 3: Count occurrences of a specific value
        exerciseCountOccurrences();
        
        // Medium exercises
        System.out.println("\nMEDIUM EXERCISES:\n");
        
        // Exercise 4: Reverse an array
        exerciseReverseArray();
        
        // Exercise 5: Find duplicates
        exerciseFindDuplicates();
        
        // Exercise 6: Merge arrays
        exerciseMergeArrays();
        
        // Hard exercises
        System.out.println("\nHARD EXERCISES:\n");
        
        // Exercise 7: Rotate an array
        exerciseRotateArray();
        
        // Exercise 8: Remove elements
        exerciseRemoveElement();
        
        // Exercise 9: Find the second largest element
        exerciseFindSecondLargest();
    }
    
    // ===== EASY EXERCISES =====
    
    private static void exerciseSumArray() {
        System.out.println("EXERCISE 1: SUM ALL ELEMENTS IN AN ARRAY");
        
        int[] numbers = {5, 10, 15, 20, 25};
        System.out.println("Array:");
        printArray(numbers);
        
        // TODO: Calculate the sum of all elements in the array
        int sum = 0;
        // Your code here
        
        System.out.println("\nSum of all elements: " + sum);
        System.out.println("\n");
    }
    
    private static void exerciseFindLargest() {
        System.out.println("EXERCISE 2: FIND THE LARGEST ELEMENT");
        
        int[] numbers = {12, 45, 7, 23, 56, 89, 34};
        System.out.println("Array:");
        printArray(numbers);
        
        // TODO: Find the largest element in the array
        int largest = 0;
        // Your code here
        
        System.out.println("\nLargest element: " + largest);
        System.out.println("\n");
    }
    
    private static void exerciseCountOccurrences() {
        System.out.println("EXERCISE 3: COUNT OCCURRENCES");
        
        int[] numbers = {1, 2, 3, 2, 4, 2, 5, 6, 2, 7};
        int valueToCount = 2;
        System.out.println("Array:");
        printArray(numbers);
        System.out.println("\nValue to count: " + valueToCount);
        
        // TODO: Count how many times valueToCount appears in the array
        int count = 0;
        // Your code here
        
        System.out.println("Occurrences of " + valueToCount + ": " + count);
        System.out.println("\n");
    }
    
    // ===== MEDIUM EXERCISES =====
    
    private static void exerciseReverseArray() {
        System.out.println("EXERCISE 4: REVERSE AN ARRAY");
        
        int[] original = {1, 2, 3, 4, 5};
        System.out.println("Original array:");
        printArray(original);
        
        // TODO: Create a new array with elements in reverse order
        int[] reversed = new int[original.length];
        // Your code here
        
        System.out.println("\nReversed array:");
        printArray(reversed);
        System.out.println("\n");
    }
    
    private static void exerciseFindDuplicates() {
        System.out.println("EXERCISE 5: FIND DUPLICATES");
        
        int[] numbers = {4, 2, 7, 8, 2, 3, 1, 4, 9, 7};
        System.out.println("Array:");
        printArray(numbers);
        
        System.out.println("\nDuplicate elements:");
        // TODO: Find and print all duplicate elements in the array
        // Your code here
        
        System.out.println("\n");
    }
    
    private static void exerciseMergeArrays() {
        System.out.println("EXERCISE 6: MERGE ARRAYS");
        
        int[] array1 = {1, 2, 3};
        int[] array2 = {4, 5, 6};
        
        System.out.println("First array:");
        printArray(array1);
        
        System.out.println("\nSecond array:");
        printArray(array2);
        
        // TODO: Merge the two arrays into a new array
        int[] merged = new int[array1.length + array2.length];
        // Your code here
        
        System.out.println("\nMerged array:");
        printArray(merged);
        System.out.println("\n");
    }
    
    // ===== HARD EXERCISES =====
    
    private static void exerciseRotateArray() {
        System.out.println("EXERCISE 7: ROTATE AN ARRAY");
        
        int[] original = {1, 2, 3, 4, 5, 6, 7};
        int positions = 3;
        
        System.out.println("Original array:");
        printArray(original);
        
        // TODO: Rotate the array to the right by the specified number of positions
        // Your code here
        
        System.out.println("\nArray after rotating " + positions + " positions to the right:");
        printArray(original); // Assuming you modify the original array in-place
        System.out.println("\n");
    }
    
    private static void exerciseRemoveElement() {
        System.out.println("EXERCISE 8: REMOVE ELEMENT");
        
        int[] original = {10, 20, 30, 40, 50};
        int elementToRemove = 30;
        
        System.out.println("Original array:");
        printArray(original);
        
        // TODO: Create a new array without the specified element
        int[] result = null; // You'll need to determine the correct size
        // Your code here
        
        System.out.println("\nArray after removing " + elementToRemove + ":");
        printArray(result);
        System.out.println("\n");
    }
    
    private static void exerciseFindSecondLargest() {
        System.out.println("EXERCISE 9: FIND SECOND LARGEST ELEMENT");
        
        int[] numbers = {12, 45, 7, 23, 56, 89, 34};
        System.out.println("Array:");
        printArray(numbers);
        
        // TODO: Find the second largest element in the array
        int secondLargest = 0;
        // Your code here
        
        System.out.println("\nSecond largest element: " + secondLargest);
        System.out.println("\n");
    }
    
    // Helper method to print arrays
    private static void printArray(int[] arr) {
        if (arr == null) {
            System.out.print("null");
            return;
        }
        
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.print("]");
    }
}
