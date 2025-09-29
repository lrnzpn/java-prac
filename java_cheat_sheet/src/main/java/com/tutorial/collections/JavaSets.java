package com.tutorial.collections;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;
import java.util.Set;
import java.util.NavigableSet;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.Arrays;

/**
 * This class demonstrates various Set implementations in Java.
 * It covers HashSet, LinkedHashSet, TreeSet, EnumSet, and common operations.
 */
public class JavaSets {

    public static void main(String[] args) {
        System.out.println("Java Sets");
        System.out.println("=========\n");
        
        // HashSet demonstration
        demonstrateHashSet();
        
        // LinkedHashSet demonstration
        demonstrateLinkedHashSet();
        
        // TreeSet demonstration
        demonstrateTreeSet();
        
        // EnumSet demonstration
        demonstrateEnumSet();
        
        // Common Set operations
        demonstrateCommonOperations();
        
        // Set iteration methods
        demonstrateSetIteration();
        
        // Set theory operations
        demonstrateSetTheoryOperations();
    }
    
    /**
     * Demonstrates HashSet in Java
     */
    private static void demonstrateHashSet() {
        System.out.println("HASHSET");
        System.out.println("-------");
        
        // Creating a HashSet
        HashSet<String> fruits = new HashSet<>();
        
        // Adding elements
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        fruits.add("Apple"); // Duplicate, won't be added
        
        System.out.println("HashSet: " + fruits);
        
        // Checking if an element exists
        System.out.println("Contains 'Banana': " + fruits.contains("Banana"));
        System.out.println("Contains 'Grape': " + fruits.contains("Grape"));
        
        // Removing elements
        fruits.remove("Banana");
        System.out.println("After removing 'Banana': " + fruits);
        
        // Size
        System.out.println("Size of HashSet: " + fruits.size());
        
        // Creating a HashSet with initial capacity and load factor
        HashSet<Integer> numbers = new HashSet<>(20, 0.75f);
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        
        System.out.println("Numbers HashSet: " + numbers);
        
        // Creating a HashSet from another collection
        HashSet<Integer> moreNumbers = new HashSet<>(numbers);
        moreNumbers.add(4);
        moreNumbers.add(5);
        
        System.out.println("More numbers HashSet: " + moreNumbers);
        
        System.out.println();
    }
    
    /**
     * Demonstrates LinkedHashSet in Java
     */
    private static void demonstrateLinkedHashSet() {
        System.out.println("LINKEDHASHSET");
        System.out.println("-------------");
        
        // Creating a LinkedHashSet
        LinkedHashSet<String> colors = new LinkedHashSet<>();
        
        // Adding elements
        colors.add("Red");
        colors.add("Green");
        colors.add("Blue");
        colors.add("Yellow");
        colors.add("Red"); // Duplicate, won't be added
        
        System.out.println("LinkedHashSet (maintains insertion order): " + colors);
        
        // Removing elements
        colors.remove("Green");
        System.out.println("After removing 'Green': " + colors);
        
        // Adding more elements
        colors.add("Purple");
        colors.add("Orange");
        
        System.out.println("After adding more colors: " + colors);
        
        // Creating a LinkedHashSet from another collection
        LinkedHashSet<String> moreColors = new LinkedHashSet<>(colors);
        moreColors.add("Pink");
        
        System.out.println("More colors LinkedHashSet: " + moreColors);
        
        System.out.println();
    }
    
