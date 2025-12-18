# Hospital Management System - Backend Architecture Explained

## 🔧 What Was Wrong and How We Fixed It

### **The Problem:**
When the GUI ran, the backend was serving **incomplete patient data** - all the names, addresses, and other details were empty. This made the GUI display blank rows.

### **The Root Cause:**
The CSV parsing code in `DataLoader.cpp` was checking for **20 columns** (`fields.size() >= 20`), but the actual CSV only has **19 columns**. This caused the parser to skip all patient records!

### **The Fix:**
Changed line 62 from:
```cpp
if (fields.size() >= 20) {  // WRONG - CSV only has 19 columns
```
To:
```cpp
if (fields.size() >= 18) {  // CORRECT - only need 18 columns for required data
```

After recompiling, the backend now properly loads all 974 patients with complete information!

---

## 📚 What Are .h Files? (Header Files Explained)

### **Simple Explanation:**
`.h` files (header files) are like **blueprints** or **table of contents** for C++ programs. They tell the compiler "what exists" without explaining "how it works."

### **Think of it like a Restaurant Menu:**
- **Header file (.h)**: The menu that lists all dishes available
- **Implementation file (.cpp)**: The kitchen recipes that explain HOW to make each dish

### **Header Files in Our Backend:**
Located in `backend/include/` folder:

1. **Models.h** - Defines data structures (Patient, Doctor, Appointment, etc.)
2. **AVLTree.h** - Self-balancing binary search tree (for fast patient lookups)
3. **HashMap.h** - Hash table (for instant patient ID lookups)
4. **LinkedList.h** - Linked list (for appointment scheduling)
5. **PriorityQueue.h** - Priority queue (for emergency patient triage)
6. **Graph.h** - Graph structure (for hospital room navigation)
7. **HospitalDB.h** - Main database class that uses all the above

### **Why Use Header Files?**
```cpp
// Without header files - you'd have to copy this everywhere:
struct Patient {
    string id;
    string firstName;
    string lastName;
    // ... repeated in every file!
};

// With header files - just include once:
#include "Models.h"  // Now all files can use Patient!
```

---

## 🏗️ Backend Architecture Explained

### **Technology Stack:**
- **Language**: C++ (fast, low-level control)
- **Server**: Custom HTTP server using Winsock2 (Windows sockets)
- **Port**: 8080
- **Data Structures**: Custom implementations (no external libraries)

---

### **🗂️ Folder Structure:**

```
backend/
├── include/          # Header files (.h) - Blueprints
│   ├── AVLTree.h        → Self-balancing search tree
│   ├── Graph.h          → Hospital room navigation
│   ├── HashMap.h        → Fast patient ID lookups
│   ├── HospitalDB.h     → Main database controller
│   ├── LinkedList.h     → Appointment queue
│   ├── Models.h         → Data structures (Patient, Doctor, etc.)
│   └── PriorityQueue.h  → Emergency triage system
│
├── src/              # Implementation files (.cpp) - Actual code
│   ├── main.cpp         → HTTP server & API endpoints
│   └── DataLoader.cpp   → CSV file parser
│
└── build/
    └── bin/
        ├── hospital_server.exe  → Compiled executable
        └── *.csv               → Hospital data files
```

---

### **🔄 How the Backend Works (Step by Step):**

#### **1. Server Startup (`main.cpp`)**
```cpp
int main(int argc, char* argv[]) {
    // Step 1: Initialize database
    HospitalDB db;
    
    // Step 2: Load CSV data
    loadAllData(db, ".");  // "." means current directory
    
    // Step 3: Start HTTP server on port 8080
    HTTPServer server(db, 8080);
    server.start();
}
```

#### **2. Data Loading (`DataLoader.cpp`)**
Reads CSV files and populates data structures:
- **patients.csv** → 974 patients loaded into HashMap + AVLTree
- **organizations.csv** → 1 doctor/organization
- **encounters.csv** → 1,500 medical records
- **procedures.csv** → 1,000 medical procedures

#### **3. HTTP Request Handling (`main.cpp`)**
When JavaFX GUI makes a request like `GET /api/patients`:

```
Client (JavaFX)          Backend Server
     |                        |
     |--[GET /api/patients]-->|
     |                        |
     |                   Parse request
     |                   Query database
     |                   Build JSON response
     |                        |
     |<---[JSON patient data]-|
     |                        |
   Display                 Done
```

