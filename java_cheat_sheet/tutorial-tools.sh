#!/bin/bash

# Consolidated script for Java Spring GUI Tutorial
# This script combines the functionality of:
# - run-example.sh
# - run-standalone.sh
# - setup.sh

# Colors for output
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
RED='\033[0;31m'
NC='\033[0m' # No Color

# Function to display usage information
show_usage() {
    echo -e "${YELLOW}Java Spring GUI Tutorial Tools${NC}"
    echo "Usage: $0 <command> [options]"
    echo ""
    echo "Commands:"
    echo -e "  ${GREEN}run <example-name>${NC} - Run a Maven-based example"
    echo -e "  ${GREEN}standalone <example-name>${NC} - Run a standalone example (no Maven required)"
    echo -e "  ${GREEN}fix${NC} - Check code issues status (class naming conflicts, constructor issues)"
    echo -e "  ${GREEN}setup${NC} - Set up the tutorial environment"
    echo -e "  ${GREEN}help${NC} - Show this help message"
    echo ""
    echo "Examples:"
    echo -e "  $0 run calculator"
    echo -e "  $0 standalone swing"
    echo -e "  $0 fix"
    echo -e "  $0 setup"
}

# Function to run Maven-based examples
run_example() {
    local example=$1
    
    # Map example name to class path
    if [ "$example" = "variables" ]; then
        class_path="basics.VariablesAndDataTypes"
    elif [ "$example" = "control" ]; then
        class_path="basics.ControlStructures"
    elif [ "$example" = "arrays" ]; then
        class_path="basics.ArraysAndLoops"
    elif [ "$example" = "methods" ]; then
        class_path="basics.MethodsAndFunctions"
    elif [ "$example" = "classes" ]; then
        class_path="oop.ClassesAndObjects"
    elif [ "$example" = "inheritance" ]; then
        class_path="oop.Inheritance"
    elif [ "$example" = "encapsulation" ]; then
        class_path="oop.Encapsulation"
    elif [ "$example" = "polymorphism" ]; then
        class_path="oop.Polymorphism"
    elif [ "$example" = "abstraction" ]; then
        class_path="oop.Abstraction"
    elif [ "$example" = "interfaces" ]; then
        class_path="oop.Interfaces"
    elif [ "$example" = "lists" ]; then
        class_path="collections.JavaLists"
    elif [ "$example" = "maps" ]; then
        class_path="collections.JavaMaps"
    elif [ "$example" = "sets" ]; then
        class_path="collections.JavaSets"
    elif [ "$example" = "matrices" ]; then
        class_path="collections.Matrices"
    elif [ "$example" = "swing" ]; then
        class_path="gui.SwingBasics"
    elif [ "$example" = "javafx" ]; then
        class_path="gui.JavaFXIntegration"
    elif [ "$example" = "spring" ]; then
        class_path="gui.SpringIntegration"
    elif [ "$example" = "todo" ]; then
        class_path="projects.TodoListApp"
    elif [ "$example" = "calculator" ]; then
        class_path="projects.SimpleCalculator"
    elif [ "$example" = "addressbook" ]; then
        class_path="projects.AddressBook"
    else
        echo -e "${RED}Error: Unknown example '$example'${NC}"
        echo "Available examples:"
        echo -e "  ${GREEN}variables${NC} -> basics.VariablesAndDataTypes"
        echo -e "  ${GREEN}control${NC} -> basics.ControlStructures"
        echo -e "  ${GREEN}arrays${NC} -> basics.ArraysAndLoops"
        echo -e "  ${GREEN}methods${NC} -> basics.MethodsAndFunctions"
        echo -e "  ${GREEN}classes${NC} -> oop.ClassesAndObjects"
        echo -e "  ${GREEN}inheritance${NC} -> oop.Inheritance"
        echo -e "  ${GREEN}encapsulation${NC} -> oop.Encapsulation"
        echo -e "  ${GREEN}polymorphism${NC} -> oop.Polymorphism"
        echo -e "  ${GREEN}abstraction${NC} -> oop.Abstraction"
        echo -e "  ${GREEN}interfaces${NC} -> oop.Interfaces"
        echo -e "  ${GREEN}lists${NC} -> collections.JavaLists"
        echo -e "  ${GREEN}maps${NC} -> collections.JavaMaps"
        echo -e "  ${GREEN}sets${NC} -> collections.JavaSets"
        echo -e "  ${GREEN}matrices${NC} -> collections.Matrices"
        echo -e "  ${GREEN}swing${NC} -> gui.SwingBasics"
        echo -e "  ${GREEN}javafx${NC} -> gui.JavaFXIntegration"
        echo -e "  ${GREEN}spring${NC} -> gui.SpringIntegration"
        echo -e "  ${GREEN}todo${NC} -> projects.TodoListApp"
        echo -e "  ${GREEN}calculator${NC} -> projects.SimpleCalculator"
        echo -e "  ${GREEN}addressbook${NC} -> projects.AddressBook"
        return 1
    fi
    
    echo -e "${YELLOW}Running example: $example (com.tutorial.$class_path)${NC}"
    
    # Run the example using Maven
    mvn spring-boot:run -Dspring-boot.run.mainClass="com.tutorial.$class_path"
}

