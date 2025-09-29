package com.tutorial.collections;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Hashtable;
import java.util.NavigableMap;
import java.util.concurrent.ConcurrentHashMap;

/**
 * This class demonstrates various Map implementations in Java.
 * It covers HashMap, LinkedHashMap, TreeMap, Hashtable, and common operations.
 */
public class JavaMaps {

    public static void main(String[] args) {
        System.out.println("Java Maps");
        System.out.println("=========\n");
        
        // HashMap demonstration
        demonstrateHashMap();
        
        // LinkedHashMap demonstration
        demonstrateLinkedHashMap();
        
        // TreeMap demonstration
        demonstrateTreeMap();
        
        // Hashtable demonstration
        demonstrateHashtable();
        
        // Common Map operations
        demonstrateCommonOperations();
        
        // Map iteration methods
        demonstrateMapIteration();
        
        // Advanced Map features
        demonstrateAdvancedFeatures();
    }
    
    /**
     * Demonstrates HashMap in Java
     */
    private static void demonstrateHashMap() {
        System.out.println("HASHMAP");
        System.out.println("-------");
        
        // Creating a HashMap
        HashMap<String, Integer> studentScores = new HashMap<>();
        
        // Adding key-value pairs
        studentScores.put("John", 85);
        studentScores.put("Alice", 92);
        studentScores.put("Bob", 78);
        studentScores.put("Carol", 95);
        
        System.out.println("HashMap: " + studentScores);
        
        // Accessing values
        System.out.println("Alice's score: " + studentScores.get("Alice"));
        
        // Checking if a key exists
        System.out.println("Contains key 'David': " + studentScores.containsKey("David"));
        
        // Checking if a value exists
        System.out.println("Contains value 78: " + studentScores.containsValue(78));
        
        // Updating values
        studentScores.put("Bob", 82); // Overwrites the existing value
        System.out.println("After updating Bob's score: " + studentScores);
        
        // Removing entries
        studentScores.remove("John");
        System.out.println("After removing John: " + studentScores);
        
        // Size
        System.out.println("Size of HashMap: " + studentScores.size());
        
        // Clear
        studentScores.clear();
        System.out.println("After clearing: " + studentScores);
        
        System.out.println();
    }
    
    /**
     * Demonstrates LinkedHashMap in Java
     */
    private static void demonstrateLinkedHashMap() {
        System.out.println("LINKEDHASHMAP");
        System.out.println("-------------");
        
        // Creating a LinkedHashMap
        LinkedHashMap<String, String> capitals = new LinkedHashMap<>();
        
        // Adding key-value pairs
        capitals.put("USA", "Washington D.C.");
        capitals.put("UK", "London");
        capitals.put("India", "New Delhi");
        capitals.put("Japan", "Tokyo");
        
        System.out.println("LinkedHashMap (maintains insertion order): " + capitals);
        
        // Access-order LinkedHashMap (LRU cache)
        LinkedHashMap<String, String> lruCache = new LinkedHashMap<>(16, 0.75f, true);
        lruCache.put("A", "Value A");
        lruCache.put("B", "Value B");
        lruCache.put("C", "Value C");
        
        System.out.println("LRU Cache initial: " + lruCache);
        
        // Accessing elements changes the order
        lruCache.get("A"); // Access A
        System.out.println("After accessing A: " + lruCache);
        
        lruCache.get("B"); // Access B
        System.out.println("After accessing B: " + lruCache);
        
        // Adding a new element
        lruCache.put("D", "Value D");
        System.out.println("After adding D: " + lruCache);
        
        System.out.println();
    }
    
