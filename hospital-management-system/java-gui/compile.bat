@echo off
set "JAVA_HOME=d:\OneDrive\Desktop\DSA project\hospital-management-system\java-gui\jdk-17.0.8.1+1"
set "PATH=%JAVA_HOME%\bin;%PATH%"
cd "d:\OneDrive\Desktop\DSA project\hospital-management-system\java-gui"

if "%1"=="run" (
    call ..\maven-temp\apache-maven-3.9.6\bin\mvn.cmd javafx:run
) else (
    call ..\maven-temp\apache-maven-3.9.6\bin\mvn.cmd clean compile
)
