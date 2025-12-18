#!/bin/bash

echo "========================================="
echo "  Hospital Management System - JAVA"
echo "========================================="
echo ""

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo "[ERROR] Java is not installed or not in PATH!"
    echo ""
    echo "Please install Java JDK 11 or higher from:"
    echo "https://adoptium.net/"
    echo ""
    exit 1
fi

# Check if Maven is installed
if ! command -v mvn &> /dev/null; then
    echo "[ERROR] Maven is not installed or not in PATH!"
    echo ""
    echo "Please install Apache Maven from:"
    echo "https://maven.apache.org/download.cgi"
    echo ""
    exit 1
fi

echo "[OK] Java and Maven are installed"
echo ""

# Navigate to java-gui directory
cd java-gui

echo "Step 1: Cleaning previous builds..."
mvn clean

echo ""
echo "Step 2: Building the application..."
mvn package

echo ""
echo "Step 3: Starting the Java GUI application..."
echo ""
echo "Make sure the C++ backend is running on port 8080!"
echo ""

mvn javafx:run
