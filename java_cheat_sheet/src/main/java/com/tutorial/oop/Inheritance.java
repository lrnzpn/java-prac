package com.tutorial.oop;

/**
 * This class demonstrates inheritance in Java.
 * It covers class hierarchy, method overriding, and the use of 'super'.
 */
public class Inheritance {

    public static void main(String[] args) {
        System.out.println("Java Inheritance");
        System.out.println("===============\n");
        
        // Creating objects of different classes
        InheritanceAnimal animal = new InheritanceAnimal("Generic Animal", 5);
        InheritanceDog dog = new InheritanceDog("Buddy", 3, "Golden Retriever");
        InheritanceCat cat = new InheritanceCat("Whiskers", 2, 9);
        
        // Calling methods
        System.out.println("ANIMAL INFORMATION");
        System.out.println("-----------------");
        animal.displayInfo();
        animal.makeSound();
        
        System.out.println("\nDOG INFORMATION");
        System.out.println("--------------");
        dog.displayInfo();
        dog.makeSound();
        dog.fetch();
        
        System.out.println("\nCAT INFORMATION");
        System.out.println("--------------");
        cat.displayInfo();
        cat.makeSound();
        cat.climb();
        
        System.out.println();
        
        // Demonstrating polymorphism with inheritance
        demonstratePolymorphism();
        
        // Demonstrating method overriding
        demonstrateMethodOverriding();
        
        // Demonstrating the 'super' keyword
        demonstrateSuperKeyword();
    }
    
    /**
     * Demonstrates polymorphism with inheritance
     */
    private static void demonstratePolymorphism() {
        System.out.println("POLYMORPHISM WITH INHERITANCE");
        System.out.println("---------------------------");
        
        // An array of Animal references, but pointing to different subclass objects
        InheritanceAnimal[] animals = new InheritanceAnimal[3];
        animals[0] = new InheritanceAnimal("Generic Animal", 1);
        animals[1] = new InheritanceDog("Rex", 4, "German Shepherd");
        animals[2] = new InheritanceCat("Felix", 3, 7);
        
        // Polymorphic method calls
        for (InheritanceAnimal animal : animals) {
            System.out.println("\nAnimal: " + animal.getName());
            animal.makeSound(); // This calls the appropriate overridden method
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates method overriding in inheritance
     */
    private static void demonstrateMethodOverriding() {
        System.out.println("METHOD OVERRIDING");
        System.out.println("----------------");
        
        InheritanceVehicle vehicle = new InheritanceVehicle("Generic Vehicle", 2020);
        InheritanceCar car = new InheritanceCar("Toyota", 2022, 4);
        InheritanceMotorcycle motorcycle = new InheritanceMotorcycle("Harley-Davidson", 2021, 1200);
        
        System.out.println("\nVehicle info:");
        vehicle.displayInfo();
        
        System.out.println("\nCar info:");
        car.displayInfo(); // Overridden method
        
        System.out.println("\nMotorcycle info:");
        motorcycle.displayInfo(); // Overridden method
        
        System.out.println();
    }
    
    /**
     * Demonstrates the 'super' keyword in inheritance
     */
    private static void demonstrateSuperKeyword() {
        System.out.println("THE 'SUPER' KEYWORD");
        System.out.println("------------------");
        
        System.out.println("\nCreating a Manager object:");
        InheritanceManager manager = new InheritanceManager("John Doe", 45000, "IT");
        manager.displayInfo();
        
        System.out.println();
    }
}

/**
 * Base class for the animal hierarchy
 */
class InheritanceAnimal {
    private String name;
    private int age;
    
    public InheritanceAnimal(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    public void makeSound() {
        System.out.println("Animal makes a sound");
    }
    
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age + " years");
    }
    
    // Getters and setters
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public int getAge() {
        return age;
    }
    
    public void setAge(int age) {
        this.age = age;
    }
}

/**
 * Dog class that inherits from Animal
 */
class InheritanceDog extends InheritanceAnimal {
    private String breed;
    
