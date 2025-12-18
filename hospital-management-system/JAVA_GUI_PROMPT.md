# Java GUI Frontend Prompt for Hospital Management System

## Context
I have a **Hospital Management System** with a C++ backend server running on port 8080. I need a **Java GUI frontend** to replace the React frontend while keeping all functionality.

## Current System Architecture

### Backend (Already Working - DO NOT CHANGE)
- **Language**: C++ with HTTP REST API server
- **Port**: 8080
- **Base URL**: http://localhost:8080/api
- **Data Structures**: AVL Tree, HashMap, Priority Queue, Graph, Linked List

### API Endpoints Available

#### GET Endpoints
```
GET /api/stats - System statistics
GET /api/patients - All patients (974 patients)
GET /api/patient?id={id} - Single patient by ID
GET /api/search-patients?name={name} - Search patients by name (AVL Tree)
GET /api/doctors - All doctors
GET /api/doctors-by-specialization?specialization={spec} - Filter doctors (HashMap)
GET /api/appointments - All appointments
GET /api/appointments-by-patient?patientId={id} - Patient appointments
GET /api/emergency-queue - Emergency queue (Priority Queue/Min Heap)
GET /api/medical-records?patientId={id} - Medical records
GET /api/procedures?patientId={id} - Procedures
GET /api/shortest-path?from={room}&to={room} - Hospital navigation (Dijkstra's Algorithm)
```

#### POST Endpoints
```
POST /api/add-patient
Body: {"name":"John Doe","age":35,"gender":"Male","city":"Boston","phone":"555-1234"}

POST /api/add-appointment
Body: {"patientId":"P-123","doctorId":"DOC-0","date":"2025-12-15","time":"10:30","description":"Checkup"}
```

## Requirements for Java GUI Frontend

### Technology Stack
- **Java Version**: Java 11 or higher
- **GUI Framework**: JavaFX (preferred) or Swing
- **HTTP Client**: HttpURLConnection or Apache HttpClient
- **JSON Parsing**: org.json or Gson library
- **Design**: Modern, colorful, professional medical UI

### Required Pages/Panels

#### 1. Dashboard Panel
**Features**:
- Display 4 stat cards with icons:
  - Total Patients (blue gradient)
  - Total Doctors (green gradient)
  - Total Appointments (purple gradient)
  - Emergency Queue (red gradient)
- 2 Charts:
  - Pie Chart: Patient Gender Distribution
  - Bar Chart: Doctor Specializations
- Beautiful gradient header with hospital theme
- Status indicator showing "System Online"

**API Calls**:
- GET /api/stats
- GET /api/patients (for gender analysis)
- GET /api/doctors (for specialization chart)

#### 2. Patients Panel
**Features**:
- Beautiful gradient header (Blue → Purple → Pink)
- Search bar with real-time search using AVL Tree
- Grid/Table view of all patients
- "Add New Patient" button opening a modal dialog
- Patient cards showing: Name, Gender, ID, City
- Click patient to see detailed modal with full information

**API Calls**:
- GET /api/patients - Load all patients
- GET /api/search-patients?name={term} - Search functionality
- POST /api/add-patient - Add new patient

**Add Patient Form Fields**:
- Full Name (required)
- Age (required, 0-150)
- Gender (dropdown: Male/Female/Other)
- City (optional)
- Phone (optional)

#### 3. Doctors Panel
**Features**:
- Gradient header (Green → Emerald → Teal)
- Filter buttons by specialization (HashMap O(1) lookup)
- Doctor cards with: Name, Specialization, Organization
- "Add Doctor" button (future feature)
- Display total doctors count

**API Calls**:
- GET /api/doctors
- GET /api/doctors-by-specialization?specialization={spec}

#### 4. Appointments Panel
**Features**:
- Gradient header (Indigo → Purple → Pink)
- Status filter tabs: All, Scheduled, In-Progress, Completed, Cancelled
- Status count cards at top
- Appointment list with:
  - Patient name and ID
  - Doctor name and specialization
  - Date and time
  - Status badge (color-coded)
  - Description
- "New Appointment" button opening modal
- Linked List icon/indicator

**API Calls**:
- GET /api/appointments
- POST /api/add-appointment

**Add Appointment Form**:
- Patient dropdown (select from list)
- Doctor dropdown (with specializations)
- Date picker
- Time picker
- Description textarea

#### 5. Emergency Queue Panel
**Features**:
- Gradient header (Red → Orange → Pink)
- Priority Queue visualization
- Emergency patients sorted by severity:
  - Priority 1 (Critical) - Red
  - Priority 2 (Urgent) - Orange
  - Priority 3 (Moderate) - Yellow
  - Priority 4+ (Low) - Green
- Show queue position numbers
- Display: Patient name, Priority level, Description
- Min Heap indicator/label

**API Calls**:
- GET /api/emergency-queue

