package com.tutorial.basics;

/**
 * This class demonstrates methods and functions in Java.
 * It covers method declaration, parameters, return types, overloading, and recursion.
 */
public class MethodsAndFunctions {

    public static void main(String[] args) {
        System.out.println("Java Methods and Functions");
        System.out.println("=========================\n");
        
        // Basic method calls
        greet();
        greet("John");
        
        // Methods with return values
        int sum = add(5, 3);
        System.out.println("Sum: " + sum);
        
        // Method overloading
        demonstrateMethodOverloading();
        
        // Variable arguments (varargs)
        demonstrateVarargs();
        
        // Recursion
        demonstrateRecursion();
        
        // Method scope and variable visibility
        demonstrateMethodScope();
        
        // Pass by value vs. reference
        demonstratePassByValue();
    }
    
    /**
     * Simple method with no parameters and no return value
     */
    private static void greet() {
        System.out.println("Hello, World!");
    }
    
    /**
     * Method with one parameter and no return value
     */
    private static void greet(String name) {
        System.out.println("Hello, " + name + "!");
    }
    
    /**
     * Method with parameters and a return value
     */
    private static int add(int a, int b) {
        return a + b;
    }
    
    /**
     * Demonstrates method overloading in Java
     */
    private static void demonstrateMethodOverloading() {
        System.out.println("\nMETHOD OVERLOADING");
        System.out.println("-----------------");
        
        System.out.println("add(3, 5) = " + add(3, 5));
        System.out.println("add(3.5, 5.2) = " + add(3.5, 5.2));
        System.out.println("add(\"Hello, \", \"World!\") = " + add("Hello, ", "World!"));
        System.out.println("add(1, 2, 3) = " + add(1, 2, 3));
        
        System.out.println();
    }
    
    /**
     * Overloaded method for adding doubles
     */
    private static double add(double a, double b) {
        return a + b;
    }
    
    /**
     * Overloaded method for concatenating strings
     */
    private static String add(String a, String b) {
        return a + b;
    }
    
    /**
     * Overloaded method for adding three integers
     */
    private static int add(int a, int b, int c) {
        return a + b + c;
    }
    
    /**
     * Demonstrates variable arguments (varargs) in Java
     */
    private static void demonstrateVarargs() {
        System.out.println("VARIABLE ARGUMENTS (VARARGS)");
        System.out.println("---------------------------");
        
        System.out.println("sum() = " + sum());
        System.out.println("sum(1) = " + sum(1));
        System.out.println("sum(1, 2) = " + sum(1, 2));
        System.out.println("sum(1, 2, 3, 4, 5) = " + sum(1, 2, 3, 4, 5));
        
        System.out.println();
    }
    
    /**
     * Method with variable arguments (varargs)
     */
    private static int sum(int... numbers) {
        int total = 0;
        for (int num : numbers) {
            total += num;
        }
        return total;
    }
    
    /**
     * Demonstrates recursion in Java
     */
    private static void demonstrateRecursion() {
        System.out.println("RECURSION");
        System.out.println("---------");
        
        // Calculate factorial using recursion
        int n = 5;
        System.out.println(n + "! = " + factorial(n));
        
        // Calculate Fibonacci numbers using recursion
        System.out.println("\nFibonacci sequence (first 10 numbers):");
        for (int i = 0; i < 10; i++) {
            System.out.print(fibonacci(i) + " ");
        }
        System.out.println();
        
        System.out.println();
    }
    
    /**
     * Recursive method to calculate factorial
     */
    private static int factorial(int n) {
        // Base case
        if (n == 0 || n == 1) {
            return 1;
        }
        
        // Recursive case
        return n * factorial(n - 1);
    }
    
    /**
     * Recursive method to calculate Fibonacci numbers
     */
    private static int fibonacci(int n) {
        // Base cases
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        
        // Recursive case
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
    
    /**
     * Demonstrates method scope and variable visibility
     */
    private static void demonstrateMethodScope() {
        System.out.println("METHOD SCOPE AND VARIABLE VISIBILITY");
        System.out.println("---------------------------------");
        
        // Local variable
        int x = 10;
        System.out.println("Local variable x = " + x);
        
        // Block scope
        {
            int y = 20;
            System.out.println("Block variable y = " + y);
            System.out.println("Can access x from outer scope: x = " + x);
        }
        
        // y is not accessible here
        // System.out.println(y); // This would cause a compilation error
        
        // Method parameter
        methodWithParameter(30);
        
        System.out.println();
    }
    
    /**
     * Method with a parameter to demonstrate parameter scope
     */
    private static void methodWithParameter(int param) {
        System.out.println("Parameter value: " + param);
        
        // Parameter is only accessible within this method
        // It shadows any variable with the same name in outer scopes
        int x = 100; // This is a different x than the one in demonstrateMethodScope
        System.out.println("Local variable x (shadows outer x): " + x);
    }
    
    /**
     * Demonstrates pass by value in Java
     */
    private static void demonstratePassByValue() {
        System.out.println("PASS BY VALUE VS. REFERENCE");
        System.out.println("-------------------------");
        
        // Primitive types are passed by value
        int number = 10;
        System.out.println("Before modifyValue: number = " + number);
        modifyValue(number);
        System.out.println("After modifyValue: number = " + number); // Value remains unchanged
        
        // Objects are also passed by value, but the value is a reference
        Person person = new Person("Alice");
        System.out.println("Before modifyPerson: " + person.getName());
        modifyPerson(person);
        System.out.println("After modifyPerson: " + person.getName()); // Object state is modified
        
        // But reassigning the reference doesn't affect the original reference
        System.out.println("Before reassignPerson: " + person.getName());
        reassignPerson(person);
        System.out.println("After reassignPerson: " + person.getName()); // Reference remains unchanged
        
        System.out.println();
    }
    
    /**
     * Method that attempts to modify a primitive value
     */
    private static void modifyValue(int x) {
        x = 20; // This only modifies the local copy
        System.out.println("Inside modifyValue: x = " + x);
    }
    
    /**
     * Method that modifies an object's state
     */
    private static void modifyPerson(Person p) {
        p.setName("Bob"); // This modifies the object that p refers to
        System.out.println("Inside modifyPerson: " + p.getName());
    }
    
    /**
     * Method that attempts to reassign an object reference
     */
    private static void reassignPerson(Person p) {
        p = new Person("Charlie"); // This only reassigns the local reference
        System.out.println("Inside reassignPerson: " + p.getName());
    }
    
    /**
     * Simple Person class for demonstrating object references
     */
    private static class Person {
        private String name;
        
        public Person(String name) {
            this.name = name;
        }
        
        public String getName() {
            return name;
        }
        
        public void setName(String name) {
            this.name = name;
        }
    }
}
