package com.tutorial;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

/**
 * Main application class that serves as the entry point for the tutorial.
 * This class uses Spring Boot to initialize the application context.
 */
@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);
        System.out.println("Welcome to the Java Spring GUI Tutorial!");
        System.out.println("Explore the packages to learn about Java programming concepts and GUI development.");
    }
}
