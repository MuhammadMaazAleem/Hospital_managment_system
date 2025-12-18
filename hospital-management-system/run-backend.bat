@echo off
echo =========================================
echo   Hospital Management System - BACKEND
echo =========================================
echo.
echo Starting C++ Backend Server on port 8080...
echo.

cd backend\build\bin

if not exist hospital_server.exe (
    echo [ERROR] hospital_server.exe not found!
    echo Please build the backend first using CMake.
    pause
    exit /b 1
)

echo [OK] Starting server...
echo Press Ctrl+C to stop the server
echo.

hospital_server.exe

pause