#### 6. Medical Records Panel
**Features**:
- Gradient header (Cyan → Blue → Indigo)
- Patient ID search filter
- Records table/list showing:
  - Patient ID and name
  - Date
  - Description
  - Code
  - Cost
- Related procedures list
- Pagination or scroll for large datasets

**API Calls**:
- GET /api/medical-records
- GET /api/medical-records?patientId={id}
- GET /api/procedures?patientId={id}

#### 7. Navigation Panel
**Features**:
- Gradient header (Amber → Orange → Yellow)
- Two dropdown selectors: "From Room" and "To Room"
- "Find Shortest Path" button
- Visual path display showing route
- Room options:
  - Emergency Room, ICU, Surgery, Radiology, Pharmacy, Lab, Ward-A, Ward-B, Reception, Cafeteria
- Dijkstra's Algorithm label
- Distance/path visualization

**API Calls**:
- GET /api/shortest-path?from={room}&to={room}

### UI Design Requirements

#### Color Scheme (Beautiful Gradients)
```
Dashboard: Purple (#9333ea) → Pink (#ec4899) → Red (#ef4444)
Patients: Blue (#3b82f6) → Purple (#9333ea) → Pink (#ec4899)
Doctors: Green (#10b981) → Emerald (#059669) → Teal (#14b8a6)
Appointments: Indigo (#6366f1) → Purple (#a855f7) → Pink (#ec4899)
Emergency: Red (#ef4444) → Orange (#f97316) → Pink (#ec4899)
Records: Cyan (#06b6d4) → Blue (#3b82f6) → Indigo (#6366f1)
Navigation: Amber (#f59e0b) → Orange (#f97316) → Yellow (#eab308)
```

#### UI Elements
- **Rounded corners** on all cards and panels
- **Shadow effects** for depth
- **Icons** for each section (use Unicode emojis or icon fonts):
  - 🏥 Dashboard
  - 👥 Patients
  - 👨‍⚕️ Doctors
  - 📅 Appointments
  - 🚨 Emergency
  - 📋 Records
  - 🧭 Navigation
- **Hover effects** on buttons and cards
- **Smooth transitions** between panels
- **Loading indicators** during API calls
- **Success/Error toast notifications**

#### Layout Structure
```
┌─────────────────────────────────────────┐
│  Sidebar (Purple gradient background)  │ Main Content Area
│  ┌─────────────────────────────────┐   │ ┌──────────────────────────┐
│  │ 🏥 HealthCare+                  │   │ │  Selected Panel Content  │
│  │ Advanced Hospital System        │   │ │  (Dashboard/Patients/etc)│
│  ├─────────────────────────────────┤   │ │                          │
│  │ 🏥 Dashboard                    │   │ │  Header with Gradient    │
│  │ 👥 Patients                     │   │ │  ┌────────────────────┐  │
│  │ 👨‍⚕️ Doctors                     │   │ │  │ Content Cards      │  │
│  │ 📅 Appointments                 │   │ │  │ Tables/Lists       │  │
│  │ 🚨 Emergency Queue              │   │ │  │ Charts/Graphs      │  │
│  │ 📋 Medical Records              │   │ │  └────────────────────┘  │
│  │ 🧭 Navigation                   │   │ │                          │
│  └─────────────────────────────────┘   │ └──────────────────────────┘
└─────────────────────────────────────────┘
```

### Technical Implementation Requirements

#### HTTP Communication
```java
// Example JSON GET request
URL url = new URL("http://localhost:8080/api/patients");
HttpURLConnection conn = (HttpURLConnection) url.openConnection();
conn.setRequestMethod("GET");
conn.setRequestProperty("Content-Type", "application/json");

// Read response
BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
String response = reader.readLine();

// Parse JSON (using org.json)
JSONArray patients = new JSONArray(response);
```

#### JSON Models
Create Java classes matching API responses:
```java
class Patient {
    String id;
    String firstName;
    String lastName;
    String gender;
    String birthdate;
    String city;
    // ... other fields
}

class Doctor {
    String id;
    String name;
    String specialization;
    String organization;
}

class Appointment {
    String id;
    String patientId;
    String doctorId;
    String date;
    String time;
    String status;
    String description;
}
```

#### Dependencies (Maven pom.xml)
```xml
<dependencies>
    <!-- JavaFX -->
    <dependency>
        <groupId>org.openjfx</groupId>
        <artifactId>javafx-controls</artifactId>
        <version>17.0.2</version>
    </dependency>
    <dependency>
        <groupId>org.openjfx</groupId>
        <artifactId>javafx-fxml</artifactId>
        <version>17.0.2</version>
    </dependency>
    
    <!-- JSON -->
    <dependency>
        <groupId>org.json</groupId>
        <artifactId>json</artifactId>
        <version>20230227</version>
    </dependency>
    
    <!-- Or use Gson -->
    <dependency>
        <groupId>com.google.code.gson</groupId>
        <artifactId>gson</artifactId>
        <version>2.10.1</version>
    </dependency>
    
    <!-- Charts (optional) -->
    <dependency>
        <groupId>org.jfree</groupId>
        <artifactId>jfreechart</artifactId>
        <version>1.5.3</version>
    </dependency>
</dependencies>
```

