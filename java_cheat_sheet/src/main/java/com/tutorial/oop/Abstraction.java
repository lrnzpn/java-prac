package com.tutorial.oop;

/**
 * This class demonstrates abstraction in Java.
 * It covers abstract classes, abstract methods, and interfaces.
 */
public class Abstraction {

    public static void main(String[] args) {
        System.out.println("Java Abstraction");
        System.out.println("===============\n");
        
        // Cannot instantiate abstract classes
        // AbstractVehicle vehicle = new AbstractVehicle("Generic"); // This would cause a compilation error
        
        // Creating concrete implementations
        AbstractVehicle car = new AbstractCar("Toyota");
        AbstractVehicle motorcycle = new AbstractMotorcycle("Honda");
        
        // Using abstract methods
        System.out.println("ABSTRACT CLASS DEMONSTRATION");
        System.out.println("---------------------------");
        car.start();
        car.accelerate();
        car.brake();
        car.stop();
        
        System.out.println();
        
        motorcycle.start();
        motorcycle.accelerate();
        motorcycle.brake();
        motorcycle.stop();
        
        System.out.println();
        
        // Demonstrating interfaces
        demonstrateInterfaces();
        
        // Demonstrating default and static methods in interfaces
        demonstrateDefaultAndStaticMethods();
        
        // Demonstrating functional interfaces
        demonstrateFunctionalInterfaces();
    }
    
    /**
     * Demonstrates interfaces in Java
     */
    private static void demonstrateInterfaces() {
        System.out.println("INTERFACE DEMONSTRATION");
        System.out.println("----------------------");
        
        // Creating objects that implement interfaces
        ElectronicDevice tv = new Television();
        ElectronicDevice phone = new AbstractionSmartphone();
        
        // Using interface methods
        tv.turnOn();
        tv.turnOff();
        
        System.out.println();
        
        phone.turnOn();
        phone.turnOff();
        
        // Multiple interfaces
        System.out.println("\nMultiple interfaces:");
        AbstractionSmartphone smartphone = new AbstractionSmartphone();
        smartphone.makeCall("123-456-7890");
        smartphone.sendMessage("Hello from Java!");
        
        System.out.println();
    }
    
    /**
     * Demonstrates default and static methods in interfaces
     */
    private static void demonstrateDefaultAndStaticMethods() {
        System.out.println("DEFAULT AND STATIC METHODS IN INTERFACES");
        System.out.println("-------------------------------------");
        
        // Using default methods
        ModernDevice laptop = new Laptop();
        laptop.turnOn();
        laptop.connect(); // Default method
        laptop.disconnect(); // Default method
        
        // Using static methods
        System.out.println("\nDevice info: " + ModernDevice.getDeviceInfo());
        
        System.out.println();
    }
    
    /**
     * Demonstrates functional interfaces in Java
     */
    private static void demonstrateFunctionalInterfaces() {
        System.out.println("FUNCTIONAL INTERFACES");
        System.out.println("--------------------");
        
        // Using a functional interface with anonymous class
        Calculator adder = new Calculator() {
            @Override
            public double calculate(double x, double y) {
                return x + y;
            }
        };
        
        System.out.println("Addition: 5 + 3 = " + adder.calculate(5, 3));
        
        // Using lambda expression with functional interface
        Calculator multiplier = (x, y) -> x * y;
        System.out.println("Multiplication: 5 * 3 = " + multiplier.calculate(5, 3));
        
        // More lambda examples
        Calculator divider = (x, y) -> {
            if (y == 0) return 0; // Avoid division by zero
            return x / y;
        };
        
        System.out.println("Division: 10 / 2 = " + divider.calculate(10, 2));
        
        System.out.println();
    }
}

/**
 * Abstract class example
 */
abstract class AbstractVehicle {
    private String brand;
    
    // Constructor in abstract class
    public AbstractVehicle(String brand) {
        this.brand = brand;
    }
    
