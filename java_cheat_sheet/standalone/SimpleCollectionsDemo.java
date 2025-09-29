import java.util.*;

/**
 * A standalone demo of Java Collections Framework.
 * This class demonstrates Lists, Sets, and Maps with common operations.
 * 
 * To compile and run:
 * javac standalone/SimpleCollectionsDemo.java
 * java -cp standalone SimpleCollectionsDemo
 */
public class SimpleCollectionsDemo {
    
    public static void main(String[] args) {
        System.out.println("Java Collections Framework Demo");
        System.out.println("==============================\n");
        
        demonstrateLists();
        demonstrateSets();
        demonstrateMaps();
    }
    
    private static void demonstrateLists() {
        System.out.println("LISTS DEMONSTRATION");
        System.out.println("-------------------");
        
        // ArrayList - fast random access, dynamic resizing
        List<String> arrayList = new ArrayList<>();
        arrayList.add("Apple");
        arrayList.add("Banana");
        arrayList.add("Cherry");
        arrayList.add("Date");
        arrayList.add("Banana");  // Duplicates allowed
        
        System.out.println("\nArrayList Demo:");
        System.out.println("Size: " + arrayList.size());
        System.out.println("Contains 'Cherry': " + arrayList.contains("Cherry"));
        System.out.println("Index of 'Banana': " + arrayList.indexOf("Banana"));
        System.out.println("Last index of 'Banana': " + arrayList.lastIndexOf("Banana"));
        
        System.out.println("\nIterating through ArrayList:");
        for (String fruit : arrayList) {
            System.out.println("  - " + fruit);
        }
        
        // LinkedList - fast insertion/deletion, slower random access
        LinkedList<String> linkedList = new LinkedList<>();
        linkedList.add("Red");
        linkedList.add("Green");
        linkedList.add("Blue");
        linkedList.addFirst("Black");
        linkedList.addLast("White");
        
        System.out.println("\nLinkedList Demo:");
        System.out.println("Size: " + linkedList.size());
        System.out.println("First element: " + linkedList.getFirst());
        System.out.println("Last element: " + linkedList.getLast());
        
        System.out.println("\nIterating through LinkedList:");
        Iterator<String> iterator = linkedList.iterator();
        while (iterator.hasNext()) {
            System.out.println("  - " + iterator.next());
        }
        
        // List operations
        System.out.println("\nList Operations:");
        List<String> colors = new ArrayList<>(linkedList);
        colors.remove("Green");
        System.out.println("After removing 'Green': " + colors);
        
        colors.set(1, "Yellow");
        System.out.println("After replacing element at index 1: " + colors);
        
        List<String> subList = colors.subList(1, 3);
        System.out.println("Sublist from index 1 to 3 (exclusive): " + subList);
        
        Collections.sort(colors);
        System.out.println("After sorting: " + colors);
        
        Collections.reverse(colors);
        System.out.println("After reversing: " + colors);
        
        System.out.println();
    }
    
    private static void demonstrateSets() {
        System.out.println("SETS DEMONSTRATION");
        System.out.println("-----------------");
        
        // HashSet - fast operations, unordered
        Set<String> hashSet = new HashSet<>();
        hashSet.add("Dog");
        hashSet.add("Cat");
        hashSet.add("Bird");
        hashSet.add("Dog");  // Duplicate not added
        
        System.out.println("\nHashSet Demo:");
        System.out.println("Size: " + hashSet.size());
        System.out.println("Contains 'Cat': " + hashSet.contains("Cat"));
        System.out.println("Elements: " + hashSet);
        
        // LinkedHashSet - maintains insertion order
        Set<String> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add("Dog");
        linkedHashSet.add("Cat");
        linkedHashSet.add("Bird");
        
        System.out.println("\nLinkedHashSet Demo (maintains insertion order):");
        System.out.println("Elements: " + linkedHashSet);
        
        // TreeSet - sorted order
        Set<String> treeSet = new TreeSet<>();
        treeSet.add("Dog");
        treeSet.add("Cat");
        treeSet.add("Bird");
        treeSet.add("Ant");
        
        System.out.println("\nTreeSet Demo (sorted order):");
        System.out.println("Elements: " + treeSet);
        
        // Set operations
        System.out.println("\nSet Operations:");
        
        Set<Integer> set1 = new HashSet<>(Arrays.asList(1, 2, 3, 4, 5));
        Set<Integer> set2 = new HashSet<>(Arrays.asList(3, 4, 5, 6, 7));
        
        System.out.println("Set 1: " + set1);
        System.out.println("Set 2: " + set2);
        
        // Union
        Set<Integer> union = new HashSet<>(set1);
        union.addAll(set2);
        System.out.println("Union: " + union);
        
        // Intersection
        Set<Integer> intersection = new HashSet<>(set1);
        intersection.retainAll(set2);
        System.out.println("Intersection: " + intersection);
        
        // Difference (set1 - set2)
        Set<Integer> difference = new HashSet<>(set1);
        difference.removeAll(set2);
        System.out.println("Difference (set1 - set2): " + difference);
        
        System.out.println();
    }
    
    private static void demonstrateMaps() {
        System.out.println("MAPS DEMONSTRATION");
        System.out.println("-----------------");
        
        // HashMap - fast operations, unordered
        Map<String, Integer> hashMap = new HashMap<>();
        hashMap.put("Alice", 25);
        hashMap.put("Bob", 30);
        hashMap.put("Charlie", 35);
        hashMap.put("Alice", 26);  // Overwrites previous value
        
        System.out.println("\nHashMap Demo:");
        System.out.println("Size: " + hashMap.size());
        System.out.println("Contains key 'Bob': " + hashMap.containsKey("Bob"));
        System.out.println("Contains value 35: " + hashMap.containsValue(35));
        System.out.println("Value for 'Alice': " + hashMap.get("Alice"));
        
        // LinkedHashMap - maintains insertion order
        Map<String, Integer> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put("Alice", 25);
        linkedHashMap.put("Bob", 30);
        linkedHashMap.put("Charlie", 35);
        
        System.out.println("\nLinkedHashMap Demo (maintains insertion order):");
        System.out.println("Entries: " + linkedHashMap);
        
        // TreeMap - sorted by keys
        Map<String, Integer> treeMap = new TreeMap<>();
        treeMap.put("Charlie", 35);
        treeMap.put("Alice", 25);
        treeMap.put("Bob", 30);
        
        System.out.println("\nTreeMap Demo (sorted by keys):");
        System.out.println("Entries: " + treeMap);
        
        // Iterating through a Map
        System.out.println("\nIterating through HashMap:");
        
        // Using entrySet
        System.out.println("Using entrySet:");
        for (Map.Entry<String, Integer> entry : hashMap.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }
        
        // Using keySet
        System.out.println("\nUsing keySet:");
        for (String key : hashMap.keySet()) {
            System.out.println("  " + key + " -> " + hashMap.get(key));
        }
        
        // Map operations
        System.out.println("\nMap Operations:");
        
        // getOrDefault
        System.out.println("getOrDefault for 'David': " + hashMap.getOrDefault("David", 0));
        
        // putIfAbsent
        hashMap.putIfAbsent("David", 40);
        System.out.println("After putIfAbsent: " + hashMap);
        
        // compute
        hashMap.compute("Alice", (key, value) -> value + 5);
        System.out.println("After compute (Alice + 5): " + hashMap);
        
        // remove
        hashMap.remove("Charlie");
        System.out.println("After removing 'Charlie': " + hashMap);
        
        System.out.println();
    }
}
