@echo off
cd /d "%~dp0backend\build\bin"
start "Hospital Backend Server" cmd /k hospital_server.exe .