    // Concrete method
    public void displayBrand() {
        System.out.println("Brand: " + brand);
    }
    
    // Abstract methods (must be implemented by subclasses)
    public abstract void start();
    public abstract void stop();
    public abstract void accelerate();
    public abstract void brake();
    
    // Getter and setter
    public String getBrand() {
        return brand;
    }
    
    public void setBrand(String brand) {
        this.brand = brand;
    }
}

/**
 * Concrete implementation of AbstractVehicle
 */
class AbstractCar extends AbstractVehicle {
    
    public AbstractCar(String brand) {
        super(brand);
    }
    
    // Implementing abstract methods
    @Override
    public void start() {
        System.out.println(getBrand() + " car is starting the engine...");
    }
    
    @Override
    public void stop() {
        System.out.println(getBrand() + " car is stopping the engine...");
    }
    
    @Override
    public void accelerate() {
        System.out.println(getBrand() + " car is accelerating...");
    }
    
    @Override
    public void brake() {
        System.out.println(getBrand() + " car is braking...");
    }
}

/**
 * Another concrete implementation of AbstractVehicle
 */
class AbstractMotorcycle extends AbstractVehicle {
    
    public AbstractMotorcycle(String brand) {
        super(brand);
    }
    
    // Implementing abstract methods
    @Override
    public void start() {
        System.out.println(getBrand() + " motorcycle is kick-starting...");
    }
    
    @Override
    public void stop() {
        System.out.println(getBrand() + " motorcycle is shutting down...");
    }
    
    @Override
    public void accelerate() {
        System.out.println(getBrand() + " motorcycle is revving up...");
    }
    
    @Override
    public void brake() {
        System.out.println(getBrand() + " motorcycle is applying brakes...");
    }
}

/**
 * Interface example
 */
interface ElectronicDevice {
    // Constants (public static final by default)
    String MANUFACTURER = "Generic Electronics";
    
    // Abstract methods (public abstract by default)
    void turnOn();
    void turnOff();
}

/**
 * Class implementing the ElectronicDevice interface
 */
class Television implements ElectronicDevice {
    
    @Override
    public void turnOn() {
        System.out.println("TV is turning on...");
    }
    
    @Override
    public void turnOff() {
        System.out.println("TV is turning off...");
    }
}

/**
 * Additional interfaces for multiple interface demonstration
 */
interface AbstractionPhone {
    void makeCall(String number);
}

interface Messaging {
    void sendMessage(String message);
}

/**
 * Class implementing multiple interfaces
 */
class AbstractionSmartphone implements ElectronicDevice, AbstractionPhone, Messaging {
    
    @Override
    public void turnOn() {
        System.out.println("Smartphone is powering up...");
    }
    
    @Override
    public void turnOff() {
        System.out.println("Smartphone is shutting down...");
    }
    
    @Override
    public void makeCall(String number) {
        System.out.println("Calling " + number + "...");
    }
    
    @Override
    public void sendMessage(String message) {
        System.out.println("Sending message: " + message);
    }
}

/**
 * Interface with default and static methods (Java 8+)
 */
interface ModernDevice {
    // Abstract method
    void turnOn();
    
    // Default method (has implementation)
    default void connect() {
        System.out.println("Device is connecting to network...");
    }
    
    default void disconnect() {
        System.out.println("Device is disconnecting from network...");
    }
    
    // Static method
    static String getDeviceInfo() {
        return "Modern electronic device with network capabilities";
    }
}

/**
 * Class implementing interface with default methods
 */
class Laptop implements ModernDevice {
    
    @Override
    public void turnOn() {
        System.out.println("Laptop is booting up...");
    }
    
    // No need to implement connect() and disconnect() as they have default implementations
}

/**
 * Functional interface (has exactly one abstract method)
 */
@FunctionalInterface
interface Calculator {
    // Single abstract method
    double calculate(double x, double y);
    
    // Can have default and static methods
    default String getOperationName() {
        return "Basic calculation";
    }
}
