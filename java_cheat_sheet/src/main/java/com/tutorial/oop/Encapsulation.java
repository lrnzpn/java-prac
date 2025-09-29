package com.tutorial.oop;

/**
 * This class demonstrates encapsulation in Java.
 * It covers access modifiers, getters, setters, and data hiding.
 */
public class Encapsulation {

    public static void main(String[] args) {
        System.out.println("Java Encapsulation");
        System.out.println("=================\n");
        
        // Creating a BankAccount object
        BankAccount account = new BankAccount("123456789", "John Doe");
        
        // Initial state
        System.out.println("Initial account state:");
        account.displayAccountInfo();
        
        // Deposit and withdraw
        System.out.println("\nPerforming transactions:");
        account.deposit(1000);
        account.withdraw(300);
        
        // Try to withdraw more than the balance
        account.withdraw(800);
        
        // Try to set a negative balance directly (won't work due to encapsulation)
        // account.balance = -5000; // This would cause a compilation error
        
        // Using the setter (with validation)
        account.setAccountNumber("987654321");
        // Try to set an invalid account number
        account.setAccountNumber("123"); // Too short, won't change
        
        // Final state
        System.out.println("\nFinal account state:");
        account.displayAccountInfo();
        
        System.out.println();
        
        // Demonstrating access modifiers
        demonstrateAccessModifiers();
        
        // Demonstrating immutable objects
        demonstrateImmutableObjects();
    }
    
    /**
     * Demonstrates access modifiers in Java
     */
    private static void demonstrateAccessModifiers() {
        System.out.println("ACCESS MODIFIERS");
        System.out.println("---------------");
        
        AccessModifierDemo demo = new AccessModifierDemo();
        
        // Accessing public members
        System.out.println("Public variable: " + demo.publicVar);
        demo.publicMethod();
        
        // Accessing protected members
        // Only accessible within the same package or by subclasses
        
        // Accessing default (package-private) members
        // Only accessible within the same package
        
        // Accessing private members
        // Not accessible outside the class
        // System.out.println(demo.privateVar); // This would cause a compilation error
        // demo.privateMethod(); // This would cause a compilation error
        
        // Using public methods to access private data (proper encapsulation)
        System.out.println("Accessing private data through public method: " + 
                          demo.getPrivateVar());
        
        System.out.println();
    }
    
    /**
     * Demonstrates immutable objects in Java
     */
    private static void demonstrateImmutableObjects() {
        System.out.println("IMMUTABLE OBJECTS");
        System.out.println("----------------");
        
        // Creating an immutable object
        ImmutablePerson person = new ImmutablePerson("Alice", 30);
        System.out.println("Person: " + person.getName() + ", " + person.getAge());
        
        // Cannot modify the object
        // person.setName("Bob"); // No setter methods available
        
        // To "change" an immutable object, you create a new one
        ImmutablePerson olderPerson = person.withAge(31);
        System.out.println("Original person: " + person.getName() + ", " + person.getAge());
        System.out.println("New person: " + olderPerson.getName() + ", " + olderPerson.getAge());
        
        System.out.println();
    }
}

/**
 * BankAccount class to demonstrate encapsulation
 */
class BankAccount {
    // Private fields (data hiding)
    private String accountNumber;
    private String accountHolder;
    private double balance;
    
    // Constructor
    public BankAccount(String accountNumber, String accountHolder) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = 0.0;
    }
    
    // Public methods to access and modify private fields (controlled access)
    
    // Getter methods
    public String getAccountNumber() {
        return accountNumber;
    }
    
    public String getAccountHolder() {
        return accountHolder;
    }
    
    public double getBalance() {
        return balance;
    }
    
    // Setter methods with validation
    public void setAccountNumber(String accountNumber) {
        // Validation: account number must be at least 9 characters
        if (accountNumber != null && accountNumber.length() >= 9) {
            this.accountNumber = accountNumber;
            System.out.println("Account number updated successfully.");
        } else {
            System.out.println("Invalid account number. Must be at least 9 characters.");
        }
    }
    
    public void setAccountHolder(String accountHolder) {
        if (accountHolder != null && !accountHolder.isEmpty()) {
            this.accountHolder = accountHolder;
        }
    }
    
    // No setter for balance - it should only be modified through deposit and withdraw
    
    // Business methods
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount);
            System.out.println("New balance: $" + balance);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }
    
    public void withdraw(double amount) {
        if (amount > 0) {
            if (balance >= amount) {
                balance -= amount;
                System.out.println("Withdrawn: $" + amount);
                System.out.println("New balance: $" + balance);
            } else {
                System.out.println("Insufficient funds. Current balance: $" + balance);
            }
        } else {
            System.out.println("Invalid withdrawal amount.");
        }
    }
    
    // Display account information
    public void displayAccountInfo() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Current Balance: $" + balance);
    }
}

/**
 * Class to demonstrate access modifiers
 */
class AccessModifierDemo {
    // Access modifiers
    public int publicVar = 10;
    protected int protectedVar = 20;
    int defaultVar = 30; // Default (package-private)
    private int privateVar = 40;
    
    // Public method - accessible from anywhere
    public void publicMethod() {
        System.out.println("This is a public method");
    }
    
    // Protected method - accessible within the same package and by subclasses
    protected void protectedMethod() {
        System.out.println("This is a protected method");
    }
    
    // Default method - accessible within the same package
    void defaultMethod() {
        System.out.println("This is a default method");
    }
    
    // Private method - accessible only within this class
    private void privateMethod() {
        System.out.println("This is a private method");
    }
    
    // Public getter for private variable
    public int getPrivateVar() {
        return privateVar;
    }
}

/**
 * Immutable class example
 * Characteristics:
 * 1. All fields are final
 * 2. No setter methods
 * 3. Class is final to prevent inheritance
 * 4. All mutable fields are defensively copied
 */
final class ImmutablePerson {
    private final String name;
    private final int age;
    
    // Constructor
    public ImmutablePerson(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    // Getter methods
    public String getName() {
        return name;
    }
    
    public int getAge() {
        return age;
    }
    
    // No setter methods
    
    // To "modify" an immutable object, create a new one
    public ImmutablePerson withName(String newName) {
        return new ImmutablePerson(newName, this.age);
    }
    
    public ImmutablePerson withAge(int newAge) {
        return new ImmutablePerson(this.name, newAge);
    }
}
