#!/bin/bash

echo "========================================"
echo "Starting Hospital Management System"
echo "========================================"
echo

echo "Starting C++ Backend Server..."
cd backend/build/bin
./hospital_server ../../../../ &
BACKEND_PID=$!

echo "Waiting for server to start..."
sleep 3

echo
echo "Starting React Frontend..."
cd ../../../frontend
npm run dev &
FRONTEND_PID=$!

echo
echo "========================================"
echo "System Started!"
echo "========================================"
echo "Backend: http://localhost:8080"
echo "Frontend: http://localhost:3000"
echo
echo "Press Ctrl+C to stop all services..."

# Wait for user interrupt
trap "kill $BACKEND_PID $FRONTEND_PID; exit" INT
wait