### Project Structure
```
hospital-java-gui/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── com/hospital/
│   │   │   │   ├── Main.java
│   │   │   │   ├── controllers/
│   │   │   │   │   ├── DashboardController.java
│   │   │   │   │   ├── PatientsController.java
│   │   │   │   │   ├── DoctorsController.java
│   │   │   │   │   ├── AppointmentsController.java
│   │   │   │   │   ├── EmergencyController.java
│   │   │   │   │   ├── RecordsController.java
│   │   │   │   │   └── NavigationController.java
│   │   │   │   ├── models/
│   │   │   │   │   ├── Patient.java
│   │   │   │   │   ├── Doctor.java
│   │   │   │   │   ├── Appointment.java
│   │   │   │   │   ├── EmergencyPatient.java
│   │   │   │   │   ├── MedicalRecord.java
│   │   │   │   │   └── Stats.java
│   │   │   │   ├── services/
│   │   │   │   │   ├── ApiService.java
│   │   │   │   │   └── HttpClient.java
│   │   │   │   └── utils/
│   │   │   │       ├── ColorUtils.java
│   │   │   │       └── UIHelper.java
│   │   └── resources/
│   │       ├── fxml/
│   │       │   ├── dashboard.fxml
│   │       │   ├── patients.fxml
│   │       │   ├── doctors.fxml
│   │       │   ├── appointments.fxml
│   │       │   ├── emergency.fxml
│   │       │   ├── records.fxml
│   │       │   └── navigation.fxml
│   │       ├── css/
│   │       │   └── styles.css
│   │       └── images/
│   │           └── hospital-icon.png
├── pom.xml
└── README.md
```

### Key Features to Implement

1. **AVL Tree Search** (Patients page)
   - Search input triggers GET /api/search-patients?name={term}
   - Display results in real-time
   - Show "O(log n)" performance indicator

2. **HashMap Lookup** (Doctors page)
   - Specialization filter buttons
   - GET /api/doctors-by-specialization?specialization={spec}
   - Show "O(1)" performance label

3. **Priority Queue** (Emergency page)
   - Visual priority indicators
   - Sorted by priority (1 = highest)
   - Color-coded severity levels
   - "Min Heap" label

4. **Graph/Dijkstra** (Navigation page)
   - Room selection dropdowns
   - Path visualization
   - Show route as text or visual diagram
   - "Dijkstra's Algorithm" label

5. **Linked List** (Appointments page)
   - Sequential appointment display
   - "Linked List" indicator

### Additional Requirements

- **Error Handling**: Show user-friendly messages if API is down
- **Loading States**: Progress indicators during API calls
- **Responsive Layout**: Handle window resizing
- **Data Refresh**: Refresh buttons or auto-refresh
- **Form Validation**: Validate inputs before POST requests
- **Success Notifications**: Toast/dialog when actions succeed
- **Beautiful Design**: Modern, colorful, professional medical UI

### Example Code Snippets

#### API Service Class
```java
public class ApiService {
    private static final String BASE_URL = "http://localhost:8080/api";
    
    public List<Patient> getPatients() throws Exception {
        String json = httpGet(BASE_URL + "/patients");
        // Parse JSON and return list
        return parsePatients(json);
    }
    
    public boolean addPatient(Patient patient) throws Exception {
        String json = patientToJson(patient);
        String response = httpPost(BASE_URL + "/add-patient", json);
        return response.contains("id");
    }
    
    private String httpGet(String urlString) throws Exception {
        URL url = new URL(urlString);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        // Read response...
    }
    
    private String httpPost(String urlString, String jsonBody) throws Exception {
        URL url = new URL(urlString);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/json");
        conn.setDoOutput(true);
        // Write body and read response...
    }
}
```

#### Main Application
```java
public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        BorderPane root = new BorderPane();
        
        // Create sidebar
        VBox sidebar = createSidebar();
        root.setLeft(sidebar);
        
        // Create main content area
        StackPane content = new StackPane();
        root.setCenter(content);
        
        // Apply styles
        Scene scene = new Scene(root, 1400, 900);
        scene.getStylesheets().add("css/styles.css");
        
        primaryStage.setTitle("🏥 Hospital Management System");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
```

## Summary

Create a **JavaFX desktop application** that:
1. Connects to the existing C++ backend on port 8080
2. Implements all 7 pages/panels with beautiful gradients and medical theme
3. Makes HTTP GET/POST requests to consume the REST API
4. Displays data in tables, cards, and charts
5. Allows adding new patients and appointments
6. Shows real-time search, filtering, and navigation features
7. Uses modern, colorful UI with professional medical design

The backend is already running and tested - just build the Java GUI frontend to replace the React UI while maintaining all functionality!
