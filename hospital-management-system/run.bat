@echo off
echo ========================================
echo Starting Hospital Management System
echo ========================================
echo.

echo Starting C++ Backend Server...
cd backend\build\bin
start "Hospital Server" hospital_server.exe ..\..\..\..\

echo Waiting for server to start...
timeout /t 3 /nobreak > nul

echo.
echo Starting React Frontend...
cd ..\..\..\..\frontend
start "React Frontend" npm run dev

echo.
echo ========================================
echo System Started!
echo ========================================
echo Backend: http://localhost:8080
echo Frontend: http://localhost:3000
echo.
echo Press any key to exit...
pause > nul
