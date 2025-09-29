# Java Spring GUI Tutorial

This comprehensive tutorial covers Java programming fundamentals, object-oriented concepts, and GUI development with Spring Framework integration. It's designed for beginners who want to learn Java and build practical graphical applications.

## Contents

### 1. [Java Basics](src/main/java/com/tutorial/basics)
- **[Variables and Data Types](src/main/java/com/tutorial/basics/VariablesAndDataTypes.java)**: Primitive types, reference types, variable declaration and scope
- **[Control Structures](src/main/java/com/tutorial/basics/ControlStructures.java)**: Conditional statements, loops, switch statements
- **[Arrays and Loops](src/main/java/com/tutorial/basics/ArraysAndLoops.java)**: One-dimensional arrays, multi-dimensional arrays, different types of loops
- **[Methods and Functions](src/main/java/com/tutorial/basics/MethodsAndFunctions.java)**: Method declaration, parameters, return types, overloading, recursion

### 2. [Object-Oriented Programming](src/main/java/com/tutorial/oop)
- **[Classes and Objects](src/main/java/com/tutorial/oop/ClassesAndObjects.java)**: Class definition, object creation, constructors, instance methods
- **[Inheritance](src/main/java/com/tutorial/oop/Inheritance.java)**: Class hierarchy, method overriding, 'super' keyword
- **[Encapsulation](src/main/java/com/tutorial/oop/Encapsulation.java)**: Access modifiers, getters, setters, data hiding
- **[Polymorphism](src/main/java/com/tutorial/oop/Polymorphism.java)**: Method overloading, method overriding, runtime polymorphism
- **[Abstraction](src/main/java/com/tutorial/oop/Abstraction.java)**: Abstract classes, abstract methods
- **[Interfaces](src/main/java/com/tutorial/oop/Interfaces.java)**: Interface declaration, implementation, functional interfaces

### 3. [Java Collections](src/main/java/com/tutorial/collections)
- **[Lists](src/main/java/com/tutorial/collections/JavaLists.java)**: ArrayList, LinkedList, Vector, common operations
- **[Maps](src/main/java/com/tutorial/collections/JavaMaps.java)**: HashMap, LinkedHashMap, TreeMap, Hashtable
- **[Sets](src/main/java/com/tutorial/collections/JavaSets.java)**: HashSet, LinkedHashSet, TreeSet, EnumSet
- **[Matrices](src/main/java/com/tutorial/collections/Matrices.java)**: Matrix creation, operations, algorithms

### 4. [GUI Development](src/main/java/com/tutorial/gui)
- **[Swing Basics](src/main/java/com/tutorial/gui/SwingBasics.java)**: Creating windows, adding components, handling events
- **[JavaFX Integration](src/main/java/com/tutorial/gui/JavaFXIntegration.java)**: Modern UI components, layouts, styling
- **[Spring Integration with GUI](src/main/java/com/tutorial/gui/SpringIntegration.java)**: Dependency injection in GUI applications

### 5. [Practice Projects](src/main/java/com/tutorial/projects)
- **[To-Do List Application](src/main/java/com/tutorial/projects/TodoListApp.java)**: Task management with Spring and Swing
- **[Simple Calculator](src/main/java/com/tutorial/projects/SimpleCalculator.java)**: Basic calculator with arithmetic operations
- **[Address Book](src/main/java/com/tutorial/projects/AddressBook.java)**: Contact management with data persistence

## Key Concepts Covered

- Java syntax and programming fundamentals
- Object-oriented programming principles
- Data structures and collections
- GUI development with Swing and JavaFX
- Spring Framework integration
- MVC architecture pattern
- Event-driven programming
- File I/O operations
- Exception handling

## Installation & Setup

### Quick Start

1. Install JDK 11 or higher
2. Install Maven (optional for standalone examples)
3. Clone this repository
4. Run the setup script to fix issues and prepare the tutorial:
   ```bash
   ./tutorial-tools.sh setup
   ```
5. Run examples using:
   ```bash
   # For Maven-based examples (if Maven is installed)
   ./tutorial-tools.sh run <example-name>
   
   # For standalone examples (no Maven required)
   ./tutorial-tools.sh standalone <example-name>
   ```

6. If you encounter any issues, fix them with:
   ```bash
   ./tutorial-tools.sh fix
   ```

### Prerequisites

- JDK 11 or higher
- Maven
- Basic understanding of programming concepts

### Detailed Installation Guide

For detailed installation instructions, environment setup, and troubleshooting tips, see the [TUTORIAL_GUIDE.md](TUTORIAL_GUIDE.md) file.

## Running the Examples

Each example can be run individually:

1. Navigate to the specific class file
2. Right-click and select "Run as Java Application" in your IDE
3. For Spring applications, the main class will bootstrap the Spring context

### Standalone Examples (No Maven Required)

If you want to see quick demos without installing Maven, use the standalone examples:

```bash
# Run the Simple GUI Demo
./tutorial-tools.sh standalone simple

# Run the Swing Components Demo
./tutorial-tools.sh standalone swing

# Run the Collections Framework Demo
./tutorial-tools.sh standalone collections

# Run the Object-Oriented Programming Demo
./tutorial-tools.sh standalone oop
```

These examples demonstrate key concepts from the tutorial and only require the JDK to run (no Maven or additional dependencies).

#### New Features in the Swing Demo

**1. Multiple Checkbox Selection Example**

The Swing Components Demo includes a tab demonstrating how to use multiple checkboxes for selecting multiple items. This example shows:

- How to create and arrange multiple checkboxes in a grid layout
- How to check which checkboxes are selected
- How to implement "Select All" and "Select None" functionality
- How to display the selected items

**2. UI Interaction Logging**

A new "UI Interaction Log" tab has been added that demonstrates:

- Real-time logging of user interactions with the UI
- How to redirect console output to a GUI component
- Timestamped event tracking
- How to provide visual feedback when users interact with components

All UI components in the demo now provide visual feedback and log their interactions, making it easier to understand how Swing events work.

To see these examples, run:
```bash
./tutorial-tools.sh standalone swing
```
and explore the different tabs, especially "Multiple Checkboxes" and "UI Interaction Log".

## Project Structure

```
├── src/main/java/com/tutorial/
│   ├── basics/         # Java fundamentals
│   ├── oop/            # Object-oriented programming concepts
│   ├── collections/    # Data structures and collections
│   ├── gui/            # GUI development with Swing and JavaFX
│   └── projects/       # Complete practice applications
│
├── standalone/        # Standalone examples (no Maven required)
│   ├── SimpleSwingDemo.java      # Swing components and layouts
│   ├── SimpleCollectionsDemo.java # Collections framework
│   └── SimpleOOPDemo.java        # Object-oriented programming
│
├── SimpleGUI.java     # Very simple GUI example
└── tutorial-tools.sh  # All-in-one script for running examples and fixing issues
```

This tutorial is designed to be hands-on, with each example building on previous concepts. The practice projects demonstrate how to combine all the learned concepts into complete applications.
