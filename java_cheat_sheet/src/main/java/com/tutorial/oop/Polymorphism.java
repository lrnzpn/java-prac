package com.tutorial.oop;

/**
 * This class demonstrates polymorphism in Java.
 * It covers method overriding, method overloading, and runtime polymorphism.
 */
public class Polymorphism {

    public static void main(String[] args) {
        System.out.println("Java Polymorphism");
        System.out.println("================\n");
        
        // Demonstrating method overloading (compile-time polymorphism)
        demonstrateMethodOverloading();
        
        // Demonstrating method overriding and runtime polymorphism
        demonstrateMethodOverriding();
        
        // Demonstrating polymorphic variables and method calls
        demonstratePolymorphicVariables();
        
        // Demonstrating instanceof operator and casting
        demonstrateInstanceofAndCasting();
    }
    
    /**
     * Demonstrates method overloading (compile-time polymorphism)
     */
    private static void demonstrateMethodOverloading() {
        System.out.println("METHOD OVERLOADING (COMPILE-TIME POLYMORPHISM)");
        System.out.println("-------------------------------------------");
        
        PolymorphismCalculator calc = new PolymorphismCalculator();
        
        // Different versions of the add method
        System.out.println("Adding two integers: " + calc.add(5, 3));
        System.out.println("Adding three integers: " + calc.add(5, 3, 2));
        System.out.println("Adding two doubles: " + calc.add(5.5, 3.3));
        System.out.println("Concatenating two strings: " + calc.add("Hello, ", "World!"));
        
        System.out.println();
    }
    
    /**
     * Demonstrates method overriding and runtime polymorphism
     */
    private static void demonstrateMethodOverriding() {
        System.out.println("METHOD OVERRIDING (RUNTIME POLYMORPHISM)");
        System.out.println("--------------------------------------");
        
        // Creating objects of different shapes
        PolymorphismShape circle = new PolymorphismCircle("Red", 5.0);
        PolymorphismShape rectangle = new PolymorphismRectangle("Blue", 4.0, 6.0);
        PolymorphismShape triangle = new PolymorphismTriangle("Green", 3.0, 4.0, 5.0);
        
        // Calling the overridden methods
        System.out.println("Circle area: " + circle.calculateArea());
        System.out.println("Rectangle area: " + rectangle.calculateArea());
        System.out.println("Triangle area: " + triangle.calculateArea());
        
        System.out.println("\nShape descriptions:");
        circle.displayInfo();
        rectangle.displayInfo();
        triangle.displayInfo();
        
        System.out.println();
    }
    
