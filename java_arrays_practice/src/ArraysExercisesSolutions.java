/**
 * ArraysExercisesSolutions - Solutions to practice exercises for Java arrays
 * This class contains solutions to the exercises in ArraysExercisesUnsolved.java
 */
public class ArraysExercisesSolutions {
    
    public static void main(String[] args) {
        System.out.println("===== JAVA ARRAYS EXERCISES (SOLUTIONS) =====\n");
        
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
        
        // Calculate the sum of all elements in the array
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        
        System.out.println("\nSum of all elements: " + sum);
        System.out.println("\n");
    }
    
    private static void exerciseFindLargest() {
        System.out.println("EXERCISE 2: FIND THE LARGEST ELEMENT");
        
        int[] numbers = {12, 45, 7, 23, 56, 89, 34};
        System.out.println("Array:");
        printArray(numbers);
        
        // Find the largest element in the array
        int largest = numbers[0]; // Start with the first element
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > largest) {
                largest = numbers[i];
            }
        }
        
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
        
        // Count how many times valueToCount appears in the array
        int count = 0;
        for (int num : numbers) {
            if (num == valueToCount) {
                count++;
            }
        }
        
        System.out.println("Occurrences of " + valueToCount + ": " + count);
        System.out.println("\n");
    }
    
    // ===== MEDIUM EXERCISES =====
    
    private static void exerciseReverseArray() {
        System.out.println("EXERCISE 4: REVERSE AN ARRAY");
        
        int[] original = {1, 2, 3, 4, 5};
        System.out.println("Original array:");
        printArray(original);
        
        // Create a new array with elements in reverse order
        int[] reversed = new int[original.length];
        for (int i = 0; i < original.length; i++) {
            reversed[i] = original[original.length - 1 - i];
        }
        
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
        boolean foundDuplicate = false;
        
        for (int i = 0; i < numbers.length; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] == numbers[j]) {
                    System.out.println("Duplicate found: " + numbers[i]);
                    foundDuplicate = true;
                    break; // Found duplicate for this element, move to next
                }
            }
        }
        
        if (!foundDuplicate) {
            System.out.println("No duplicates found");
        }
        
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
        
        // Merge the two arrays into a new array
        int[] merged = new int[array1.length + array2.length];
        
        // Copy elements from first array
        for (int i = 0; i < array1.length; i++) {
            merged[i] = array1[i];
        }
        
        // Copy elements from second array
        for (int i = 0; i < array2.length; i++) {
            merged[array1.length + i] = array2[i];
        }
        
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
        
        // Rotate the array to the right by the specified number of positions
        int n = original.length;
        positions = positions % n; // Handle cases where positions > array length
        
        if (positions != 0) { // No rotation needed if positions is 0
            // Create a temporary array to hold the rotated values
            int[] temp = new int[n];
            
            // Copy elements to temp array with rotation
            for (int i = 0; i < n; i++) {
                temp[(i + positions) % n] = original[i];
            }
            
            // Copy back to original array
            for (int i = 0; i < n; i++) {
                original[i] = temp[i];
            }
        }
        
        System.out.println("\nArray after rotating " + positions + " positions to the right:");
        printArray(original);
        System.out.println("\n");
    }
    
    private static void exerciseRemoveElement() {
        System.out.println("EXERCISE 8: REMOVE ELEMENT");
        
        int[] original = {10, 20, 30, 40, 50};
        int elementToRemove = 30;
        
        System.out.println("Original array:");
        printArray(original);
        
        // Count occurrences of the element to remove
        int count = 0;
        for (int value : original) {
            if (value == elementToRemove) {
                count++;
            }
        }
        
        // Create a new array without the specified element
        int[] result;
        if (count == 0) {
            // If element not found, return the original array
            result = original;
        } else {
            // Create a new array with reduced size
            result = new int[original.length - count];
            int index = 0;
            
            // Copy all elements except the one to remove
            for (int value : original) {
                if (value != elementToRemove) {
                    result[index++] = value;
                }
            }
        }
        
        System.out.println("\nArray after removing " + elementToRemove + ":");
        printArray(result);
        System.out.println("\n");
    }
    
    private static void exerciseFindSecondLargest() {
        System.out.println("EXERCISE 9: FIND SECOND LARGEST ELEMENT");
        
        int[] numbers = {12, 45, 7, 23, 56, 89, 34};
        System.out.println("Array:");
        printArray(numbers);
        
        // Find the second largest element in the array
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        
        for (int num : numbers) {
            if (num > largest) {
                secondLargest = largest;
                largest = num;
            } else if (num > secondLargest && num != largest) {
                secondLargest = num;
            }
        }
        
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
