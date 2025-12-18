# 🏥 Hospital Management System - Architecture

```
┌─────────────────────────────────────────────────────────────────────────┐
│                                                                         │
│                    HOSPITAL MANAGEMENT SYSTEM                           │
│                                                                         │
│  ┌───────────────────────────┐         ┌──────────────────────────┐   │
│  │                           │         │                          │   │
│  │   JAVA JAVAFX FRONTEND    │  HTTP   │    C++ BACKEND SERVER    │   │
│  │                           │ ◄─────► │                          │   │
│  │   Port: GUI Application   │  8080   │    Port: 8080            │   │
│  │                           │         │                          │   │
│  └───────────────────────────┘         └──────────────────────────┘   │
│                                                                         │
└─────────────────────────────────────────────────────────────────────────┘
```

---

## 🎯 Frontend Architecture (Java JavaFX)

```
Main.java (Entry Point)
    ├── BorderPane Layout
    │   ├── Left: Sidebar Navigation
    │   │   ├── Header (🏥 HealthCare+)
    │   │   └── 7 Menu Buttons
    │   │       ├── 📊 Dashboard
    │   │       ├── 👥 Patients
    │   │       ├── 👨‍⚕️ Doctors
    │   │       ├── 📅 Appointments
    │   │       ├── 🚨 Emergency
    │   │       ├── 📋 Records
    │   │       └── 🧭 Navigation
    │   │
    │   └── Center: Content Area (StackPane)
    │       └── Switches between panels
    │
    ├── Models (Data Objects)
    │   ├── Patient.java (11 fields)
    │   ├── Doctor.java (7 fields)
    │   ├── Appointment.java (7 fields)
    │   ├── Stats.java (4 fields)
    │   └── EmergencyPatient.java (6 fields)
    │
    ├── Services (API Communication)
    │   └── ApiService.java
    │       ├── httpGet(url) → String
    │       ├── httpPost(url, json) → String
    │       ├── getStats() → Stats
    │       ├── getPatients() → List<Patient>
    │       ├── searchPatients(name) → List<Patient>
    │       ├── addPatient(...) → Patient
    │       ├── getDoctors() → List<Doctor>
    │       ├── getAppointments() → List<Appointment>
    │       ├── addAppointment(...) → Appointment
    │       ├── getEmergencyQueue() → List<EmergencyPatient>
    │       └── getShortestPath(from, to) → List<String>
    │
    └── UI Panels (7 Panels)
        ├── DashboardPanel.java
        │   ├── 4 Stat Cards (gradient backgrounds)
        │   ├── PieChart (Gender distribution)
        │   └── BarChart (Appointment status)
        │
        ├── PatientsPanel.java
        │   ├── Search TextField (AVL Tree)
        │   ├── TableView (7 columns)
        │   ├── Add Patient Dialog
        │   └── Refresh Button
        │
        ├── DoctorsPanel.java
        │   ├── TableView (6 columns)
        │   └── Refresh Button
        │
        ├── AppointmentsPanel.java
        │   ├── TableView (7 columns)
        │   ├── Add Appointment Dialog
        │   └── Refresh Button
        │
        ├── EmergencyPanel.java
        │   ├── TableView with color-coded cells
        │   │   ├── 🔴 Critical (Priority 1)
        │   │   ├── 🟠 Urgent (Priority 2)
        │   │   ├── 🟡 Moderate (Priority 3)
        │   │   └── 🟢 Low (Priority 4+)
        │   └── Refresh Button
        │
        ├── RecordsPanel.java
        │   └── Placeholder for medical records
        │
        └── NavigationPanel.java
            ├── From ComboBox (10 locations)
            ├── To ComboBox (10 locations)
            ├── Find Path Button
            └── Route Display TextArea
```

---

## 🔧 Backend Architecture (C++)