    /**
     * Demonstrates polymorphic variables and method calls
     */
    private static void demonstratePolymorphicVariables() {
        System.out.println("POLYMORPHIC VARIABLES AND METHOD CALLS");
        System.out.println("------------------------------------");
        
        // Array of Shape references
        PolymorphismShape[] shapes = new PolymorphismShape[3];
        shapes[0] = new PolymorphismCircle("Yellow", 3.0);
        shapes[1] = new PolymorphismRectangle("Purple", 2.0, 7.0);
        shapes[2] = new PolymorphismTriangle("Orange", 5.0, 5.0, 5.0);
        
        // Polymorphic method calls
        System.out.println("Areas of different shapes:");
        for (PolymorphismShape shape : shapes) {
            System.out.println(shape.getClass().getSimpleName() + ": " + shape.calculateArea());
        }
        
        // Polymorphism with interfaces
        System.out.println("\nDrawable objects:");
        Drawable[] drawables = new Drawable[3];
        drawables[0] = new PolymorphismCircle("Black", 2.0);
        drawables[1] = new PolymorphismRectangle("White", 3.0, 3.0);
        drawables[2] = new Line("Gray", 10.0);
        
        for (Drawable drawable : drawables) {
            drawable.draw();
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates instanceof operator and casting
     */
    private static void demonstrateInstanceofAndCasting() {
        System.out.println("INSTANCEOF OPERATOR AND CASTING");
        System.out.println("-----------------------------");
        
        // Creating a shape that is actually a circle
        PolymorphismShape shape = new PolymorphismCircle("Pink", 4.0);
        
        // Using instanceof to check the actual type
        if (shape instanceof PolymorphismCircle) {
            System.out.println("The shape is a Circle");
            
            // Downcasting to access Circle-specific methods
            PolymorphismCircle circle = (PolymorphismCircle) shape;
            System.out.println("Circle radius: " + circle.getRadius());
        }
        
        // Creating an array of shapes
        PolymorphismShape[] shapes = {
            new PolymorphismCircle("Red", 2.0),
            new PolymorphismRectangle("Blue", 3.0, 4.0),
            new PolymorphismTriangle("Green", 3.0, 4.0, 5.0)
        };
        
        // Processing each shape based on its actual type
        for (PolymorphismShape s : shapes) {
            System.out.print("This shape is a ");
            
            if (s instanceof PolymorphismCircle) {
                PolymorphismCircle c = (PolymorphismCircle) s;
                System.out.println("Circle with radius " + c.getRadius());
            } else if (s instanceof PolymorphismRectangle) {
                PolymorphismRectangle r = (PolymorphismRectangle) s;
                System.out.println("Rectangle with width " + r.getWidth() + 
                                 " and height " + r.getHeight());
            } else if (s instanceof PolymorphismTriangle) {
                PolymorphismTriangle t = (PolymorphismTriangle) s;
                System.out.println("Triangle with sides " + t.getSideA() + ", " + 
                                 t.getSideB() + ", and " + t.getSideC());
            } else {
                System.out.println("unknown shape");
            }
        }
        
        System.out.println();
    }
}

/**
 * Calculator class to demonstrate method overloading
 */
class PolymorphismCalculator {
    // Method overloading: same name, different parameters
    
    // Version 1: two integers
    public int add(int a, int b) {
        return a + b;
    }
    
    // Version 2: three integers
    public int add(int a, int b, int c) {
        return a + b + c;
    }
    
    // Version 3: two doubles
    public double add(double a, double b) {
        return a + b;
    }
    
    // Version 4: two strings
    public String add(String a, String b) {
        return a + b;
    }
}

/**
 * Drawable interface for polymorphism demonstration
 */
interface Drawable {
    void draw();
}

/**
 * Base Shape class for polymorphism demonstration
 */
class PolymorphismShape {
    private String color;
    
    public PolymorphismShape(String color) {
        this.color = color;
    }
    
    // Method to be overridden by subclasses
    public double calculateArea() {
        return 0.0; // Default implementation
    }
    
    public void displayInfo() {
        System.out.println("This is a shape with color: " + color);
    }
    
    // Getter and setter
    public String getColor() {
        return color;
    }
    
    public void setColor(String color) {
        this.color = color;
    }
}

/**
 * PolymorphismPolymorphismCircle class that extends Shape and implements Drawable
 */
class PolymorphismCircle extends PolymorphismShape implements Drawable {
    private double radius;
    
    public PolymorphismCircle(String color, double radius) {
        super(color);
        this.radius = radius;
    }
    
    // Override the calculateArea method
    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
    
    // Override the displayInfo method
    @Override
    public void displayInfo() {
        System.out.println("This is a " + getColor() + " circle with radius " + radius);
    }
    
    // Implement the draw method from Drawable interface
    @Override
    public void draw() {
        System.out.println("Drawing a " + getColor() + " circle");
    }
    
    // Circle-specific method
    public double getRadius() {
        return radius;
    }
}

/**
 * Rectangle class that extends Shape and implements Drawable
 */
class PolymorphismRectangle extends PolymorphismShape implements Drawable {
    private double width;
    private double height;
    
    public PolymorphismRectangle(String color, double width, double height) {
        super(color);
        this.width = width;
        this.height = height;
    }
    
    // Override the calculateArea method
    @Override
    public double calculateArea() {
        return width * height;
    }
    
    // Override the displayInfo method
    @Override
    public void displayInfo() {
        System.out.println("This is a " + getColor() + " rectangle with width " + 
                         width + " and height " + height);
    }
    
    // Implement the draw method from Drawable interface
    @Override
    public void draw() {
        System.out.println("Drawing a " + getColor() + " rectangle");
    }
    
    // Rectangle-specific methods
    public double getWidth() {
        return width;
    }
    
    public double getHeight() {
        return height;
    }
}

/**
 * Triangle class that extends Shape
 */
class PolymorphismTriangle extends PolymorphismShape {
    private double sideA;
    private double sideB;
    private double sideC;
    
    public PolymorphismTriangle(String color, double sideA, double sideB, double sideC) {
        super(color);
        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = sideC;
    }
    
    // Override the calculateArea method using Heron's formula
    @Override
    public double calculateArea() {
        // Semi-perimeter
        double s = (sideA + sideB + sideC) / 2;
        // Heron's formula
        return Math.sqrt(s * (s - sideA) * (s - sideB) * (s - sideC));
    }
    
    // Override the displayInfo method
    @Override
    public void displayInfo() {
        System.out.println("This is a " + getColor() + " triangle with sides " + 
                         sideA + ", " + sideB + ", and " + sideC);
    }
    
    // Triangle-specific methods
    public double getSideA() {
        return sideA;
    }
    
    public double getSideB() {
        return sideB;
    }
    
    public double getSideC() {
        return sideC;
    }
}

/**
 * Line class that implements Drawable but doesn't extend Shape
 */
class Line implements Drawable {
    private String color;
    private double length;
    
    public Line(String color, double length) {
        this.color = color;
        this.length = length;
    }
    
    // Implement the draw method from Drawable interface
    @Override
    public void draw() {
        System.out.println("Drawing a " + color + " line of length " + length);
    }
}
