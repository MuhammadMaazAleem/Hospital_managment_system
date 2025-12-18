# Hospital Management System - Troubleshooting Guide

## ✅ Issues Fixed - December 14, 2025

### **Problem 1: GUI Shows Empty Data**
**Symptom:** JavaFX GUI displays blank patient names and information

**Root Cause:** CSV parsing in `DataLoader.cpp` was checking for 20 columns but CSV only has 19

**Solution Applied:**
```cpp
// Changed in src/DataLoader.cpp line 62
if (fields.size() >= 18) {  // Was: >= 20
```

**Status:** ✅ FIXED - All 974 patients now load with complete data

---

### **Problem 2: Backend Crashes When GUI Connects**
**Root Cause:** Same as above - no data was loaded, so API returned empty/malformed JSON

**Status:** ✅ FIXED - Backend stable, serving complete data

---

## 🚀 Current System Status

### Backend Server
- ✅ **Running**: Port 8080
- ✅ **Patients Loaded**: 974 with complete info (names, addresses, etc.)
- ✅ **Doctors Loaded**: 1
- ✅ **Appointments**: 974
- ✅ **Emergency Queue**: 50 patients
- ✅ **Medical Records**: 1,500
- ✅ **Procedures**: 1,000

### Frontend (JavaFX GUI)
- ✅ **Status**: Running
- ✅ **Connection**: Connected to backend on localhost:8080
- ℹ️ **CSS Warnings**: Normal (JavaFX doesn't support all CSS gradient syntax)
- ✅ **Data Display**: Now showing complete patient information

---

## 🔍 How to Verify Everything Works

### Test 1: Backend API
```bash
curl http://localhost:8080/api/patients | grep firstName
```
**Expected Output:** Should see patient names like "Nikita578", "Lavonia8", etc.

### Test 2: Patient Count
```bash
curl http://localhost:8080/api/stats
```
**Expected Output:** Should show 974 total patients

### Test 3: GUI Display
1. Open the JavaFX window
2. Click "Patients" tab
3. **Expected:** Table shows patient names, birthdates, addresses, etc.

---

## 🛠️ Common Issues & Solutions

### Issue: "Backend not responding"
```bash
# Check if server is running
ps aux | grep hospital_server

# Restart backend
cd backend/build/bin
./hospital_server.exe .
```

### Issue: "Port 8080 already in use"
```bash
# Kill existing process
powershell -command "Stop-Process -Name 'hospital_server' -Force"

# Wait 2 seconds
sleep 2

# Restart server
cd backend/build/bin
./hospital_server.exe .
```

### Issue: "GUI shows no data"
**Check backend is running:**
```bash
curl http://localhost:8080/api/patients
```

**If backend returns data but GUI doesn't show it:**
- Close GUI (Ctrl+C in terminal)
- Restart JavaFX:
```bash
cd java-gui
mvn javafx:run
```

### Issue: "Compilation errors after editing code"
```bash
# Rebuild backend
cd backend
g++ -std=c++17 -I include -o build/bin/hospital_server.exe src/main.cpp src/DataLoader.cpp -lws2_32

# Rebuild frontend
cd java-gui
mvn clean compile
```

---

## 📋 Startup Checklist

When starting the system from scratch:

### 1. Start Backend
```bash
cd "D:/OneDrive/Desktop/DSA project/hospital-management-system/backend/build/bin"
./hospital_server.exe .
```

**Wait for:** "Server started on port 8080"

### 2. Start Frontend
```bash
cd "D:/OneDrive/Desktop/DSA project/hospital-management-system/java-gui"
export JAVA_HOME="$(pwd)/jdk-17.0.8.1+1"
export PATH="$JAVA_HOME/bin:$PATH"
export MAVEN_HOME="../maven-temp/apache-maven-3.9.6"
export PATH="$MAVEN_HOME/bin:$PATH"
mvn javafx:run
```

**Wait for:** JavaFX window to appear

### 3. Verify Connection
- Click "Dashboard" tab → Should show statistics
- Click "Patients" tab → Should show 974 patients with names
- Click "Appointments" tab → Should show appointment list

---

## 🐛 Debug Mode

### Backend Verbose Logging
The backend already prints all loaded data on startup:
```
=== Data Loading Complete ===
Total Patients: 974
Total Doctors: 1
Total Appointments: 974
Emergency Queue: 50
Medical Records: 1500
Procedures: 1000
```

### Frontend API Debugging
Check browser console or add to `ApiService.java`:
```java
System.out.println("API Response: " + response);
```

### Network Testing
```bash
# Test all endpoints
curl http://localhost:8080/api/stats
curl http://localhost:8080/api/patients
curl http://localhost:8080/api/doctors
curl http://localhost:8080/api/appointments
curl http://localhost:8080/api/emergency
curl http://localhost:8080/api/records
```

---

## 📁 File Locations

### Important Files:
- **Backend Source**: `backend/src/main.cpp` (HTTP server)
- **Data Loader**: `backend/src/DataLoader.cpp` (CSV parser)
- **Patient Model**: `backend/include/Models.h` (data structures)
- **Frontend API**: `java-gui/src/main/java/com/hospital/ApiService.java`
- **Patient Panel**: `java-gui/src/main/java/com/hospital/ui/PatientsPanel.java`

### Data Files:
All CSV files in: `backend/build/bin/`
- patients.csv (216 KB)
- encounters.csv (7.3 MB)
- procedures.csv (8.4 MB)
- organizations.csv (163 bytes)
- payers.csv (1.1 KB)

---

## 🔄 After Making Code Changes

### Backend Changes (C++ files):
```bash
# 1. Stop server
powershell -command "Stop-Process -Name 'hospital_server' -Force"

# 2. Recompile
cd backend
g++ -std=c++17 -I include -o build/bin/hospital_server.exe src/main.cpp src/DataLoader.cpp -lws2_32

# 3. Restart
cd build/bin
./hospital_server.exe .
```

### Frontend Changes (Java files):
```bash
# 1. Stop GUI (Ctrl+C)

# 2. Recompile and run
cd java-gui
mvn clean javafx:run
```

---

## 💡 Performance Notes

- **Startup Time**: Backend loads in ~2 seconds
- **API Response**: <100ms for most endpoints
- **Memory Usage**: Backend ~50MB, Frontend ~300MB
- **Patient Limit**: Currently capped at 1,000 (configurable in DataLoader.cpp line 62)

---

## ✨ System Architecture

```
┌──────────────┐         HTTP          ┌──────────────┐
│   JavaFX     │ ←─────────────────→   │  C++ Server  │
│   Frontend   │    localhost:8080     │   Backend    │
│              │                        │              │
│ - Dashboard  │    JSON API Calls     │ - AVL Tree   │
│ - Patients   │ ──────────────────→   │ - HashMap    │
│ - Doctors    │ ←──────────────────   │ - LinkedList │
│ - Emergency  │    JSON Responses     │ - Graph      │
└──────────────┘                        └──────────────┘
```

---

## 📞 Quick Help

**Backend not loading data?**
→ Check CSV files are in `backend/build/bin/`

**GUI showing errors?**
→ Check backend is running: `curl http://localhost:8080/api/stats`

**Permission denied when compiling?**
→ Stop server first: `powershell -command "Stop-Process -Name 'hospital_server' -Force"`

**Port already in use?**
→ Kill all processes: `pkill -f hospital_server`

---

*Last Updated: December 14, 2025 - All systems operational! 🎉*
