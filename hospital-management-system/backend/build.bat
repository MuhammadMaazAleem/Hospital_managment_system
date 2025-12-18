@echo off
echo ========================================
echo Hospital Management System - Backend
echo ========================================
echo.

echo Creating build directory...
if not exist build mkdir build
cd build

echo.
echo Configuring CMake...
cmake .. -G "MinGW Makefiles"

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo ERROR: CMake configuration failed!
    echo Make sure you have CMake and MinGW installed.
    pause
    exit /b 1
)

echo.
echo Building project...
cmake --build .

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo ERROR: Build failed!
    pause
    exit /b 1
)

echo.
echo ========================================
echo Build successful!
echo ========================================
echo.
echo Executable location: build\bin\hospital_server.exe
echo.
pause
