#!/bin/bash

# Script to run examples from the Java Spring GUI Tutorial
# Usage: ./run-example.sh <example-name>

# Define colors for output
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
RED='\033[0;31m'
NC='\033[0m' # No Color

# Define the base package
BASE_PACKAGE="com.tutorial"

# Map of example names to their full class paths using a simpler approach
# that works with older bash versions
if [ "$1" = "variables" ]; then
    class_path="basics.VariablesAndDataTypes"
elif [ "$1" = "control" ]; then
    class_path="basics.ControlStructures"
elif [ "$1" = "arrays" ]; then
    class_path="basics.ArraysAndLoops"
elif [ "$1" = "methods" ]; then
    class_path="basics.MethodsAndFunctions"
elif [ "$1" = "classes" ]; then
    class_path="oop.ClassesAndObjects"
elif [ "$1" = "inheritance" ]; then
    class_path="oop.Inheritance"
elif [ "$1" = "encapsulation" ]; then
    class_path="oop.Encapsulation"
elif [ "$1" = "polymorphism" ]; then
    class_path="oop.Polymorphism"
elif [ "$1" = "abstraction" ]; then
    class_path="oop.Abstraction"
elif [ "$1" = "interfaces" ]; then
    class_path="oop.Interfaces"
elif [ "$1" = "lists" ]; then
    class_path="collections.JavaLists"
elif [ "$1" = "maps" ]; then
    class_path="collections.JavaMaps"
elif [ "$1" = "sets" ]; then
    class_path="collections.JavaSets"
elif [ "$1" = "matrices" ]; then
    class_path="collections.Matrices"
elif [ "$1" = "swing" ]; then
    class_path="gui.SwingBasics"
elif [ "$1" = "javafx" ]; then
    class_path="gui.JavaFXIntegration"
elif [ "$1" = "spring-gui" ]; then
    class_path="gui.SpringIntegration"
elif [ "$1" = "todo" ]; then
    class_path="projects.TodoListApp"
elif [ "$1" = "calculator" ]; then
    class_path="projects.SimpleCalculator"
elif [ "$1" = "addressbook" ]; then
    class_path="projects.AddressBook"
else
    class_path=""
fi

# Check if an example name was provided
if [ $# -eq 0 ]; then
    echo -e "${RED}Error: No example name provided${NC}"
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
    echo -e "  ${GREEN}spring-gui${NC} -> gui.SpringIntegration"
    echo -e "  ${GREEN}todo${NC} -> projects.TodoListApp"
    echo -e "  ${GREEN}calculator${NC} -> projects.SimpleCalculator"
    echo -e "  ${GREEN}addressbook${NC} -> projects.AddressBook"
    exit 1
fi

example=$1

# Check if the example exists
if [ -z "$class_path" ]; then
    echo -e "${RED}Error: Example '$example' not found${NC}"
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
    echo -e "  ${GREEN}spring-gui${NC} -> gui.SpringIntegration"
    echo -e "  ${GREEN}todo${NC} -> projects.TodoListApp"
    echo -e "  ${GREEN}calculator${NC} -> projects.SimpleCalculator"
    echo -e "  ${GREEN}addressbook${NC} -> projects.AddressBook"
    exit 1
fi

# Full class path
full_class="$BASE_PACKAGE.$class_path"

echo -e "${YELLOW}Running example: $example ($full_class)${NC}"

# Run the example using Java directly
java -cp target/classes "$full_class"

exit 0