```
main.cpp (HTTP Server on port 8080)
    │
    ├── Data Structures
    │   ├── AVLTree<Patient>
    │   │   └── searchByName(name) → O(log n)
    │   │
    │   ├── HashMap<string, vector<Doctor>>
    │   │   └── getBySpecialization(spec) → O(1)
    │   │
    │   ├── LinkedList<Appointment>
    │   │   └── getAllAppointments() → O(n)
    │   │
    │   ├── PriorityQueue<EmergencyPatient>
    │   │   └── getQueue() → Sorted by priority
    │   │
    │   └── Graph (Adjacency List)
    │       └── dijkstra(from, to) → Shortest path
    │
    ├── REST API Endpoints (HTTP Server)
    │   ├── GET  /api/stats
    │   ├── GET  /api/patients
    │   ├── GET  /api/search-patients?name=...
    │   ├── POST /api/add-patient
    │   ├── GET  /api/doctors
    │   ├── GET  /api/appointments
    │   ├── POST /api/add-appointment
    │   ├── GET  /api/emergency-queue
    │   └── GET  /api/shortest-path?from=...&to=...
    │
    └── Data Loading
        ├── patients.csv → AVLTree (974 records)
        ├── organizations.csv → Doctors (1 doctor)
        ├── encounters.csv → Appointments (974 records)
        ├── procedures.csv → Emergency Queue (50 cases)
        └── Graph nodes (10 hospital locations)
```

---

## 📡 Communication Flow

```
┌─────────────────┐                              ┌──────────────────┐
│                 │   1. User clicks button       │                  │
│   UI Panel      │                               │                  │
│  (e.g., Search) │   2. Create new Thread        │                  │
│                 │                               │                  │
└────────┬────────┘                               │                  │
         │                                        │                  │
         │ 3. ApiService.searchPatients("John")  │                  │
         ▼                                        │                  │
┌─────────────────┐                               │                  │
│                 │                               │                  │
│  ApiService     │   4. HTTP GET Request         │   C++ Backend    │
│  (Java)         │   ─────────────────────────►  │   HTTP Server    │
│                 │                               │   (Port 8080)    │
│                 │   5. JSON Response            │                  │
│                 │   ◄─────────────────────────  │                  │
└────────┬────────┘                               └──────────────────┘
         │                                                  │
         │ 6. Gson parses JSON                             │
         │    to List<Patient>                             │
         │                                                  │
         │ 7. Platform.runLater(() -> {                    │
         │      update UI with results                     │
         │    })                                            │
         ▼                                                  ▼
┌─────────────────┐                              ┌──────────────────┐
│                 │                               │                  │
│   TableView     │   8. Display results          │  AVL Tree        │
│   Updated       │                               │  Search          │
│                 │                               │  O(log n)        │
└─────────────────┘                              └──────────────────┘
```

---

## 🗂️ Data Flow: Add Patient Example

```
1. User clicks "Add Patient" button in PatientsPanel
   │
   ▼
2. Dialog opens with form fields:
   ├── Name: "John Doe"
   ├── Age: 35
   ├── Gender: "M"
   ├── City: "Boston"
   └── Phone: "555-1234"
   │
   ▼
3. User clicks "Add" → Dialog returns filled data
   │
   ▼
4. PatientsPanel calls:
   ApiService.addPatient("John Doe", 35, "M", "Boston", "555-1234")
   │
   ▼
5. ApiService creates JSON:
   {
     "name": "John Doe",
     "age": 35,
     "gender": "M",
     "city": "Boston",
     "phone": "555-1234"
   }
   │
   ▼
6. HTTP POST to http://localhost:8080/api/add-patient
   │
   ▼
7. C++ Backend receives request
   │
   ▼
8. Backend parses JSON manually
   │
   ▼
9. Creates Patient object
   │
   ▼
10. Inserts into AVL Tree (self-balancing)
    │
    ▼
11. Returns JSON response:
    {
      "id": "P975",
      "firstName": "John",
      "lastName": "Doe",
      "gender": "M",
      "city": "Boston",
      ...
    }
    │
    ▼
12. ApiService receives response
    │
    ▼
13. Gson parses to Patient object
    │
    ▼
14. Platform.runLater() updates UI
    │
    ▼
15. Success message shown to user
    │
    ▼
16. PatientsPanel refreshes table with all patients
```

---

## 🎨 UI Component Hierarchy

```
Stage
 └── Scene (1400x900)
     └── BorderPane (root)
         ├── Left: VBox (Sidebar - 280px)
         │   ├── VBox (Header)
         │   │   ├── Label "🏥 HealthCare+" (28px bold)
         │   │   └── Label "Advanced Hospital System" (12px)
         │   ├── Separator
         │   └── 7x Button (Menu items)
         │       └── gradient backgrounds
         │
         └── Center: StackPane (Content Area)
             └── Currently Active Panel
                 ├── VBox (Main container)
                 │   ├── Label (Title - 32px bold)
                 │   ├── HBox (Controls)
                 │   │   └── Buttons, TextFields, etc.
                 │   └── TableView / Charts / Forms
                 │       └── gradient backgrounds
                 └── background: linear-gradient
```

