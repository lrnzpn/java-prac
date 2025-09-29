# Simple GUI Practice Project

This project is designed to help you learn and practice Java Swing GUI development through simple examples and demonstrations.

## Project Structure

```
simple_gui_practice/
├── src/
│   ├── SimpleWindow.java            # Basic window creation (reference)
│   ├── SimpleWindowUnsolved.java     # Basic window creation (practice)
│   ├── SimpleWindowSolutions.java   # Basic window creation (solutions)
│   ├── ComponentsDemo.java          # Various Swing components (reference)
│   ├── ComponentsDemoUnsolved.java  # Various Swing components (practice)
│   ├── ComponentsDemoSolutions.java # Various Swing components (solutions)
│   └── LayoutsDemo.java             # Different layout managers
└── README.md                        # This file
```

## What You'll Learn

### SimpleWindow Files
These files demonstrate the most basic concepts of creating a GUI window:

1. **Creating a JFrame**
   - Setting up a basic window
   - Configuring window properties
   - Handling window closing

2. **Adding Components**
   - Adding a simple label to the window
   - Setting component properties

3. **Event Dispatch Thread**
   - Using SwingUtilities.invokeLater() for thread safety

### ComponentsDemo Files
These files showcase various Swing components and their usage:

1. **Basic Components**
   - Labels
   - Buttons
   - Text fields and text areas

2. **Selection Components**
   - Checkboxes
   - Radio buttons
   - Combo boxes

3. **Advanced Components**
   - Tabbed panes
   - Sliders
   - Progress bars

4. **Event Handling**
   - Action listeners
   - Item listeners
   - Change listeners

5. **Panels and Layouts**
   - Organizing components with panels
   - Using different layout managers

### LayoutsDemo.java
This file focuses on the different layout managers available in Swing:

1. **FlowLayout**
   - Default layout for JPanel
   - Components arranged in a row, wrapping as needed

2. **BorderLayout**
   - Default layout for JFrame
   - Five regions: North, South, East, West, and Center

3. **GridLayout**
   - Equal-sized cells in a grid
   - Good for calculator-like interfaces

4. **BoxLayout**
   - Arranges components in a single row or column
   - Useful for toolbars or stacking components

5. **GridBagLayout**
   - Most flexible but complex layout manager
   - Components can span multiple rows/columns
   - Different sizing and positioning options

## How to Run

Compile and run each Java file separately:

```bash
# Compile
javac src/SimpleWindowUnsolved.java
javac src/SimpleWindowSolutions.java
javac src/ComponentsDemoUnsolved.java
javac src/ComponentsDemoSolutions.java
javac src/LayoutsDemo.java

# Run
java -cp src SimpleWindowUnsolved
java -cp src SimpleWindowSolutions
java -cp src ComponentsDemoUnsolved
java -cp src ComponentsDemoSolutions
java -cp src LayoutsDemo
```

## Practice Suggestions

1. Start with the unsolved exercises in SimpleWindowUnsolved.java
2. Try to complete the TODOs on your own without looking at the solutions
3. After attempting the exercises, check your solutions against SimpleWindowSolutions.java
4. Move on to ComponentsDemoUnsolved.java for more advanced practice
5. Complete the TODOs to build a more complex interface with multiple components
6. Check your work against ComponentsDemoSolutions.java
7. Study LayoutsDemo.java to understand how to organize components with different layouts
8. Modify the examples to experiment with different properties and layouts
9. Try combining different components and layouts to create your own interfaces

## Further Learning

- Learn about more advanced Swing components like JTable, JTree, and JList
- Explore the Model-View-Controller (MVC) pattern in Swing applications
- Study Java's Graphics2D API for custom drawing and animation
- Look into JavaFX as a modern alternative to Swing
- Explore third-party libraries like MigLayout for more flexible layouts
