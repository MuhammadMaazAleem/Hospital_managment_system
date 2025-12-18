@echo off
echo ========================================
echo   Hospital Management System Setup
echo ========================================
echo.

REM Set Maven in current session
set MAVEN_HOME=%cd%\maven-temp\apache-maven-3.9.6
set PATH=%MAVEN_HOME%\bin;%PATH%

echo [1/4] Checking Java...
java -version
if %errorlevel% neq 0 (
    echo [ERROR] Java not found!
    pause
    exit /b 1
)

echo.
echo [2/4] Checking Maven...
mvn -version
if %errorlevel% neq 0 (
    echo [ERROR] Maven setup failed!
    pause
    exit /b 1
)

echo.
echo [3/4] Starting C++ Backend Server...
echo.
start "Hospital Backend" cmd /k "cd backend\build\bin && hospital_server.exe"
timeout /t 3

echo.
echo [4/4] Building and Starting Java GUI...
echo.
cd java-gui
call mvn clean compile javafx:run

pause
