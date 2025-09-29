# Standalone Java Examples

This directory contains standalone Java examples that demonstrate key concepts from the tutorial without requiring Maven or Spring.

## Available Examples

1. **SimpleSwingDemo.java** - Demonstrates Swing GUI components, layouts, and event handling
2. **SimpleCollectionsDemo.java** - Shows how to use Lists, Sets, and Maps with common operations
3. **SimpleOOPDemo.java** - Illustrates classes, inheritance, polymorphism, encapsulation, and interfaces

## How to Run

You can run these examples using the provided script from the parent directory:

```bash
# From the parent directory
./run-standalone.sh swing       # Run the Swing Components Demo
./run-standalone.sh collections # Run the Collections Framework Demo
./run-standalone.sh oop         # Run the Object-Oriented Programming Demo
```

Or you can compile and run them directly:

```bash
# Compile
javac SimpleSwingDemo.java

# Run (from this directory)
java SimpleSwingDemo
```

## Example Contents

### SimpleSwingDemo.java

This example demonstrates:
- Basic Swing components (buttons, text fields, labels, etc.)
- Different layout managers (Flow, Border, Grid, Box, GridBag)
- Event handling with ActionListener
- Tabbed panes and panels

### SimpleCollectionsDemo.java

This example demonstrates:
- Lists (ArrayList, LinkedList)
- Sets (HashSet, LinkedHashSet, TreeSet)
- Maps (HashMap, LinkedHashMap, TreeMap)
- Common operations on collections
- Iterating through collections

### SimpleOOPDemo.java

This example demonstrates:
- Classes and objects
- Inheritance
- Polymorphism (method overloading and overriding)
- Encapsulation
- Interfaces
- Abstract classes

These examples are designed to be self-contained and can be run with just the JDK installed.
