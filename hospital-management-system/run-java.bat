@echo off
echo ========================================
echo    Hospital Management System - JAVA
echo ========================================
echo.

REM Set JAVA_HOME to local JDK
set "JAVA_HOME=%~dp0java-gui\jdk-17.0.8.1+1"
set "PATH=%JAVA_HOME%\bin;%PATH%"

REM Set Maven to local installation
set "MAVEN_HOME=%~dp0maven-temp\apache-maven-3.9.6"
set "PATH=%MAVEN_HOME%\bin;%PATH%"

echo [OK] Using local Java and Maven
echo.

REM Navigate to java-gui directory
cd java-gui

echo Step 1: Cleaning previous builds...
call mvn clean

echo.
echo Step 2: Building the application...
call mvn package

echo.
echo Step 3: Starting the Java GUI application...
echo.
echo Make sure the C++ backend is running on port 8080!
echo.

call mvn javafx:run

pause

