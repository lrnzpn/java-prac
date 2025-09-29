package com.tutorial.basics;

/**
 * This class demonstrates variables and data types in Java.
 * It covers primitive data types, reference types, and variable declaration.
 */
public class VariablesAndDataTypes {

    // Class-level variables (fields)
    private int instanceVariable; // Instance variable (belongs to the object)
    private static int classVariable; // Static variable (belongs to the class)
    
    public static final double PI = 3.14159; // Constant (unchangeable and belongs to the class)
    
    public static void main(String[] args) {
        // Local variables
        System.out.println("Java Variables and Data Types");
        System.out.println("============================\n");
        
        // Primitive data types
        demonstratePrimitiveTypes();
        
        // Reference types
        demonstrateReferenceTypes();
        
        // Variable scope and visibility
        demonstrateVariableScope();
    }
    
    /**
     * Demonstrates primitive data types in Java
     */
    private static void demonstratePrimitiveTypes() {
        System.out.println("PRIMITIVE DATA TYPES");
        System.out.println("-------------------");
        
        // Integer types
        byte byteValue = 127;                  // 8-bit signed integer
        short shortValue = 32767;              // 16-bit signed integer
        int intValue = 2147483647;             // 32-bit signed integer
        long longValue = 9223372036854775807L; // 64-bit signed integer (note the 'L' suffix)
        
        System.out.println("byte value: " + byteValue + " (Range: -128 to 127)");
        System.out.println("short value: " + shortValue + " (Range: -32,768 to 32,767)");
        System.out.println("int value: " + intValue + " (Range: -2^31 to 2^31-1)");
        System.out.println("long value: " + longValue + " (Range: -2^63 to 2^63-1)");
        
        // Floating-point types
        float floatValue = 3.14159f;  // 32-bit floating point (note the 'f' suffix)
        double doubleValue = 3.141592653589793; // 64-bit floating point
        
        System.out.println("float value: " + floatValue + " (Single precision)");
        System.out.println("double value: " + doubleValue + " (Double precision)");
        
        // Character type
        char charValue = 'A'; // 16-bit Unicode character
        System.out.println("char value: " + charValue + " (16-bit Unicode character)");
        
        // Boolean type
        boolean booleanValue = true; // true or false
        System.out.println("boolean value: " + booleanValue + " (true or false)");
        
        System.out.println();
    }
    
    /**
     * Demonstrates reference types in Java
     */
    private static void demonstrateReferenceTypes() {
        System.out.println("REFERENCE TYPES");
        System.out.println("--------------");
        
        // String (the most common reference type)
        String greeting = "Hello, Java!";
        System.out.println("String: " + greeting);
        
        // Arrays (reference types that hold multiple values)
        int[] numbers = {1, 2, 3, 4, 5};
        System.out.print("Array: ");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();
        
        // Objects (instances of classes)
        VariablesAndDataTypes example = new VariablesAndDataTypes();
        example.instanceVariable = 42;
        System.out.println("Object instance variable: " + example.instanceVariable);
        
        System.out.println();
    }
    
    /**
     * Demonstrates variable scope and visibility in Java
     */
    private static void demonstrateVariableScope() {
        System.out.println("VARIABLE SCOPE AND VISIBILITY");
        System.out.println("--------------------------");
        
        // Local variables - only accessible within this method
        int localVariable = 100;
        System.out.println("Local variable: " + localVariable);
        
        // Block scope
        {
            int blockVariable = 200; // Only accessible within this block
            System.out.println("Block variable: " + blockVariable);
        }
        // blockVariable is not accessible here
        
        // Access class variable
        classVariable = 300;
        System.out.println("Class (static) variable: " + classVariable);
        
        // Instance variables require an object instance to access (unless we're in an instance method)
        VariablesAndDataTypes instance = new VariablesAndDataTypes();
        instance.instanceVariable = 400;
        System.out.println("Instance variable: " + instance.instanceVariable);
        
        // Constants
        System.out.println("Constant (PI): " + PI);
        
        System.out.println();
    }
    
    /**
     * This method demonstrates variable declaration and initialization
     */
    public void demonstrateDeclaration() {
        // Declaration only
        int uninitializedVariable;
        
        // Declaration with initialization
        int initializedVariable = 10;
        
        // Multiple variables of the same type
        int x = 1, y = 2, z = 3;
        
        // Assignment after declaration
        uninitializedVariable = 20;
        
        // Using variables
        System.out.println("x + y + z = " + (x + y + z));
        System.out.println("initializedVariable = " + initializedVariable);
        System.out.println("uninitializedVariable = " + uninitializedVariable);
    }
}