---

## 🔄 Data Structure Operations

### AVL Tree (Patient Search)
```
Operation: Search by Name
┌───────────────┐
│   Root Node   │  Time: O(log n)
│   "Johnson"   │  Space: O(n)
└───┬───────┬───┘
    │       │
┌───▼───┐ ┌─▼─────┐
│"Davis"│ │"Smith" │
└───┬───┘ └───┬────┘
    │         │
  ┌─▼──┐   ┌─▼────┐
  │"Cox"│   │"Wilson"│
  └────┘   └──────┘

Search "Davis":
Root → Left → Found! (2 comparisons)
```

### HashMap (Doctor Specialization)
```
Hash Function: specialization.hashCode() % tableSize

┌──────────────────────────────────┐
│  Index  │  Specialization │ Docs │
├─────────┼──────────────────┼──────┤
│    0    │  Cardiology      │  15  │
│    1    │  Neurology       │  12  │
│    2    │  Orthopedics     │  20  │
│   ...   │       ...        │ ...  │
└──────────────────────────────────┘

Lookup: O(1) average time
```

### Priority Queue (Emergency)
```
Min Heap by Priority:

        [1] Critical
       /   \
    [2]     [2]
   Urgent  Urgent
   /  \     /  \
[3]  [3]  [4]  [4]
Mod  Mod  Low  Low

Extract Min: O(log n)
Insert: O(log n)
Peek: O(1)
```

### Graph (Hospital Navigation)
```
Dijkstra's Algorithm:

Entrance ──5── Reception ──3── ICU
    │            │            │
    8            4            2
    │            │            │
Emergency ──6── Surgery ──7── Pharmacy

Shortest path (Entrance → Pharmacy):
Entrance → Reception → ICU → Pharmacy
Total distance: 5 + 3 + 2 = 10
```

### Linked List (Appointments)
```
Head → [Apt 1] → [Apt 2] → [Apt 3] → ... → [Apt 974] → null
       2024-01-15  2024-01-15  2024-01-16      2024-12-31

Traversal: O(n)
Insert at end: O(n)
Access by index: O(n)
```

---

## 📊 Performance Characteristics

| Operation | Data Structure | Time Complexity | Space Complexity |
|-----------|----------------|-----------------|------------------|
| Search Patient | AVL Tree | O(log n) | O(n) |
| Add Patient | AVL Tree | O(log n) | O(1) |
| Get Doctor by Spec | HashMap | O(1) avg | O(n) |
| Get All Appointments | Linked List | O(n) | O(1) |
| Get Next Emergency | Priority Queue | O(log n) | O(n) |
| Find Shortest Path | Graph (Dijkstra) | O((V+E) log V) | O(V) |

Where:
- n = number of elements
- V = number of vertices (locations)
- E = number of edges (connections)

---

## 🎯 Key Technologies

### Java Frontend
```
JavaFX 17.0.2
    ├── Controls: Button, Label, TableView, TextField, ComboBox
    ├── Layouts: BorderPane, VBox, HBox, StackPane, GridPane
    ├── Charts: PieChart, BarChart (JFreeChart)
    ├── Styling: Inline CSS with gradients
    └── Threading: Platform.runLater() for UI updates

Maven 3.9.x
    ├── Dependency Management
    ├── Build Lifecycle
    └── JavaFX Plugin

Gson 2.10.1
    ├── JSON → Java Object
    └── TypeToken for generics

org.json 20230227
    └── Java Object → JSON
```

### C++ Backend
```
C++17
    ├── namespace std
    ├── Custom HTTP Server
    ├── Manual JSON parsing (string manipulation)
    └── Templates for generic data structures

Data Structures
    ├── AVL Tree (self-balancing)
    ├── Hash Map (chaining for collisions)
    ├── Linked List (singly-linked)
    ├── Priority Queue (binary min-heap)
    └── Graph (adjacency list)
```

---

**This architecture provides a robust, scalable hospital management system with efficient data structure implementations and a beautiful modern UI.** 🏥✨
