@echo off
echo ========================================
echo Hospital Management System - Full Stack
echo ========================================
echo.

echo [1/2] Starting C++ Backend Server...
start "Hospital Backend" cmd /c "cd /d %~dp0backend\build\bin && hospital_server.exe ."

echo Waiting for backend to initialize...
timeout /t 3 /nobreak > nul

echo [2/2] Starting Java Frontend...
cd /d "%~dp0"
call run-java.bat
