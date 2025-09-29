package com.tutorial.collections;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;
import java.util.Iterator;
import java.util.Collections;

/**
 * This class demonstrates various List implementations in Java.
 * It covers ArrayList, LinkedList, and Vector, along with common operations.
 */
public class JavaLists {

    public static void main(String[] args) {
        System.out.println("Java Lists");
        System.out.println("=========\n");
        
        // ArrayList demonstration
        demonstrateArrayList();
        
        // LinkedList demonstration
        demonstrateLinkedList();
        
        // Vector demonstration
        demonstrateVector();
        
        // Common List operations
        demonstrateCommonOperations();
        
        // List iteration methods
        demonstrateListIteration();
        
        // List utility methods
        demonstrateListUtilities();
    }
    
    /**
     * Demonstrates ArrayList in Java
     */
    private static void demonstrateArrayList() {
        System.out.println("ARRAYLIST");
        System.out.println("---------");
        
        // Creating an ArrayList
        ArrayList<String> fruits = new ArrayList<>();
        
        // Adding elements
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        
        System.out.println("ArrayList: " + fruits);
        
        // Adding element at specific index
        fruits.add(1, "Mango");
        System.out.println("After adding Mango at index 1: " + fruits);
        
        // Accessing elements
        System.out.println("Element at index 0: " + fruits.get(0));
        System.out.println("Element at index 2: " + fruits.get(2));
        
        // Updating elements
        fruits.set(3, "Grapes");
        System.out.println("After updating Orange to Grapes: " + fruits);
        
        // Removing elements
        fruits.remove("Mango");
        System.out.println("After removing Mango: " + fruits);
        
        fruits.remove(0);
        System.out.println("After removing element at index 0: " + fruits);
        
        // Size
        System.out.println("Size of ArrayList: " + fruits.size());
        
        // Clear
        fruits.clear();
        System.out.println("After clearing: " + fruits);
        
        // ArrayList with initial capacity
        ArrayList<Integer> numbers = new ArrayList<>(10);
        for (int i = 1; i <= 5; i++) {
            numbers.add(i);
        }
        System.out.println("Numbers ArrayList: " + numbers);
        
        System.out.println();
    }
    
    /**
     * Demonstrates LinkedList in Java
     */
    private static void demonstrateLinkedList() {
        System.out.println("LINKEDLIST");
        System.out.println("----------");
        
        // Creating a LinkedList
        LinkedList<String> languages = new LinkedList<>();
        
        // Adding elements
        languages.add("Java");
        languages.add("Python");
        languages.add("JavaScript");
        
        System.out.println("LinkedList: " + languages);
        
        // LinkedList specific methods
        
        // Adding elements at the beginning and end
        languages.addFirst("C++");
        languages.addLast("Ruby");
        System.out.println("After addFirst and addLast: " + languages);
        
        // Getting first and last elements
        System.out.println("First element: " + languages.getFirst());
        System.out.println("Last element: " + languages.getLast());
        
        // Removing first and last elements
        languages.removeFirst();
        languages.removeLast();
        System.out.println("After removeFirst and removeLast: " + languages);
        
        // Using LinkedList as a Queue
        System.out.println("\nUsing LinkedList as a Queue:");
        LinkedList<String> queue = new LinkedList<>();
        
        // Adding elements (enqueue)
        queue.offer("Task 1");
        queue.offer("Task 2");
        queue.offer("Task 3");
        
        System.out.println("Queue: " + queue);
        
        // Removing elements (dequeue)
        String processedTask = queue.poll();
        System.out.println("Processed: " + processedTask);
        System.out.println("Queue after processing: " + queue);
        
        // Peek at the head of the queue
        System.out.println("Next task: " + queue.peek());
        
        // Using LinkedList as a Stack
        System.out.println("\nUsing LinkedList as a Stack:");
        LinkedList<String> stack = new LinkedList<>();
        
        // Adding elements (push)
        stack.push("Page 1");
        stack.push("Page 2");
        stack.push("Page 3");
        
        System.out.println("Stack: " + stack);
        
        // Removing elements (pop)
        String poppedPage = stack.pop();
        System.out.println("Popped: " + poppedPage);
        System.out.println("Stack after popping: " + stack);
        
        System.out.println();
    }
    
    /**
     * Demonstrates Vector in Java
     */
    private static void demonstrateVector() {
        System.out.println("VECTOR");
        System.out.println("------");
        
        // Creating a Vector
        Vector<String> countries = new Vector<>();
        
        // Adding elements
        countries.add("USA");
        countries.add("Canada");
        countries.add("India");
        
        System.out.println("Vector: " + countries);
        
        // Vector specific methods
        
        // Capacity
        System.out.println("Initial capacity: " + countries.capacity());
        
        // Adding more elements
        countries.add("Australia");
        countries.add("Brazil");
        countries.add("China");
        countries.add("Denmark");
        countries.add("Egypt");
        countries.add("France");
        countries.add("Germany");
        countries.add("Hungary");
        
        System.out.println("After adding more elements: " + countries);
        System.out.println("New capacity: " + countries.capacity());
        
        // Element at index
        System.out.println("Element at index 5: " + countries.elementAt(5));
        
        // First and last elements
        System.out.println("First element: " + countries.firstElement());
        System.out.println("Last element: " + countries.lastElement());
        
        System.out.println();
    }
    