    /**
     * Demonstrates TreeMap in Java
     */
    private static void demonstrateTreeMap() {
        System.out.println("TREEMAP");
        System.out.println("-------");
        
        // Creating a TreeMap
        TreeMap<String, Double> productPrices = new TreeMap<>();
        
        // Adding key-value pairs
        productPrices.put("Laptop", 999.99);
        productPrices.put("Phone", 599.99);
        productPrices.put("Tablet", 399.99);
        productPrices.put("Monitor", 299.99);
        productPrices.put("Keyboard", 49.99);
        
        System.out.println("TreeMap (sorted by keys): " + productPrices);
        
        // TreeMap navigation methods
        
        // First and last entries
        System.out.println("First entry: " + productPrices.firstEntry());
        System.out.println("Last entry: " + productPrices.lastEntry());
        
        // Lower and higher entries
        System.out.println("Entry with key lower than 'Phone': " + productPrices.lowerEntry("Phone"));
        System.out.println("Entry with key higher than 'Phone': " + productPrices.higherEntry("Phone"));
        
        // Floor and ceiling entries
        System.out.println("Entry with key <= 'Phone': " + productPrices.floorEntry("Phone"));
        System.out.println("Entry with key >= 'Phone': " + productPrices.ceilingEntry("Phone"));
        
        // SubMap
        System.out.println("\nSubMap from 'Laptop' to 'Tablet':");
        NavigableMap<String, Double> subMap = productPrices.subMap("Laptop", true, "Tablet", true);
        for (Map.Entry<String, Double> entry : subMap.entrySet()) {
            System.out.println(entry.getKey() + ": $" + entry.getValue());
        }
        
        // Descending map
        System.out.println("\nDescending Map:");
        NavigableMap<String, Double> descendingMap = productPrices.descendingMap();
        for (Map.Entry<String, Double> entry : descendingMap.entrySet()) {
            System.out.println(entry.getKey() + ": $" + entry.getValue());
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates Hashtable in Java
     */
    private static void demonstrateHashtable() {
        System.out.println("HASHTABLE");
        System.out.println("---------");
        
        // Creating a Hashtable
        Hashtable<Integer, String> employees = new Hashtable<>();
        
        // Adding key-value pairs
        employees.put(1001, "John Doe");
        employees.put(1002, "Jane Smith");
        employees.put(1003, "Bob Johnson");
        
        System.out.println("Hashtable: " + employees);
        
        // Null keys and values
        try {
            employees.put(null, "Test");
        } catch (NullPointerException e) {
            System.out.println("Cannot use null key in Hashtable");
        }
        
        try {
            employees.put(1004, null);
        } catch (NullPointerException e) {
            System.out.println("Cannot use null value in Hashtable");
        }
        
        // Thread-safe alternative: ConcurrentHashMap
        ConcurrentHashMap<Integer, String> concurrentMap = new ConcurrentHashMap<>();
        concurrentMap.put(1001, "John Doe");
        concurrentMap.put(1002, "Jane Smith");
        
        System.out.println("ConcurrentHashMap: " + concurrentMap);
        
        System.out.println();
    }
    
    /**
     * Demonstrates common operations applicable to all Map implementations
     */
    private static void demonstrateCommonOperations() {
        System.out.println("COMMON MAP OPERATIONS");
        System.out.println("--------------------");
        
        // Creating a Map using the interface type
        Map<String, Integer> population = new HashMap<>();
        population.put("New York", 8419000);
        population.put("Los Angeles", 3980000);
        population.put("Chicago", 2716000);
        population.put("Houston", 2328000);
        
        System.out.println("Map: " + population);
        
        // Get or default
        int dallasPopulation = population.getOrDefault("Dallas", 0);
        System.out.println("Dallas population (default): " + dallasPopulation);
        
        // Put if absent
        population.putIfAbsent("Dallas", 1345000);
        System.out.println("After putIfAbsent Dallas: " + population);
        
        // Compute
        population.compute("Chicago", (key, value) -> value + 10000);
        System.out.println("After increasing Chicago's population: " + population);
        
        // Compute if present
        population.computeIfPresent("Houston", (key, value) -> value + 5000);
        System.out.println("After increasing Houston's population: " + population);
        
        // Compute if absent
        population.computeIfAbsent("San Francisco", key -> 884000);
        System.out.println("After computeIfAbsent San Francisco: " + population);
        
        // Merge
        population.merge("New York", 10000, (oldValue, value) -> oldValue + value);
        System.out.println("After merging New York's population: " + population);
        
        // Replace
        population.replace("Los Angeles", 4000000);
        System.out.println("After replacing Los Angeles' population: " + population);
        
        // Replace (conditional)
        boolean replaced = population.replace("Chicago", 2716000, 2720000);
        System.out.println("Chicago replacement successful: " + replaced);
        System.out.println("After conditional replace: " + population);
        
        System.out.println();
    }
    
    /**
     * Demonstrates different ways to iterate over a Map
     */
    private static void demonstrateMapIteration() {
        System.out.println("MAP ITERATION METHODS");
        System.out.println("-------------------");
        
        Map<String, String> countryCapitals = new HashMap<>();
        countryCapitals.put("USA", "Washington D.C.");
        countryCapitals.put("UK", "London");
        countryCapitals.put("France", "Paris");
        countryCapitals.put("Germany", "Berlin");
        countryCapitals.put("Japan", "Tokyo");
        
        System.out.println("Map: " + countryCapitals);
        
        // 1. Using entrySet
        System.out.println("\n1. Using entrySet:");
        for (Map.Entry<String, String> entry : countryCapitals.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
        
        // 2. Using keySet and get
        System.out.println("\n2. Using keySet and get:");
        for (String country : countryCapitals.keySet()) {
            System.out.println(country + " -> " + countryCapitals.get(country));
        }
        
        // 3. Using values (only values)
        System.out.println("\n3. Using values (only values):");
        for (String capital : countryCapitals.values()) {
            System.out.println(capital);
        }
        
        // 4. Using forEach method (Java 8+)
        System.out.println("\n4. Using forEach method (Java 8+):");
        countryCapitals.forEach((country, capital) -> 
            System.out.println(country + " -> " + capital));
        
        // 5. Using Stream API (Java 8+)
        System.out.println("\n5. Using Stream API (Java 8+):");
        countryCapitals.entrySet().stream()
            .filter(entry -> entry.getKey().length() > 2)
            .forEach(entry -> System.out.println(entry.getKey() + " -> " + entry.getValue()));
        
        System.out.println();
    }
    
    /**
     * Demonstrates advanced Map features
     */
    private static void demonstrateAdvancedFeatures() {
        System.out.println("ADVANCED MAP FEATURES");
        System.out.println("--------------------");
        
        // Map with complex keys
        Map<Person, String> personRoles = new HashMap<>();
        
        Person john = new Person("John", 30);
        Person alice = new Person("Alice", 25);
        Person johnDuplicate = new Person("John", 30);
        
        personRoles.put(john, "Developer");
        personRoles.put(alice, "Designer");
        
        System.out.println("Map with Person objects as keys: " + personRoles);
        System.out.println("John's role: " + personRoles.get(john));
        
        // This will return null unless Person class properly implements equals and hashCode
        System.out.println("JohnDuplicate's role: " + personRoles.get(johnDuplicate));
        
        // Nested Maps
        Map<String, Map<String, Integer>> nestedMap = new HashMap<>();
        
        Map<String, Integer> mathScores = new HashMap<>();
        mathScores.put("John", 90);
        mathScores.put("Alice", 95);
        
        Map<String, Integer> scienceScores = new HashMap<>();
        scienceScores.put("John", 85);
        scienceScores.put("Alice", 92);
        
        nestedMap.put("Math", mathScores);
        nestedMap.put("Science", scienceScores);
        
        System.out.println("\nNested Map structure: " + nestedMap);
        System.out.println("John's Math score: " + nestedMap.get("Math").get("John"));
        System.out.println("Alice's Science score: " + nestedMap.get("Science").get("Alice"));
        
        System.out.println();
    }
    
    /**
     * Person class for demonstrating complex keys in Maps
     */
    private static class Person {
        private String name;
        private int age;
        
        public Person(String name, int age) {
            this.name = name;
            this.age = age;
        }
        
        @Override
        public String toString() {
            return name + "(" + age + ")";
        }
        
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            
            Person other = (Person) obj;
            return age == other.age && 
                   (name == null ? other.name == null : name.equals(other.name));
        }
        
        @Override
        public int hashCode() {
            int result = name != null ? name.hashCode() : 0;
            result = 31 * result + age;
            return result;
        }
    }
}
