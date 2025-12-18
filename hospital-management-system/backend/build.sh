#!/bin/bash

echo "========================================"
echo "Hospital Management System - Backend"
echo "========================================"
echo

echo "Creating build directory..."
mkdir -p build
cd build

echo
echo "Configuring CMake..."
cmake ..

if [ $? -ne 0 ]; then
    echo
    echo "ERROR: CMake configuration failed!"
    echo "Make sure you have CMake installed."
    exit 1
fi

echo
echo "Building project..."
cmake --build .

if [ $? -ne 0 ]; then
    echo
    echo "ERROR: Build failed!"
    exit 1
fi

echo
echo "========================================"
echo "Build successful!"
echo "========================================"
echo
echo "Executable location: build/bin/hospital_server"
echo