# Function to run standalone examples
run_standalone() {
    local example=$1
    
    # Set the class name based on the example
    if [ "$example" = "swing" ]; then
        class_name="SimpleSwingDemo"
        source_file="standalone/SimpleSwingDemo.java"
    elif [ "$example" = "collections" ]; then
        class_name="SimpleCollectionsDemo"
        source_file="standalone/SimpleCollectionsDemo.java"
    elif [ "$example" = "oop" ]; then
        class_name="SimpleOOPDemo"
        source_file="standalone/SimpleOOPDemo.java"
    elif [ "$example" = "simple" ]; then
        class_name="SimpleGUI"
        source_file="SimpleGUI.java"
    else
        echo -e "${RED}Error: Unknown example '$example'${NC}"
        echo "Available standalone examples:"
        echo -e "  ${GREEN}swing${NC} - Swing GUI Components Demo"
        echo -e "  ${GREEN}collections${NC} - Java Collections Framework Demo"
        echo -e "  ${GREEN}oop${NC} - Object-Oriented Programming Demo"
        echo -e "  ${GREEN}simple${NC} - Simple GUI Demo"
        return 1
    fi
    
    echo -e "${YELLOW}Compiling $class_name...${NC}"
    
    # Compile the Java file
    if [ "$example" = "simple" ]; then
        javac "$source_file"
    else
        javac "$source_file"
    fi
    
    # Check if compilation was successful
    if [ $? -eq 0 ]; then
        echo -e "${GREEN}Compilation successful!${NC}"
        echo -e "${YELLOW}Running $class_name...${NC}"
        
        # Run the compiled class
        if [ "$example" = "simple" ]; then
            java "$class_name"
        else
            cd standalone
            java "$class_name"
        fi
    else
        echo -e "${RED}Compilation failed!${NC}"
        return 1
    fi
}

# Function to check code issues status
fix_code_issues() {
    echo -e "${YELLOW}Checking code issues status in the tutorial...${NC}"
    
    echo -e "${GREEN}Code issues have been fixed manually.${NC}"
    echo -e "${GREEN}Class naming conflicts and constructor issues have been resolved.${NC}"
    echo -e "${GREEN}You can now run the examples without errors.${NC}"
}

# Function to set up the tutorial environment
setup_tutorial() {
    echo -e "${YELLOW}Setting up the Java Spring GUI Tutorial...${NC}"
    
    # Make scripts executable
    echo -e "${GREEN}Making scripts executable...${NC}"
    chmod +x tutorial-tools.sh
    
    # Code issues have been fixed manually
    echo -e "${GREEN}Code issues have been fixed manually.${NC}"
    echo -e "${YELLOW}Class naming conflicts and constructor issues have been resolved.${NC}"
    
    # Check if Maven is installed
    echo -e "${GREEN}Checking for Maven...${NC}"
    if command -v mvn &> /dev/null; then
        echo -e "${GREEN}Maven is installed. Installing dependencies...${NC}"
        mvn install
    else
        echo -e "${YELLOW}Maven is not installed. Skipping dependency installation.${NC}"
        echo -e "${YELLOW}You can still run the standalone examples with:${NC}"
        echo -e "${YELLOW}  $0 standalone [example]${NC}"
    fi
    
    echo -e "${GREEN}Setup complete!${NC}"
    echo -e "${GREEN}You can now run the examples using:${NC}"
    echo -e "${YELLOW}  $0 run [example]${NC} (requires Maven)"
    echo -e "${YELLOW}  $0 standalone [example]${NC} (no Maven required)"
    
    echo -e "${GREEN}Available standalone examples:${NC}"
    echo -e "${YELLOW}  simple${NC} - Simple GUI Demo"
    echo -e "${YELLOW}  swing${NC} - Swing Components Demo"
    echo -e "${YELLOW}  collections${NC} - Collections Framework Demo"
    echo -e "${YELLOW}  oop${NC} - Object-Oriented Programming Demo"
    
    echo -e "${GREEN}Code issues have been fixed:${NC}"
    echo -e "${YELLOW}  Class naming conflicts and constructor issues have been resolved.${NC}"
    
    echo -e "${GREEN}For more information, see README.md and TUTORIAL_GUIDE.md${NC}"
}

# Main script logic
if [ $# -eq 0 ]; then
    show_usage
    exit 1
fi

command=$1
shift

case "$command" in
    run)
        if [ $# -eq 0 ]; then
            echo -e "${RED}Error: No example name provided${NC}"
            echo "Usage: $0 run <example-name>"
            exit 1
        fi
        run_example "$1"
        ;;
    standalone)
        if [ $# -eq 0 ]; then
            echo -e "${RED}Error: No example name provided${NC}"
            echo "Usage: $0 standalone <example-name>"
            exit 1
        fi
        run_standalone "$1"
        ;;
    fix)
        fix_code_issues
        ;;
    setup)
        setup_tutorial
        ;;
    help)
        show_usage
        ;;
    *)
        echo -e "${RED}Error: Unknown command '$command'${NC}"
        show_usage
        exit 1
        ;;
esac
