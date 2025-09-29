package com.tutorial.oop;

import java.util.ArrayList;
import java.util.List;

/**
 * This class demonstrates interfaces in Java.
 * It covers interface declaration, implementation, and advanced interface features.
 */
public class Interfaces {

    public static void main(String[] args) {
        System.out.println("Java Interfaces");
        System.out.println("==============\n");
        
        // Basic interface implementation
        demonstrateBasicInterface();
        
        // Multiple interface implementation
        demonstrateMultipleInterfaces();
        
        // Interface inheritance
        demonstrateInterfaceInheritance();
        
        // Default methods in interfaces
        demonstrateDefaultMethods();
        
        // Static methods in interfaces
        demonstrateStaticMethods();
        
        // Functional interfaces and lambda expressions
        demonstrateFunctionalInterfaces();
        
        // Practical example: Comparable and Comparator
        demonstrateComparableAndComparator();
    }
    
    /**
     * Demonstrates basic interface implementation
     */
    private static void demonstrateBasicInterface() {
        System.out.println("BASIC INTERFACE IMPLEMENTATION");
        System.out.println("----------------------------");
        
        // Creating objects that implement an interface
        InterfacesAnimal dog = new InterfacesDog();
        InterfacesAnimal cat = new InterfacesCat();
        
        // Using interface methods
        dog.makeSound();
        dog.eat();
        
        cat.makeSound();
        cat.eat();
        
        System.out.println();
    }
    
    /**
     * Demonstrates implementing multiple interfaces
     */
    private static void demonstrateMultipleInterfaces() {
        System.out.println("MULTIPLE INTERFACE IMPLEMENTATION");
        System.out.println("-------------------------------");
        
        // Object implementing multiple interfaces
        Duck duck = new Duck();
        
        // Using methods from different interfaces
        duck.makeSound();
        duck.eat();
        duck.swim();
        duck.fly();
        
        // Using the object through different interface references
        InterfacesAnimal animalDuck = duck;
        Swimmer swimmerDuck = duck;
        Flyer flyerDuck = duck;
        
        System.out.println("\nThrough different interface references:");
        animalDuck.makeSound();
        swimmerDuck.swim();
        flyerDuck.fly();
        
        System.out.println();
    }
    
    /**
     * Demonstrates interface inheritance
     */
    private static void demonstrateInterfaceInheritance() {
        System.out.println("INTERFACE INHERITANCE");
        System.out.println("--------------------");
        
        // Creating an object that implements an extended interface
        InterfacesSmartPhone phone = new InterfacesSmartPhone();
        
        // Using methods from the base and extended interfaces
        phone.call("123-456-7890");
        phone.sendText("Hello, Java!");
        phone.browseInternet("www.example.com");
        phone.takePhoto();
        
        System.out.println();
    }
    
    /**
     * Demonstrates default methods in interfaces
     */
    private static void demonstrateDefaultMethods() {
        System.out.println("DEFAULT METHODS IN INTERFACES");
        System.out.println("---------------------------");
        
        // Creating objects that use default methods
        Vehicle car = new Car();
        Vehicle bicycle = new Bicycle();
        
        // Using default and implemented methods
        car.start();
        car.stop();
        car.honk(); // Default method
        
        bicycle.start();
        bicycle.stop();
        bicycle.honk(); // Default method, overridden
        
        System.out.println();
    }
    
    /**
     * Demonstrates static methods in interfaces
     */
    private static void demonstrateStaticMethods() {
        System.out.println("STATIC METHODS IN INTERFACES");
        System.out.println("--------------------------");
        
        // Using static methods directly from the interface
        System.out.println("Math PI: " + MathOperations.PI);
        System.out.println("5 + 3 = " + MathOperations.add(5, 3));
        System.out.println("5 - 3 = " + MathOperations.subtract(5, 3));
        System.out.println("5 * 3 = " + MathOperations.multiply(5, 3));
        
        // Creating an implementation
        MathOperations calculator = new BasicCalculator();
        
        // Using instance methods
        System.out.println("5 / 3 = " + calculator.divide(5, 3));
        
        System.out.println();
    }
    
    /**
     * Demonstrates functional interfaces and lambda expressions
     */
    private static void demonstrateFunctionalInterfaces() {
        System.out.println("FUNCTIONAL INTERFACES AND LAMBDA EXPRESSIONS");
        System.out.println("----------------------------------------");
        
        // Using anonymous class
        Greeting formalGreeting = new Greeting() {
            @Override
            public void greet(String name) {
                System.out.println("Good day, " + name);
            }
        };
        
        // Using lambda expression
        Greeting casualGreeting = (name) -> System.out.println("Hey, " + name + "!");
        
        // Using the interfaces
        formalGreeting.greet("John");
        casualGreeting.greet("Alice");
        
        // More complex lambda with multiple statements
        Greeting complexGreeting = (name) -> {
            String message = "Welcome, " + name + "!";
            System.out.println(message);
            System.out.println("How are you today?");
        };
        
        complexGreeting.greet("Bob");
        
        // Using built-in functional interfaces
        // Runnable (no parameters, no return value)
        Runnable task = () -> System.out.println("Running a task...");
        task.run();
        
        System.out.println();
    }
    