    public InheritanceDog(String name, int age, String breed) {
        super(name, age); // Call the parent constructor
        this.breed = breed;
    }
    
    // Override the parent method
    @Override
    public void makeSound() {
        System.out.println("Dog barks: Woof! Woof!");
    }
    
    // Override the parent method and extend it
    @Override
    public void displayInfo() {
        super.displayInfo(); // Call the parent method
        System.out.println("Breed: " + breed);
    }
    
    // Additional method specific to Dog
    public void fetch() {
        System.out.println(getName() + " is fetching the ball.");
    }
    
    // Getter and setter for breed
    public String getBreed() {
        return breed;
    }
    
    public void setBreed(String breed) {
        this.breed = breed;
    }
}

/**
 * Cat class that inherits from Animal
 */
class InheritanceCat extends InheritanceAnimal {
    private int lives;
    
    public InheritanceCat(String name, int age, int lives) {
        super(name, age);
        this.lives = lives;
    }
    
    // Override the parent method
    @Override
    public void makeSound() {
        System.out.println("Cat meows: Meow! Meow!");
    }
    
    // Override the parent method and extend it
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Lives: " + lives);
    }
    
    // Additional method specific to Cat
    public void climb() {
        System.out.println(getName() + " is climbing the tree.");
    }
    
    // Getter and setter for lives
    public int getLives() {
        return lives;
    }
    
    public void setLives(int lives) {
        this.lives = lives;
    }
}

/**
 * Base class for the vehicle hierarchy
 */
class InheritanceVehicle {
    private String brand;
    private int year;
    
    public InheritanceVehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }
    
    public void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Year: " + year);
    }
    
    // Getters and setters
    public String getBrand() {
        return brand;
    }
    
    public void setBrand(String brand) {
        this.brand = brand;
    }
    
    public int getYear() {
        return year;
    }
    
    public void setYear(int year) {
        this.year = year;
    }
}

/**
 * Car class that inherits from Vehicle
 */
class InheritanceCar extends InheritanceVehicle {
    private int numDoors;
    
    public InheritanceCar(String brand, int year, int numDoors) {
        super(brand, year);
        this.numDoors = numDoors;
    }
    
    // Override the parent method
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Number of doors: " + numDoors);
    }
    
    // Getter and setter for numDoors
    public int getNumDoors() {
        return numDoors;
    }
    
    public void setNumDoors(int numDoors) {
        this.numDoors = numDoors;
    }
}

/**
 * Motorcycle class that inherits from Vehicle
 */
class InheritanceMotorcycle extends InheritanceVehicle {
    private int engineCC;
    
    public InheritanceMotorcycle(String brand, int year, int engineCC) {
        super(brand, year);
        this.engineCC = engineCC;
    }
    
    // Override the parent method
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Engine capacity: " + engineCC + "cc");
    }
    
    // Getter and setter for engineCC
    public int getEngineCC() {
        return engineCC;
    }
    
    public void setEngineCC(int engineCC) {
        this.engineCC = engineCC;
    }
}

/**
 * Employee class to demonstrate the 'super' keyword
 */
class InheritanceEmployee {
    private String name;
    private double salary;
    
    public InheritanceEmployee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
    
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Salary: $" + salary);
    }
    
    // Getters and setters
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public double getSalary() {
        return salary;
    }
    
    public void setSalary(double salary) {
        this.salary = salary;
    }
}

/**
 * Manager class that inherits from Employee
 */
class InheritanceManager extends InheritanceEmployee {
    private String department;
    
    public InheritanceManager(String name, double salary, String department) {
        super(name, salary); // Call the parent constructor
        this.department = department;
    }
    
    // Override and extend the parent method
    @Override
    public void displayInfo() {
        System.out.println("Manager Information:");
        super.displayInfo(); // Call the parent method
        System.out.println("Department: " + department);
    }
    
    // Getter and setter for department
    public String getDepartment() {
        return department;
    }
    
    public void setDepartment(String department) {
        this.department = department;
    }
}
