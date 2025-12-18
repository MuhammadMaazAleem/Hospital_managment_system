# 🏥 Hospital Management System - Java GUI

Complete hospital management system with **Java JavaFX frontend** and **C++ backend**, featuring 5 advanced data structures.

## 🎯 Project Overview

This system demonstrates the integration of:
- **Java JavaFX GUI** - Modern, gradient-styled interface with beautiful UI
- **C++ REST API Backend** - High-performance server on port 8080
- **5 Data Structures**:
  - AVL Tree (Patient search)
  - HashMap (Doctor specialization filtering)
  - Linked List (Appointment management)
  - Priority Queue (Emergency queue)
  - Graph (Dijkstra's shortest path for hospital navigation)

## 📁 Project Structure

```
hospital-management-system/
├── backend/               # C++ Backend Server
│   ├── include/          # Data structure headers
│   ├── src/              # Source files (main.cpp, DataLoader.cpp)
│   └── build/            # Build output
│       └── bin/          # hospital_server.exe
├── java-gui/             # Java JavaFX Frontend
│   ├── pom.xml           # Maven configuration
│   └── src/
│       └── main/java/com/hospital/
│           ├── Main.java           # Application entry point
│           ├── models/             # Data models
│           │   ├── Patient.java
│           │   ├── Doctor.java
│           │   ├── Appointment.java
│           │   ├── Stats.java
│           │   └── EmergencyPatient.java
│           ├── services/           # API communication
│           │   └── ApiService.java
│           └── ui/                 # UI panels
│               ├── DashboardPanel.java
│               ├── PatientsPanel.java
│               ├── DoctorsPanel.java
│               ├── AppointmentsPanel.java
│               ├── EmergencyPanel.java
│               ├── RecordsPanel.java
│               └── NavigationPanel.java
└── *.csv                 # Hospital data files
```

## 🚀 Getting Started

### Prerequisites

1. **C++ Backend**:
   - MinGW-w64 with GCC 6.3.0+ (already installed)
   - CMake (if rebuilding)

2. **Java Frontend**:
   - Java Development Kit (JDK) 11 or higher
   - Apache Maven 3.6+

### Installation Steps

#### Step 1: Install Java JDK

Download and install Java JDK 11 or higher:
- Oracle JDK: https://www.oracle.com/java/technologies/downloads/
- OpenJDK: https://adoptium.net/

Verify installation:
```bash
java -version
javac -version
```

#### Step 2: Install Maven

Download Maven from: https://maven.apache.org/download.cgi

Extract and add to PATH, then verify:
```bash
mvn -version
```

## ▶️ Running the Application

### Option 1: Quick Start (Recommended)

1. **Start the C++ Backend**:
   ```bash
   cd backend/build/bin
   ./hospital_server.exe
   ```
   Server will start on http://localhost:8080

2. **Run the Java GUI** (in new terminal):
   ```bash
   cd java-gui
   mvn clean javafx:run
   ```

### Option 2: Build and Run

1. **Backend** (already compiled):
   ```bash
   cd backend/build/bin
   ./hospital_server.exe
   ```

2. **Java GUI** - Build first, then run:
   ```bash
   cd java-gui
   mvn clean package
   mvn javafx:run
   ```

### Option 3: Create Executable JAR

```bash
cd java-gui
mvn clean package
java -jar target/hospital-gui-1.0-SNAPSHOT.jar
```

## 🎨 Features

### 1. Dashboard (📊)
- Real-time statistics cards with gradients
- Pie chart: Patient gender distribution
- Bar chart: Appointments by status
- Beautiful card design with shadows

### 2. Patient Management (👥)
- **AVL Tree Search**: Fast patient search by name
- View all patients in table format
- Add new patients with dialog
- Fields: Name, Age, Gender, City, Phone

### 3. Doctor Directory (👨‍⚕️)
- View all doctors with specializations
- Organization and location details
- Clean table view

### 4. Appointments (📅)
- **Linked List**: All appointments display
- Schedule new appointments
- Fields: Patient ID, Doctor ID, Date, Time, Description
- Status tracking (Scheduled/Completed/Cancelled)

### 5. Emergency Queue (🚨)
- **Priority Queue**: Sorted by severity
- Color-coded priorities:
  - 🔴 Critical (Priority 1)
  - 🟠 Urgent (Priority 2)
  - 🟡 Moderate (Priority 3)
  - 🟢 Low (Priority 4+)
- Real-time queue visualization

### 6. Medical Records (📋)
- View patient medical records
- Extensible for future features

### 7. Hospital Navigation (🧭)
- **Dijkstra's Algorithm**: Find shortest path
- Interactive location selector
- Route visualization with steps
- Available locations:
  - Entrance, Reception, Emergency Room
  - ICU, Surgery, Radiology
  - Laboratory, Pharmacy, Ward A, Ward B

## 🛠️ Technology Stack

### Frontend (Java)
- **JavaFX 17.0.2** - Modern UI framework
- **Maven** - Build and dependency management
- **Gson 2.10.1** - JSON parsing
- **org.json** - JSON creation
- **JFreeChart 1.5.4** - Charts and graphs

### Backend (C++)
- **C++17** - Language standard
- **Custom HTTP Server** - Port 8080
- **Manual JSON Parsing** - Lightweight
- **Data Structures**:
  - AVL Tree (self-balancing binary search tree)
  - HashMap (specialization lookup)
  - Linked List (appointment storage)
  - Priority Queue (emergency triage)
  - Graph (Dijkstra shortest path)

## 📡 API Endpoints

| Method | Endpoint | Description | Data Structure |
|--------|----------|-------------|----------------|
| GET | `/api/stats` | System statistics | - |
| GET | `/api/patients` | All patients | AVL Tree |
| GET | `/api/search-patients?name=...` | Search patients | AVL Tree |
| POST | `/api/add-patient` | Add new patient | AVL Tree |
| GET | `/api/doctors` | All doctors | HashMap |
| GET | `/api/appointments` | All appointments | Linked List |
| POST | `/api/add-appointment` | New appointment | Linked List |
| GET | `/api/emergency-queue` | Emergency queue | Priority Queue |
| GET | `/api/shortest-path?from=...&to=...` | Navigation | Graph |

## 🔧 Troubleshooting

### Backend not starting
- Check if port 8080 is available
- Ensure CSV data files are in the correct location
- Run from `backend/build/bin/` directory

### Java GUI errors
**"JAVA_HOME not set"**:
```bash
# Windows
set JAVA_HOME=C:\Program Files\Java\jdk-11
set PATH=%JAVA_HOME%\bin;%PATH%
```

**"Maven not found"**:
- Download from https://maven.apache.org/
- Add Maven bin folder to PATH

**"JavaFX runtime components missing"**:
- Maven will auto-download JavaFX
- If issues persist: `mvn clean install`

### Connection refused
- Ensure C++ backend is running first
- Check backend is on http://localhost:8080
- Verify firewall isn't blocking port 8080

## 📊 Sample Data

- **974 Patients** - Real patient data from CSV
- **1 Doctor** - Dr. Jordan from organizations.csv
- **974 Appointments** - Linked to patients
- **50 Emergency Cases** - Priority queue entries
- **1500+ Medical Records** - Procedure history

## 🎓 Educational Value

This project demonstrates:
1. **Data Structures in Action**: See how AVL trees, hash maps, priority queues work in a real application
2. **Client-Server Architecture**: Java frontend communicates with C++ backend via REST API
3. **Cross-Language Integration**: Different languages working together seamlessly
4. **Real-World Application**: Hospital management is a practical use case
5. **Modern UI Design**: Gradient colors, shadows, responsive layout

## 👥 Contributors

- **Backend (C++)**: Advanced data structures implementation
- **Frontend (Java)**: JavaFX GUI with API integration

## 📝 License

Educational project for Data Structures course.

## 🎯 Next Steps

To extend this project:
1. Add user authentication
2. Implement medical records CRUD operations
3. Add more charts and analytics
4. Implement appointment reminders
5. Add doctor availability scheduling
6. Export reports to PDF
7. Add patient history timeline

## 🆘 Support

If you encounter issues:
1. Verify Java and Maven are installed correctly
2. Ensure C++ backend is running on port 8080
3. Check console for error messages
4. Review API responses in browser: http://localhost:8080/api/stats

---

**Built with ❤️ for Data Structures Project**
