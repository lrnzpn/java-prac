/**
 * A standalone demo of Object-Oriented Programming concepts in Java.
 * This class demonstrates classes, inheritance, polymorphism, encapsulation, and interfaces.
 * 
 * To compile and run:
 * javac standalone/SimpleOOPDemo.java
 * java -cp standalone SimpleOOPDemo
 */
public class SimpleOOPDemo {
    
    public static void main(String[] args) {
        System.out.println("Object-Oriented Programming Demo");
        System.out.println("===============================\n");
        
        demonstrateClassesAndObjects();
        demonstrateInheritance();
        demonstratePolymorphism();
        demonstrateEncapsulation();
        demonstrateInterfaces();
        demonstrateAbstraction();
    }
    
    private static void demonstrateClassesAndObjects() {
        System.out.println("CLASSES AND OBJECTS");
        System.out.println("------------------");
        
        // Creating objects
        Car car1 = new Car("Toyota", "Corolla", 2022);
        Car car2 = new Car("Honda", "Civic", 2021);
        
        // Using objects
        System.out.println("Car 1: " + car1.getMake() + " " + car1.getModel() + " (" + car1.getYear() + ")");
        System.out.println("Car 2: " + car2.getMake() + " " + car2.getModel() + " (" + car2.getYear() + ")");
        
        // Calling methods
        car1.accelerate(50);
        car1.brake();
        
        // Static members
        System.out.println("Number of cars created: " + Car.getNumberOfCars());
        
        System.out.println();
    }
    
    private static void demonstrateInheritance() {
        System.out.println("INHERITANCE");
        System.out.println("-----------");
        
        // Creating objects of different classes
        Animal animal = new Animal("Generic Animal", 5);
        Dog dog = new Dog("Buddy", 3, "Golden Retriever");
        Cat cat = new Cat("Whiskers", 2, 9);
        
        // Calling methods
        System.out.println("ANIMAL INFORMATION");
        animal.eat();
        animal.sleep();
        
        System.out.println("\nDOG INFORMATION");
        dog.eat();  // Inherited method
        dog.sleep(); // Inherited method
        dog.bark();  // Dog-specific method
        dog.fetch(); // Dog-specific method
        
        System.out.println("\nCAT INFORMATION");
        cat.eat();   // Inherited method
        cat.sleep(); // Inherited method
        cat.meow();  // Cat-specific method
        cat.climb(); // Cat-specific method
        
        System.out.println();
    }
    
    private static void demonstratePolymorphism() {
        System.out.println("POLYMORPHISM");
        System.out.println("-----------");
        
        System.out.println("METHOD OVERLOADING (COMPILE-TIME POLYMORPHISM)");
        System.out.println("-------------------------------------------");
        
        Calculator calc = new Calculator();
        
        // Different versions of the add method
        System.out.println("Adding two integers: " + calc.add(5, 3));
        System.out.println("Adding three integers: " + calc.add(5, 3, 2));
        System.out.println("Adding two doubles: " + calc.add(5.5, 3.3));
        System.out.println("Adding two strings: " + calc.add("Hello, ", "World!"));
        
        System.out.println("\nMETHOD OVERRIDING (RUNTIME POLYMORPHISM)");
        System.out.println("--------------------------------------");
        
        // Creating objects of different shapes
        Shape circle = new Circle("Red", 5.0);
        Shape rectangle = new Rectangle("Blue", 4.0, 6.0);
        Shape triangle = new Triangle("Green", 3.0, 4.0, 5.0);
        
        // Calling the overridden methods
        System.out.println("Circle area: " + circle.calculateArea());
        System.out.println("Rectangle area: " + rectangle.calculateArea());
        System.out.println("Triangle area: " + triangle.calculateArea());
        
        System.out.println();
    }
    
