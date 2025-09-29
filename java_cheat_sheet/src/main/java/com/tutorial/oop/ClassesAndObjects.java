package com.tutorial.oop;

/**
 * This class demonstrates classes and objects in Java.
 * It covers class definition, object creation, constructors, and instance methods.
 */
public class ClassesAndObjects {

    public static void main(String[] args) {
        System.out.println("Java Classes and Objects");
        System.out.println("======================\n");
        
        // Creating objects
        ClassesCar car1 = new ClassesCar("Toyota", "Corolla", 2022);
        ClassesCar car2 = new ClassesCar("Honda", "Civic", 2021);
        
        // Using objects
        System.out.println("Car 1: " + car1.getMake() + " " + car1.getModel() + " (" + car1.getYear() + ")");
        System.out.println("Car 2: " + car2.getMake() + " " + car2.getModel() + " (" + car2.getYear() + ")");
        
        // Calling instance methods
        car1.start();
        car1.accelerate(60);
        car1.brake();
        car1.stop();
        
        System.out.println();
        
        // Using different constructors
        ClassesRectangle rect1 = new ClassesRectangle(5, 10);
        ClassesRectangle rect2 = new ClassesRectangle(7);
        ClassesRectangle rect3 = new ClassesRectangle();
        
        System.out.println("Rectangle 1: " + rect1.getWidth() + " x " + rect1.getHeight() + 
                          ", Area: " + rect1.calculateArea());
        System.out.println("Rectangle 2: " + rect2.getWidth() + " x " + rect2.getHeight() + 
                          ", Area: " + rect2.calculateArea());
        System.out.println("Rectangle 3: " + rect3.getWidth() + " x " + rect3.getHeight() + 
                          ", Area: " + rect3.calculateArea());
        
        System.out.println();
        
        // Static members
        System.out.println("Number of cars created: " + ClassesCar.getNumberOfCars());
        
        // Anonymous objects
        System.out.println("Area of anonymous rectangle: " + 
                          new ClassesRectangle(8, 4).calculateArea());
    }
}

/**
 * Car class to demonstrate class definition and object creation
 */
class ClassesCar {
    // Instance variables (fields)
    private String make;
    private String model;
    private int year;
    private boolean isRunning;
    private int currentSpeed;
    
    // Static variable (shared among all instances)
    private static int numberOfCars = 0;
    
    // Constructor
    public ClassesCar(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.isRunning = false;
        this.currentSpeed = 0;
        numberOfCars++;
    }
    
    // Instance methods
    public void start() {
        if (!isRunning) {
            isRunning = true;
            System.out.println(make + " " + model + " is starting...");
        } else {
            System.out.println(make + " " + model + " is already running.");
        }
    }
    
    public void stop() {
        if (isRunning) {
            isRunning = false;
            currentSpeed = 0;
            System.out.println(make + " " + model + " is stopping...");
        } else {
            System.out.println(make + " " + model + " is already stopped.");
        }
    }
    
    public void accelerate(int speedIncrease) {
        if (isRunning) {
            currentSpeed += speedIncrease;
            System.out.println(make + " " + model + " is accelerating to " + currentSpeed + " mph.");
        } else {
            System.out.println("Cannot accelerate. " + make + " " + model + " is not running.");
        }
    }
    
    public void brake() {
        if (currentSpeed > 0) {
            System.out.println(make + " " + model + " is braking...");
            currentSpeed = Math.max(0, currentSpeed - 20);
            System.out.println("Current speed: " + currentSpeed + " mph");
        } else {
            System.out.println(make + " " + model + " is already stopped.");
        }
    }
    
    // Getters and setters
    public String getMake() {
        return make;
    }
    
    public void setMake(String make) {
        this.make = make;
    }
    
    public String getModel() {
        return model;
    }
    
    public void setModel(String model) {
        this.model = model;
    }
    
    public int getYear() {
        return year;
    }
    
    public void setYear(int year) {
        this.year = year;
    }
    
    // Static method
    public static int getNumberOfCars() {
        return numberOfCars;
    }
}

/**
 * Rectangle class to demonstrate constructor overloading
 */
class ClassesRectangle {
    // Instance variables
    private double width;
    private double height;
    
    // Constructor with two parameters
    public ClassesRectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }
    
    // Constructor with one parameter (square)
    public ClassesRectangle(double side) {
        this(side, side); // Calling another constructor
    }
    
    // Default constructor
    public ClassesRectangle() {
        this(1.0, 1.0); // Default size 1x1
    }
    
    // Instance method
    public double calculateArea() {
        return width * height;
    }
    
    // Getters and setters
    public double getWidth() {
        return width;
    }
    
    public void setWidth(double width) {
        this.width = width;
    }
    
    public double getHeight() {
        return height;
    }
    
    public void setHeight(double height) {
        this.height = height;
    }
}
