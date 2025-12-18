# 🚀 Quick Start Guide - Java JavaFX GUI Version

## What Changed?
✅ **React frontend has been replaced with Java JavaFX GUI** (per teacher's requirement)  
✅ C++ backend remains unchanged  
✅ All features preserved with beautiful gradient UI  

## ⚡ Fastest Way to Run

### Step 1: Start Backend (Terminal 1)
```bash
cd backend/build/bin
./hospital_server.exe
```
✅ Server running on http://localhost:8080

### Step 2: Run Java GUI (Terminal 2)
```bash
cd java-gui
mvn clean javafx:run
```
✅ Java application launches with beautiful UI

---

## 📋 Prerequisites

### Install Java JDK
1. Download from: https://adoptium.net/
2. Choose: **Java 11 or higher** (LTS recommended)
3. Install and verify:
```bash
java -version
javac -version
```

### Install Maven
1. Download from: https://maven.apache.org/download.cgi
2. Extract to: `C:\Program Files\Apache\maven`
3. Add to PATH: `C:\Program Files\Apache\maven\bin`
4. Verify:
```bash
mvn -version
```

---

## 🎯 Features Overview

### 1. Dashboard (📊)
- Real-time statistics with gradient cards
- Pie chart: Patient gender distribution
- Bar chart: Appointment status

### 2. Patients (👥)
- **AVL Tree Search**: Fast patient lookup
- Add new patients via dialog
- View all patient details in table

### 3. Doctors (👨‍⚕️)
- Doctor directory with specializations
- **HashMap**: Efficient specialization filtering

### 4. Appointments (📅)
- **Linked List**: All appointments display
- Schedule new appointments
- Filter by status

### 5. Emergency Queue (🚨)
- **Priority Queue**: Sorted by severity
- Color-coded: 🔴 Critical, 🟠 Urgent, 🟡 Moderate, 🟢 Low

### 6. Navigation (🧭)
- **Dijkstra's Algorithm**: Shortest path finder
- Select start/end locations
- Route visualization

---

## 🐛 Troubleshooting

**"Backend not starting"**
- Port 8080 already in use? Close other apps
- Run from correct directory: `backend/build/bin/`

**"Java command not found"**
- Install Java JDK 11+
- Add JAVA_HOME to environment variables

**"Maven not recognized"**
- Download and install Maven
- Add Maven bin folder to PATH

**"Connection refused" in Java GUI**
- Start C++ backend first!
- Check http://localhost:8080/api/stats in browser

---

## 📦 Project Structure

```
hospital-management-system/
├── backend/              # C++ Server (Port 8080)
│   └── build/bin/
│       └── hospital_server.exe
├── java-gui/             # Java JavaFX GUI
│   ├── pom.xml
│   └── src/main/java/com/hospital/
│       ├── Main.java
│       ├── models/       # Patient, Doctor, Appointment
│       ├── services/     # ApiService (HTTP client)
│       └── ui/           # 7 UI Panels
├── run-backend.bat       # Start backend
└── run-java.bat          # Start Java GUI
```

---

## 🎨 Technology Stack

**Java Frontend:**
- JavaFX 17 (Modern GUI)
- Maven (Build tool)
- Gson (JSON parsing)
- JFreeChart (Charts)

**C++ Backend:**
- Custom HTTP server
- 5 Data Structures (AVL Tree, HashMap, Priority Queue, Linked List, Graph)

---

## ✅ Next Steps

1. Start backend: `run-backend.bat`
2. Start Java GUI: `run-java.bat`
3. Explore all 7 panels
4. Try searching patients (AVL Tree)
5. Add new patients and appointments
6. Check emergency queue priorities
7. Test hospital navigation

**Enjoy your Java-powered Hospital Management System! 🏥**