    private static void demonstrateEncapsulation() {
        System.out.println("ENCAPSULATION");
        System.out.println("------------");
        
        BankAccount account = new BankAccount("123456789", "John Doe");
        
        // Using getters and setters
        account.setBalance(1000.0);
        System.out.println("Account holder: " + account.getAccountHolder());
        System.out.println("Account number: " + account.getAccountNumber());
        System.out.println("Current balance: $" + account.getBalance());
        
        // Using methods that modify encapsulated data
        account.deposit(500.0);
        System.out.println("Balance after deposit: $" + account.getBalance());
        
        account.withdraw(200.0);
        System.out.println("Balance after withdrawal: $" + account.getBalance());
        
        // This will fail due to insufficient funds
        account.withdraw(2000.0);
        System.out.println("Balance after failed withdrawal: $" + account.getBalance());
        
        System.out.println();
    }
    
    private static void demonstrateInterfaces() {
        System.out.println("INTERFACES");
        System.out.println("----------");
        
        // Creating objects that implement interfaces
        Drawable circle = new Circle("Yellow", 3.0);
        Drawable rectangle = new Rectangle("Purple", 2.0, 7.0);
        
        // Using interface methods
        circle.draw();
        rectangle.draw();
        
        // Multiple interfaces
        System.out.println("\nMULTIPLE INTERFACES");
        System.out.println("------------------");
        
        Playable audioPlayer = new AudioPlayer();
        Playable videoPlayer = new VideoPlayer();
        
        audioPlayer.play();
        audioPlayer.stop();
        
        videoPlayer.play();
        videoPlayer.stop();
        
        // Casting to access specific methods
        ((VideoPlayer) videoPlayer).displayVideo();
        
        System.out.println();
    }
    
    private static void demonstrateAbstraction() {
        System.out.println("ABSTRACTION");
        System.out.println("-----------");
        
        // Cannot instantiate abstract class
        // Shape shape = new Shape("Black"); // This would cause an error
        
        // Using abstract classes through concrete subclasses
        Shape circle = new Circle("Yellow", 3.0);
        Shape rectangle = new Rectangle("Purple", 2.0, 7.0);
        
        System.out.println("Circle color: " + circle.getColor());
        System.out.println("Circle area: " + circle.calculateArea());
        
        System.out.println("Rectangle color: " + rectangle.getColor());
        System.out.println("Rectangle area: " + rectangle.calculateArea());
        
        System.out.println();
    }
}

// Classes for the demo

// Class for demonstrating basic class concepts
class Car {
    // Instance variables (fields)
    private String make;
    private String model;
    private int year;
    private int speed;
    
    // Static variable
    private static int numberOfCars = 0;
    
    // Constructor
    public Car(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.speed = 0;
        numberOfCars++;
    }
    
    // Getters and setters
    public String getMake() {
        return make;
    }
    
    public String getModel() {
        return model;
    }
    
    public int getYear() {
        return year;
    }
    
    // Instance methods
    public void accelerate(int increment) {
        speed += increment;
        System.out.println(make + " " + model + " accelerating to " + speed + " mph");
    }
    
    public void brake() {
        speed = 0;
        System.out.println(make + " " + model + " has stopped");
    }
    
    // Static method
    public static int getNumberOfCars() {
        return numberOfCars;
    }
}

// Base class for inheritance demo
class Animal {
    protected String name;
    protected int age;
    
    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    public void eat() {
        System.out.println(name + " is eating");
    }
    
    public void sleep() {
        System.out.println(name + " is sleeping");
    }
    
    public String getName() {
        return name;
    }
}

// Derived class for inheritance demo
class Dog extends Animal {
    private String breed;
    
    public Dog(String name, int age, String breed) {
        super(name, age);
        this.breed = breed;
    }
    
    public void bark() {
        System.out.println(name + " is barking");
    }
    
    public void fetch() {
        System.out.println(name + " is fetching");
    }
}

// Another derived class for inheritance demo
class Cat extends Animal {
    private int lives;
    
    public Cat(String name, int age, int lives) {
        super(name, age);
        this.lives = lives;
    }
    
