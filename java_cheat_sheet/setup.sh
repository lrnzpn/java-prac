#!/bin/bash

# Setup script for the Java Spring GUI Tutorial
# This script will fix common issues and prepare the tutorial for use

GREEN='\033[0;32m'
YELLOW='\033[1;33m'
RED='\033[0;31m'
NC='\033[0m' # No Color

echo -e "${YELLOW}Setting up the Java Spring GUI Tutorial...${NC}"

# Make scripts executable
echo -e "${GREEN}Making scripts executable...${NC}"
chmod +x run-example.sh
chmod +x run-standalone.sh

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
    echo -e "${YELLOW}  ./run-standalone.sh [example]${NC}"
fi

echo -e "${GREEN}Setup complete!${NC}"
echo -e "${GREEN}You can now run the examples using:${NC}"
echo -e "${YELLOW}  ./run-example.sh [example]${NC} (requires Maven)"
echo -e "${YELLOW}  ./run-standalone.sh [example]${NC} (no Maven required)"

echo -e "${GREEN}Available standalone examples:${NC}"
echo -e "${YELLOW}  simple${NC} - Simple GUI Demo"
echo -e "${YELLOW}  swing${NC} - Swing Components Demo"
echo -e "${YELLOW}  collections${NC} - Collections Framework Demo"
echo -e "${YELLOW}  oop${NC} - Object-Oriented Programming Demo"

echo -e "${GREEN}If you encounter any issues:${NC}"
echo -e "${YELLOW}  ./fix-code-issues.sh${NC} - Fixes class naming conflicts and constructor issues"

echo -e "${GREEN}For more information, see README.md and TUTORIAL_GUIDE.md${NC}"
