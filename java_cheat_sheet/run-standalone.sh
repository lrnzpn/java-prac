#!/bin/bash

# Script to compile and run the standalone examples
# These examples don't require Maven or Spring

GREEN='\033[0;32m'
YELLOW='\033[1;33m'
RED='\033[0;31m'
NC='\033[0m' # No Color

# Check if an example name was provided
if [ $# -eq 0 ]; then
    echo -e "${RED}Error: No example name provided${NC}"
    echo "Available standalone examples:"
    echo -e "  ${GREEN}swing${NC} - Swing GUI Components Demo"
    echo -e "  ${GREEN}collections${NC} - Java Collections Framework Demo"
    echo -e "  ${GREEN}oop${NC} - Object-Oriented Programming Demo"
    echo -e "  ${GREEN}simple${NC} - Simple GUI Demo"
    exit 1
fi

example=$1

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
    exit 1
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
    exit 1
fi