    /**
     * Demonstrates TreeSet in Java
     */
    private static void demonstrateTreeSet() {
        System.out.println("TREESET");
        System.out.println("-------");
        
        // Creating a TreeSet
        TreeSet<String> names = new TreeSet<>();
        
        // Adding elements
        names.add("John");
        names.add("Alice");
        names.add("Bob");
        names.add("Carol");
        names.add("David");
        
        System.out.println("TreeSet (sorted order): " + names);
        
        // TreeSet navigation methods
        
        // First and last elements
        System.out.println("First element: " + names.first());
        System.out.println("Last element: " + names.last());
        
        // Lower and higher elements
        System.out.println("Element lower than 'Carol': " + names.lower("Carol"));
        System.out.println("Element higher than 'Carol': " + names.higher("Carol"));
        
        // Floor and ceiling elements
        System.out.println("Element <= 'Carol': " + names.floor("Carol"));
        System.out.println("Element >= 'Carol': " + names.ceiling("Carol"));
        
        // Polling elements (retrieve and remove)
        System.out.println("Poll first: " + names.pollFirst());
        System.out.println("After pollFirst: " + names);
        
        System.out.println("Poll last: " + names.pollLast());
        System.out.println("After pollLast: " + names);
        
        // SubSet
        names.add("Alice"); // Add back some elements
        names.add("David");
        
        System.out.println("\nUpdated TreeSet: " + names);
        System.out.println("SubSet from 'Alice' to 'Carol':");
        NavigableSet<String> subSet = names.subSet("Alice", true, "Carol", true);
        for (String name : subSet) {
            System.out.println(name);
        }
        
        // Descending set
        System.out.println("\nDescending Set:");
        NavigableSet<String> descendingSet = names.descendingSet();
        for (String name : descendingSet) {
            System.out.println(name);
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates EnumSet in Java
     */
    private static void demonstrateEnumSet() {
        System.out.println("ENUMSET");
        System.out.println("-------");
        
        // Creating EnumSets
        EnumSet<Day> weekdays = EnumSet.range(Day.MONDAY, Day.FRIDAY);
        EnumSet<Day> weekend = EnumSet.of(Day.SATURDAY, Day.SUNDAY);
        
        System.out.println("Weekdays: " + weekdays);
        System.out.println("Weekend: " + weekend);
        
        // Creating a full EnumSet
        EnumSet<Day> allDays = EnumSet.allOf(Day.class);
        System.out.println("All days: " + allDays);
        
        // Creating a complementary EnumSet
        EnumSet<Day> notWeekdays = EnumSet.complementOf(weekdays);
        System.out.println("Not weekdays: " + notWeekdays);
        
        // Adding and removing elements
        EnumSet<Day> customDays = EnumSet.noneOf(Day.class);
        customDays.add(Day.MONDAY);
        customDays.add(Day.WEDNESDAY);
        customDays.add(Day.FRIDAY);
        
        System.out.println("Custom days: " + customDays);
        
        customDays.remove(Day.WEDNESDAY);
        System.out.println("After removing Wednesday: " + customDays);
        
        System.out.println();
    }
    
    /**
     * Enum for demonstrating EnumSet
     */
    private enum Day {
        MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
    }
    
    /**
     * Demonstrates common operations applicable to all Set implementations
     */
    private static void demonstrateCommonOperations() {
        System.out.println("COMMON SET OPERATIONS");
        System.out.println("--------------------");
        
        // Creating a Set using the interface type
        Set<String> fruits = new HashSet<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        
        System.out.println("Set: " + fruits);
        
        // Contains
        System.out.println("Contains 'Apple': " + fruits.contains("Apple"));
        System.out.println("Contains 'Grape': " + fruits.contains("Grape"));
        
        // IsEmpty
        System.out.println("Is the set empty? " + fruits.isEmpty());
        
        // Size
        System.out.println("Size of the set: " + fruits.size());
        
        // Clear
        fruits.clear();
        System.out.println("After clearing: " + fruits);
        
        // Creating a Set from an array
        String[] colorArray = {"Red", "Green", "Blue", "Red"}; // Note the duplicate
        Set<String> colorSet = new HashSet<>(Arrays.asList(colorArray));
        System.out.println("Set from array (duplicates removed): " + colorSet);
        
        // Converting Set to array
        String[] backToArray = colorSet.toArray(new String[0]);
        System.out.print("Array from Set: ");
        for (String color : backToArray) {
            System.out.print(color + " ");
        }
        System.out.println();
        
        System.out.println();
    }
    
    /**
     * Demonstrates different ways to iterate over a Set
     */
    private static void demonstrateSetIteration() {
        System.out.println("SET ITERATION METHODS");
        System.out.println("-------------------");
        
        Set<String> planets = new HashSet<>();
        planets.add("Mercury");
        planets.add("Venus");
        planets.add("Earth");
        planets.add("Mars");
        planets.add("Jupiter");
        
        System.out.println("Set: " + planets);
        
        // 1. Using enhanced for loop (for-each)
        System.out.println("\n1. Using enhanced for loop (for-each):");
        for (String planet : planets) {
            System.out.println(planet);
        }
        
        // 2. Using Iterator
        System.out.println("\n2. Using Iterator:");
        Iterator<String> iterator = planets.iterator();
        while (iterator.hasNext()) {
            String planet = iterator.next();
            System.out.println(planet);
        }
        
        // 3. Using forEach method (Java 8+)
        System.out.println("\n3. Using forEach method (Java 8+):");
        planets.forEach(planet -> System.out.println(planet));
        
        // 4. Using Stream API (Java 8+)
        System.out.println("\n4. Using Stream API (Java 8+):");
        planets.stream()
               .filter(planet -> planet.startsWith("M"))
               .forEach(planet -> System.out.println(planet + " (starts with M)"));
        
        System.out.println();
    }
    
    /**
     * Demonstrates set theory operations using Java Sets
     */
    private static void demonstrateSetTheoryOperations() {
        System.out.println("SET THEORY OPERATIONS");
        System.out.println("--------------------");
        
        // Creating two sets
        Set<Integer> set1 = new HashSet<>(Arrays.asList(1, 2, 3, 4, 5));
        Set<Integer> set2 = new HashSet<>(Arrays.asList(4, 5, 6, 7, 8));
        
        System.out.println("Set 1: " + set1);
        System.out.println("Set 2: " + set2);
        
        // Union (addAll)
        Set<Integer> union = new HashSet<>(set1);
        union.addAll(set2);
        System.out.println("Union: " + union);
        
        // Intersection (retainAll)
        Set<Integer> intersection = new HashSet<>(set1);
        intersection.retainAll(set2);
        System.out.println("Intersection: " + intersection);
        
        // Difference (removeAll)
        Set<Integer> difference1 = new HashSet<>(set1);
        difference1.removeAll(set2);
        System.out.println("Difference (set1 - set2): " + difference1);
        
        Set<Integer> difference2 = new HashSet<>(set2);
        difference2.removeAll(set1);
        System.out.println("Difference (set2 - set1): " + difference2);
        
        // Symmetric Difference (elements in either set, but not in both)
        Set<Integer> symmetricDifference = new HashSet<>(set1);
        symmetricDifference.addAll(set2);        // Union
        Set<Integer> temp = new HashSet<>(set1);
        temp.retainAll(set2);                   // Intersection
        symmetricDifference.removeAll(temp);    // Remove the intersection
        
        System.out.println("Symmetric Difference: " + symmetricDifference);
        
        // Subset and Superset
        Set<Integer> subset = new HashSet<>(Arrays.asList(1, 2));
        System.out.println("Subset: " + subset);
        System.out.println("Is subset a subset of set1? " + set1.containsAll(subset));
        System.out.println("Is set1 a superset of subset? " + set1.containsAll(subset));
        
        System.out.println();
    }
}