    public void meow() {
        System.out.println(name + " is meowing");
    }
    
    public void climb() {
        System.out.println(name + " is climbing");
    }
}

// Class for method overloading demo
class Calculator {
    // Method overloading - same name, different parameters
    public int add(int a, int b) {
        return a + b;
    }
    
    public int add(int a, int b, int c) {
        return a + b + c;
    }
    
    public double add(double a, double b) {
        return a + b;
    }
    
    public String add(String a, String b) {
        return a + b;
    }
}

// Abstract class for method overriding and abstraction demo
abstract class Shape {
    protected String color;
    
    public Shape(String color) {
        this.color = color;
    }
    
    public String getColor() {
        return color;
    }
    
    // Abstract method - must be implemented by subclasses
    public abstract double calculateArea();
}

// Interface for interface demo
interface Drawable {
    void draw();
}

// Circle class that extends Shape and implements Drawable
class Circle extends Shape implements Drawable {
    private double radius;
    
    public Circle(String color, double radius) {
        super(color);
        this.radius = radius;
    }
    
    public double getRadius() {
        return radius;
    }
    
    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
    
    @Override
    public void draw() {
        System.out.println("Drawing a " + color + " circle with radius " + radius);
    }
}

// Rectangle class that extends Shape and implements Drawable
class Rectangle extends Shape implements Drawable {
    private double width;
    private double height;
    
    public Rectangle(String color, double width, double height) {
        super(color);
        this.width = width;
        this.height = height;
    }
    
    public double getWidth() {
        return width;
    }
    
    public double getHeight() {
        return height;
    }
    
    @Override
    public double calculateArea() {
        return width * height;
    }
    
    @Override
    public void draw() {
        System.out.println("Drawing a " + color + " rectangle with width " + 
                          width + " and height " + height);
    }
}

// Triangle class that extends Shape
class Triangle extends Shape {
    private double sideA;
    private double sideB;
    private double sideC;
    
    public Triangle(String color, double sideA, double sideB, double sideC) {
        super(color);
        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = sideC;
    }
    
    public double getSideA() {
        return sideA;
    }
    
    public double getSideB() {
        return sideB;
    }
    
    public double getSideC() {
        return sideC;
    }
    
    @Override
    public double calculateArea() {
        // Using Heron's formula
        double s = (sideA + sideB + sideC) / 2;
        return Math.sqrt(s * (s - sideA) * (s - sideB) * (s - sideC));
    }
}

// Class for encapsulation demo
class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private double balance;
    
    public BankAccount(String accountNumber, String accountHolder) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = 0.0;
    }
    
    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }
    
    public String getAccountHolder() {
        return accountHolder;
    }
    
    public double getBalance() {
        return balance;
    }
    
    // Setter with validation
    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Error: Balance cannot be negative");
        }
    }
    
    // Methods that use encapsulated data
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited $" + amount);
        } else {
            System.out.println("Error: Deposit amount must be positive");
        }
    }
    
    public void withdraw(double amount) {
        if (amount > 0) {
            if (balance >= amount) {
                balance -= amount;
                System.out.println("Withdrew $" + amount);
            } else {
                System.out.println("Error: Insufficient funds");
            }
        } else {
            System.out.println("Error: Withdrawal amount must be positive");
        }
    }
}

// Interface for multiple interfaces demo
interface Playable {
    void play();
    void stop();
}

// Class implementing Playable
class AudioPlayer implements Playable {
    @Override
    public void play() {
        System.out.println("Playing audio...");
    }
    
    @Override
    public void stop() {
        System.out.println("Stopping audio playback");
    }
}

// Class implementing multiple interfaces
class VideoPlayer implements Playable {
    @Override
    public void play() {
        System.out.println("Playing video...");
    }
    
    @Override
    public void stop() {
        System.out.println("Stopping video playback");
    }
    
    public void displayVideo() {
        System.out.println("Displaying video on screen");
    }
}
