@echo off
cd /d "%~dp0build\bin"
echo Starting Hospital Management System Backend...
echo.
hospital_server.exe ..\..\..\..\
echo.
echo Server stopped. Press any key to exit...
pause
