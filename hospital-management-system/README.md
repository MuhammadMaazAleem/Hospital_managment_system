# Hospital Management System 🏥

A comprehensive hospital management system built with **Java JavaFX** GUI frontend and **C++** backend, implementing advanced data structures and algorithms for efficient healthcare data management.

## 🎯 Project Overview

This project manages **974 patient records**, **1 doctor**, and **974 appointments** using efficient data structures and algorithms, demonstrating real-world applications of computer science fundamentals.

**✨ NEW: Replaced React frontend with Java JavaFX GUI per teacher's requirements**

## ✨ Features

### Java JavaFX GUI Features
- ✅ Beautiful gradient-styled dashboard with statistics
- ✅ Patient management with AVL Tree search
- ✅ Doctor directory display
- ✅ Appointment scheduling with add dialog
- ✅ Emergency queue with color-coded priorities
- ✅ Hospital navigation (Dijkstra's shortest path)
- ✅ Medical records viewer
- ✅ Modern UI with charts and tables

## 🔧 Data Structures Implemented (C++ Backend)

| Data Structure | Purpose |
|---------------|---------|
| **AVL Tree** | Patient records (balanced search by name) |
| **Hash Map** | Quick doctor lookup by specialization |
| **Priority Queue (Min Heap)** | Emergency patient prioritization |
| **Graph** | Hospital navigation & pathfinding (Dijkstra) |
| **Linked List** | Appointment scheduling |

## 🎯 Algorithms Implemented

- **Dijkstra's Algorithm**: Shortest path for hospital navigation
- **AVL Tree Balancing**: Efficient patient search
- **Priority Queue Heapify**: Emergency triage sorting
- **Hash Function**: Fast doctor specialization lookup

## 📦 Tech Stack

### Frontend (NEW - Java JavaFX)
- JavaFX 17.0.2 (Modern GUI framework)
- Maven (Build tool)
- Gson 2.10.1 (JSON parsing)
- org.json (JSON creation)
- JFreeChart 1.5.4 (Charts and graphs)

### Backend
- C++ 17
- Custom HTTP Server (Port 8080)
- Manual JSON Parsing
- Custom Data Structures Implementation

## 🚀 Getting Started

### Prerequisites
- **Java JDK 11+** (for JavaFX frontend)
- **Apache Maven 3.6+** (for building Java GUI)
- **C++ Compiler** (MinGW-w64 GCC 6.3.0+ already configured)

### Quick Start

**Step 1: Start the C++ Backend**
```bash
cd hospital-management-system/backend/build/bin
./hospital_server.exe
```
Server will start on http://localhost:8080

**Step 2: Run the Java GUI** (in a new terminal)
```bash
cd hospital-management-system/java-gui
mvn clean javafx:run
```

### Using the Convenient Scripts

**Windows:**
```bash
# Start backend (Terminal 1)
run-backend.bat

# Start Java GUI (Terminal 2)
run-java.bat
```

**Linux/Mac:**
```bash
# Start backend (Terminal 1)
./backend/build.sh
cd backend/build/bin && ./hospital_server

# Start Java GUI (Terminal 2)
chmod +x run-java.sh
./run-java.sh
```


## 📁 Data Files

The CSV files are already included in the project root:
- `patients.csv` (974 patient records)
- `encounters.csv` (27,000+ medical encounters)
- `procedures.csv` (47,000+ procedures)
- `organizations.csv` (1 hospital organization)
- `payers.csv` (Insurance payers)

## 🌐 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/patients` | Get all patients |
| GET | `/api/patients/:id` | Get patient by ID |
| POST | `/api/patients/search` | Search patients |
| GET | `/api/appointments` | Get all appointments |
| POST | `/api/appointments` | Book new appointment |
| GET | `/api/emergency-queue` | Get emergency queue |
| POST | `/api/emergency-queue` | Add emergency patient |
| GET | `/api/doctors/:specialization` | Get doctors by specialization |
| GET | `/api/analytics` | Get dashboard analytics |
| POST | `/api/ambulance/route` | Calculate shortest route |

## 🎨 UI Features

- **Modern Dashboard**: Overview of key metrics
- **Patient Search**: Fast search with autocomplete
- **Appointment Calendar**: Interactive booking system
- **Emergency Queue**: Real-time priority display
- **Analytics Charts**: Visual data representation
- **Responsive Design**: Works on all devices

## 📊 Data Statistics

- **Patients**: 975+ records
- **Encounters**: 27,892+ records
- **Procedures**: 47,702+ records
- **Organizations**: Hospital data
- **Total Dataset**: 1000+ active records

## 🏗️ Project Structure

```
hospital-management-system/
├── backend/
│   ├── include/
│   │   ├── AVLTree.h
│   │   ├── HashMap.h
│   │   ├── PriorityQueue.h
│   │   ├── Graph.h
│   │   ├── BTree.h
│   │   └── LinkedList.h
│   ├── src/
│   │   ├── main.cpp
│   │   ├── DataLoader.cpp
│   │   └── Algorithms.cpp
│   ├── data/
│   │   └── (CSV files)
│   └── CMakeLists.txt
├── frontend/
│   ├── src/
│   │   ├── components/
│   │   ├── pages/
│   │   ├── services/
│   │   └── App.jsx
│   ├── package.json
│   └── vite.config.js
└── README.md
```

## 🔐 Communication

Frontend (React) ↔ REST API (HTTP) ↔ Backend (C++ Server)

## 👨‍💻 Development

### Building for Production

**Backend:**
```bash
cd backend/build
cmake --build . --config Release
```

**Frontend:**
```bash
cd frontend
npm run build
```

## 📝 License

MIT License

## 🤝 Contributing

Feel free to submit issues and enhancement requests!

---

**Built with ❤️ for DSA Project**