    /**
     * Demonstrates common operations applicable to all List implementations
     */
    private static void demonstrateCommonOperations() {
        System.out.println("COMMON LIST OPERATIONS");
        System.out.println("---------------------");
        
        // Creating a List using the interface type
        List<String> colors = new ArrayList<>();
        colors.add("Red");
        colors.add("Green");
        colors.add("Blue");
        colors.add("Yellow");
        
        System.out.println("List: " + colors);
        
        // Contains
        System.out.println("Contains 'Green': " + colors.contains("Green"));
        System.out.println("Contains 'Purple': " + colors.contains("Purple"));
        
        // IndexOf
        System.out.println("Index of 'Blue': " + colors.indexOf("Blue"));
        System.out.println("Index of 'Purple': " + colors.indexOf("Purple")); // Returns -1 if not found
        
        // SubList
        List<String> subList = colors.subList(1, 3); // From index 1 (inclusive) to 3 (exclusive)
        System.out.println("SubList from index 1 to 3: " + subList);
        
        // ToArray
        String[] colorArray = colors.toArray(new String[0]);
        System.out.print("Array from List: ");
        for (String color : colorArray) {
            System.out.print(color + " ");
        }
        System.out.println();
        
        // Creating a List from an array
        String[] fruitArray = {"Apple", "Banana", "Cherry"};
        List<String> fruitList = new ArrayList<>(List.of(fruitArray));
        System.out.println("List from Array: " + fruitList);
        
        // IsEmpty
        System.out.println("Is the list empty? " + colors.isEmpty());
        
        System.out.println();
    }
    
    /**
     * Demonstrates different ways to iterate over a List
     */
    private static void demonstrateListIteration() {
        System.out.println("LIST ITERATION METHODS");
        System.out.println("--------------------");
        
        List<String> planets = new ArrayList<>();
        planets.add("Mercury");
        planets.add("Venus");
        planets.add("Earth");
        planets.add("Mars");
        planets.add("Jupiter");
        
        System.out.println("List: " + planets);
        
        // 1. Using for loop with index
        System.out.println("\n1. Using for loop with index:");
        for (int i = 0; i < planets.size(); i++) {
            System.out.println("Planet " + (i + 1) + ": " + planets.get(i));
        }
        
        // 2. Using enhanced for loop (for-each)
        System.out.println("\n2. Using enhanced for loop (for-each):");
        for (String planet : planets) {
            System.out.println(planet);
        }
        
        // 3. Using Iterator
        System.out.println("\n3. Using Iterator:");
        Iterator<String> iterator = planets.iterator();
        while (iterator.hasNext()) {
            String planet = iterator.next();
            System.out.println(planet);
        }
        
        // 4. Using forEach method (Java 8+)
        System.out.println("\n4. Using forEach method (Java 8+):");
        planets.forEach(planet -> System.out.println(planet));
        
        // 5. Using Stream API (Java 8+)
        System.out.println("\n5. Using Stream API (Java 8+):");
        planets.stream()
               .filter(planet -> planet.length() > 5)
               .forEach(planet -> System.out.println(planet + " (length > 5)"));
        
        System.out.println();
    }
    
    /**
     * Demonstrates utility methods for working with Lists
     */
    private static void demonstrateListUtilities() {
        System.out.println("LIST UTILITY METHODS");
        System.out.println("------------------");
        
        List<Integer> numbers = new ArrayList<>();
        numbers.add(5);
        numbers.add(2);
        numbers.add(8);
        numbers.add(1);
        numbers.add(9);
        
        System.out.println("Original list: " + numbers);
        
        // Sorting
        Collections.sort(numbers);
        System.out.println("After sorting: " + numbers);
        
        // Reverse
        Collections.reverse(numbers);
        System.out.println("After reversing: " + numbers);
        
        // Shuffle
        Collections.shuffle(numbers);
        System.out.println("After shuffling: " + numbers);
        
        // Min and Max
        System.out.println("Minimum: " + Collections.min(numbers));
        System.out.println("Maximum: " + Collections.max(numbers));
        
        // Binary search (works on sorted lists)
        Collections.sort(numbers);
        int index = Collections.binarySearch(numbers, 8);
        System.out.println("Sorted list: " + numbers);
        System.out.println("Index of 8: " + index);
        
        // Fill
        Collections.fill(numbers, 0);
        System.out.println("After filling with 0: " + numbers);
        
        // Copy
        List<Integer> source = List.of(1, 2, 3, 4, 5);
        List<Integer> destination = new ArrayList<>(List.of(0, 0, 0, 0, 0));
        Collections.copy(destination, source);
        System.out.println("Source: " + source);
        System.out.println("Destination after copy: " + destination);
        
        System.out.println();
    }
}