    /**
     * Demonstrates Comparable and Comparator interfaces
     */
    private static void demonstrateComparableAndComparator() {
        System.out.println("COMPARABLE AND COMPARATOR");
        System.out.println("-----------------------");
        
        // Creating a list of persons
        List<Person> people = new ArrayList<>();
        people.add(new Person("Alice", 30));
        people.add(new Person("Bob", 25));
        people.add(new Person("Charlie", 35));
        
        // Before sorting
        System.out.println("Before sorting:");
        for (Person person : people) {
            System.out.println(person);
        }
        
        // Sorting using Comparable (natural ordering by age)
        java.util.Collections.sort(people);
        
        // After sorting
        System.out.println("\nAfter sorting by age (Comparable):");
        for (Person person : people) {
            System.out.println(person);
        }
        
        // Sorting using Comparator (by name)
        java.util.Collections.sort(people, new PersonNameComparator());
        
        // After sorting by name
        System.out.println("\nAfter sorting by name (Comparator):");
        for (Person person : people) {
            System.out.println(person);
        }
        
        // Using lambda as Comparator
        java.util.Collections.sort(people, (p1, p2) -> p1.getAge() - p2.getAge());
        
        // After sorting by age again with lambda
        System.out.println("\nAfter sorting by age again (Lambda Comparator):");
        for (Person person : people) {
            System.out.println(person);
        }
        
        System.out.println();
    }
}

/**
 * Basic interface
 */
interface InterfacesAnimal {
    // Abstract methods (implicitly public and abstract)
    void makeSound();
    void eat();
}

/**
 * Implementation of Animal interface
 */
class InterfacesDog implements InterfacesAnimal {
    @Override
    public void makeSound() {
        System.out.println("Dog barks: Woof! Woof!");
    }
    
    @Override
    public void eat() {
        System.out.println("Dog eats meat");
    }
}

/**
 * Another implementation of Animal interface
 */
class InterfacesCat implements InterfacesAnimal {
    @Override
    public void makeSound() {
        System.out.println("Cat meows: Meow! Meow!");
    }
    
    @Override
    public void eat() {
        System.out.println("Cat eats fish");
    }
}

/**
 * Additional interfaces for multiple implementation
 */
interface Swimmer {
    void swim();
}

interface Flyer {
    void fly();
}

/**
 * Class implementing multiple interfaces
 */
class Duck implements InterfacesAnimal, Swimmer, Flyer {
    @Override
    public void makeSound() {
        System.out.println("Duck quacks: Quack! Quack!");
    }
    
    @Override
    public void eat() {
        System.out.println("Duck eats grains");
    }
    
    @Override
    public void swim() {
        System.out.println("Duck swims in the pond");
    }
    
    @Override
    public void fly() {
        System.out.println("Duck flies in the sky");
    }
}

/**
 * Interface inheritance example
 */
interface InterfacesPhone {
    void call(String number);
    void sendText(String message);
}

interface InterfacesSmartDevice extends InterfacesPhone {
    void browseInternet(String url);
    void takePhoto();
}

/**
 * Implementation of an extended interface
 */
class InterfacesSmartPhone implements InterfacesSmartDevice {
    @Override
    public void call(String number) {
        System.out.println("Calling " + number);
    }
    
    @Override
    public void sendText(String message) {
        System.out.println("Sending text: " + message);
    }
    
    @Override
    public void browseInternet(String url) {
        System.out.println("Browsing: " + url);
    }
    
    @Override
    public void takePhoto() {
        System.out.println("Taking a photo");
    }
}

/**
 * Interface with default methods
 */
interface Vehicle {
    // Abstract methods
    void start();
    void stop();
    
    // Default method with implementation
    default void honk() {
        System.out.println("Beep! Beep!");
    }
}

/**
 * Implementation using default method
 */
class Car implements Vehicle {
    @Override
    public void start() {
        System.out.println("Car engine starts");
    }
    
    @Override
    public void stop() {
        System.out.println("Car engine stops");
    }
    
    // Using the default implementation of honk()
}

/**
 * Implementation overriding default method
 */
class Bicycle implements Vehicle {
    @Override
    public void start() {
        System.out.println("Start pedaling the bicycle");
    }
    
    @Override
    public void stop() {
        System.out.println("Stop pedaling the bicycle");
    }
    
    // Override the default method
    @Override
    public void honk() {
        System.out.println("Ring! Ring!");
    }
}

/**
 * Interface with static methods
 */
interface MathOperations {
    // Constant
    double PI = 3.14159;
    
    // Abstract method
    double divide(double a, double b);
    
    // Static methods
    static int add(int a, int b) {
        return a + b;
    }
    
    static int subtract(int a, int b) {
        return a - b;
    }
    
    static int multiply(int a, int b) {
        return a * b;
    }
}

/**
 * Implementation of interface with static methods
 */
class BasicCalculator implements MathOperations {
    @Override
    public double divide(double a, double b) {
        if (b == 0) {
            return 0; // Avoid division by zero
        }
        return a / b;
    }
}

/**
 * Functional interface (has exactly one abstract method)
 */
@FunctionalInterface
interface Greeting {
    void greet(String name);
}

/**
 * Class for Comparable and Comparator demonstration
 */
class Person implements Comparable<Person> {
    private String name;
    private int age;
    
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    // Implementation of Comparable interface
    @Override
    public int compareTo(Person other) {
        return this.age - other.age; // Sort by age
    }
    
    @Override
    public String toString() {
        return name + " (" + age + " years)";
    }
    
    // Getters
    public String getName() {
        return name;
    }
    
    public int getAge() {
        return age;
    }
}

/**
 * Comparator implementation for sorting by name
 */
class PersonNameComparator implements java.util.Comparator<Person> {
    @Override
    public int compare(Person p1, Person p2) {
        return p1.getName().compareTo(p2.getName()); // Sort by name
    }
}