---

### **📊 Data Structures Used:**

#### **1. HashMap (O(1) lookups)**
```cpp
// Purpose: Instant patient lookup by ID
Patient* patient = db.getPatient("P-12345");  // Instant!
```

#### **2. AVL Tree (O(log n) sorted access)**
```cpp
// Purpose: Keep patients sorted by name for alphabetical listing
// Automatically balances itself for fast searches
```

#### **3. Priority Queue (Emergency Triage)**
```cpp
// Purpose: Emergency patients sorted by severity
// Higher priority = seen first
EmergencyPatient urgent = emergencyQueue.top();  // Get most urgent
```

#### **4. Linked List (Appointment Queue)**
```cpp
// Purpose: FIFO (First In First Out) appointment scheduling
appointments.enqueue(newAppointment);
```

#### **5. Graph (Hospital Navigation)**
```cpp
// Purpose: Find shortest path between hospital rooms
graph.findShortestPath("Room 101", "Emergency");
```

---

### **🌐 API Endpoints:**

The backend exposes these REST APIs:

| Endpoint | Method | Description |
|----------|--------|-------------|
| `/api/patients` | GET | Get all 974 patients |
| `/api/patients/{id}` | GET | Get specific patient |
| `/api/doctors` | GET | Get all doctors |
| `/api/appointments` | GET | Get all appointments |
| `/api/emergency` | GET | Get emergency queue (50 patients) |
| `/api/records` | GET | Get all 1,500 medical records |
| `/api/stats` | GET | Get statistics dashboard |

---

### **📡 Example API Response:**

**Request:** `GET http://localhost:8080/api/patients`

**Response:**
```json
[
  {
    "id": "5605b66b-e92d-c16c-1b83-b8bf7040d51f",
    "firstName": "Nikita578",
    "lastName": "Erdman779",
    "birthdate": "1977-03-19",
    "gender": "F",
    "race": "white",
    "ethnicity": "nonhispanic",
    "address": "510 Little Station Unit",
    "city": "Wakefield",
    "state": "Massachusetts",
    "zip": "01880"
  },
  // ... 973 more patients
]
```

---

### **⚡ Why C++ for Backend?**

1. **Speed**: C++ is 10-100x faster than Python/Java
2. **Memory Control**: Manual memory management (important for large datasets)
3. **Learning**: Demonstrates low-level programming & data structures
4. **No Dependencies**: Built from scratch without external libraries

---

### **🔗 How Backend Connects to JavaFX GUI:**

```
┌─────────────────┐          ┌──────────────────┐
│   JavaFX GUI    │          │  C++ Backend     │
│   (Frontend)    │          │  (Server)        │
│                 │          │                  │
│  ApiService.java│─HTTP────▶│  main.cpp        │
│  "localhost:8080"│          │  HTTPServer      │
│                 │          │                  │
│  1. Click button│          │  1. Receive HTTP │
│  2. Call API    │          │  2. Query DB     │
│  3. Parse JSON  │◀─JSON────│  3. Return JSON  │
│  4. Update UI   │          │  4. Send response│
└─────────────────┘          └──────────────────┘
```

---

### **🛠️ Current System Status:**

✅ **Backend**: Running on port 8080  
✅ **Data Loaded**: 974 patients with complete info  
✅ **API Working**: All endpoints responding  
✅ **JavaFX GUI**: Launched and connected  
✅ **Bug Fixed**: CSV parsing now reads all fields correctly  

---

### **📝 Quick Reference:**

**Start Backend:**
```bash
cd backend/build/bin
./hospital_server.exe .
```

**Start Frontend:**
```bash
cd java-gui
mvn javafx:run
```

**Test Backend:**
```bash
curl http://localhost:8080/api/patients
```

**Rebuild Backend (after code changes):**
```bash
cd backend
g++ -std=c++17 -I include -o build/bin/hospital_server.exe src/main.cpp src/DataLoader.cpp -lws2_32
```

---

## 🎓 Learning Takeaways:

1. **.h files** = Declarations (what exists)
2. **.cpp files** = Definitions (how it works)
3. **Data structures** = Choose the right tool for the job
4. **API design** = Clean interface between frontend & backend
5. **Debugging** = Check data formats, not just code logic!

---

*Your Hospital Management System is now fully operational! 🏥✨*
