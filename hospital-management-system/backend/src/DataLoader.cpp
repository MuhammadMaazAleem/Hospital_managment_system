#include "../include/AVLTree.h"
#include "../include/HashMap.h"
#include "../include/PriorityQueue.h"
#include "../include/Graph.h"
#include "../include/LinkedList.h"
#include "../include/Models.h"
#include "../include/HospitalDB.h"
#include <iostream>
#include <fstream>
#include <sstream>
#include <string>
#include <vector>
#include <algorithm>
#include <random>
#include <ctime>

using namespace std;

// Helper function to trim whitespace
string trim(const string& str) {
    size_t first = str.find_first_not_of(" \t\r\n");
    if (first == string::npos) return "";
    size_t last = str.find_last_not_of(" \t\r\n");
    return str.substr(first, last - first + 1);
}

// Parse CSV line handling quoted fields
vector<string> parseCSVLine(const string& line) {
    vector<string> result;
    string current;
    bool inQuotes = false;
    
    for (size_t i = 0; i < line.length(); i++) {
        char c = line[i];
        
        if (c == '"') {
            inQuotes = !inQuotes;
        } else if (c == ',' && !inQuotes) {
            result.push_back(trim(current));
            current.clear();
        } else {
            current += c;
        }
    }
    result.push_back(trim(current));
    return result;
}

// Load patients from CSV
void loadPatients(HospitalDB& db, const string& filename) {
    ifstream file(filename);
    if (!file.is_open()) {
        cerr << "Error opening patients file: " << filename << endl;
        return;
    }
    
    string line;
    getline(file, line); // Skip header
    
    int count = 0;
    while (getline(file, line) && count < 1000) {
        auto fields = parseCSVLine(line);
        if (fields.size() >= 18) {
            Patient patient;
            patient.id = fields[0];           // Id (column 1)
            patient.birthdate = fields[1];    // BIRTHDATE (column 2)
            patient.firstName = fields[4];    // FIRST (column 5)
            patient.lastName = fields[5];     // LAST (column 6)
            patient.gender = fields[11];      // GENDER (column 12)
            patient.race = fields[9];         // RACE (column 10)
            patient.ethnicity = fields[10];   // ETHNICITY (column 11)
            patient.address = fields[13];     // ADDRESS (column 14)
            patient.city = fields[14];        // CITY (column 15)
            patient.state = fields[15];       // STATE (column 16)
            patient.zip = fields[17];         // ZIP (column 18)
            
            db.addPatient(patient);
            count++;
        }
    }
    
    file.close();
    cout << "Loaded " << count << " patients" << endl;
}

// Load organizations and create doctors
void loadOrganizations(HospitalDB& db, const string& filename) {
    ifstream file(filename);
    if (!file.is_open()) {
        cerr << "Error opening organizations file: " << filename << endl;
        return;
    }
    
    string line;
    getline(file, line); // Skip header
    
    vector<string> specializations = {
        "Cardiology", "Neurology", "Orthopedics", "Pediatrics",
        "Emergency Medicine", "General Surgery", "Internal Medicine",
        "Radiology", "Oncology", "Dermatology"
    };
    
    vector<string> firstNames = {
        "John", "Sarah", "Michael", "Emily", "David", "Jennifer",
        "Robert", "Lisa", "William", "Jessica"
    };
    
    vector<string> lastNames = {
        "Smith", "Johnson", "Williams", "Brown", "Jones",
        "Garcia", "Miller", "Davis", "Rodriguez", "Martinez"
    };
    
    int count = 0;
    int doctorIndex = 0;
    
    while (getline(file, line) && count < 500) {
        auto fields = parseCSVLine(line);
        if (fields.size() >= 7) {
            Doctor doctor;
            doctor.id = "DOC-" + to_string(doctorIndex++);
            doctor.name = firstNames[count % firstNames.size()] + " " + 
                         lastNames[count % lastNames.size()];
            doctor.specialization = specializations[count % specializations.size()];
            doctor.organization = fields[1]; // NAME
            doctor.address = fields[2];
            doctor.city = fields[3];
            doctor.state = fields[4];
            doctor.availableSlots = 5 + (count % 10);
            
            db.addDoctor(doctor);
            count++;
        }
    }
    
    file.close();
    cout << "Loaded " << count << " doctors" << endl;
}

// Load encounters as medical records
void loadEncounters(HospitalDB& db, const string& filename) {
    ifstream file(filename);
    if (!file.is_open()) {
        cerr << "Error opening encounters file: " << filename << endl;
        return;
    }
    
    string line;
    getline(file, line); // Skip header
    
    int count = 0;
    while (getline(file, line) && count < 1500) {
        auto fields = parseCSVLine(line);
        if (fields.size() >= 10) {
            MedicalRecord record;
            record.id = fields[0];
            record.date = fields[1];
            record.patientId = fields[2];
            record.encounterClass = fields[4];
            record.description = fields[5];
            record.reasonCode = fields.size() > 6 ? fields[6] : "";
            
            try {
                record.cost = fields.size() > 9 ? stod(fields[9]) : 0.0;
            } catch (...) {
                record.cost = 0.0;
            }
            
            db.addMedicalRecord(record);
            count++;
        }
    }
    
    file.close();
    cout << "Loaded " << count << " medical records" << endl;
}

// Load procedures
void loadProcedures(HospitalDB& db, const string& filename) {
    ifstream file(filename);
    if (!file.is_open()) {
        cerr << "Error opening procedures file: " << filename << endl;
        return;
    }
    
    string line;
    getline(file, line); // Skip header
    
    int count = 0;
    while (getline(file, line) && count < 1000) {
        auto fields = parseCSVLine(line);
        if (fields.size() >= 7) {
            Procedure procedure;
            procedure.id = fields[1];
            procedure.date = fields[0];
            procedure.patientId = fields[2];
            procedure.encounterId = fields[3];
            procedure.code = fields[4];
            procedure.description = fields[5];
            
            try {
                procedure.baseCost = fields.size() > 6 ? stod(fields[6]) : 0.0;
            } catch (...) {
                procedure.baseCost = 0.0;
            }
            
            procedure.reasonCode = fields.size() > 7 ? fields[7] : "";
            
            db.addProcedure(procedure);
            count++;
        }
    }
    
    file.close();
    cout << "Loaded " << count << " procedures" << endl;
}

// Generate sample appointments
void generateAppointments(HospitalDB& db) {
    auto patients = db.getAllPatients();
    auto doctors = db.getAllDoctors();
    
    if (patients.empty() || doctors.empty()) return;
    
    vector<string> statuses = {"Scheduled", "Completed", "Cancelled", "In-Progress"};
    vector<string> times = {"09:00", "10:00", "11:00", "14:00", "15:00", "16:00"};
    
    srand(time(nullptr));
    
    int count = 0;
    for (int i = 0; i < 2000 && i < patients.size(); i++) {
        Appointment appointment;
        appointment.id = "APT-" + to_string(i);
        appointment.patientId = patients[i % patients.size()].id;
        appointment.doctorId = doctors[i % doctors.size()].id;
        appointment.date = "2024-12-" + to_string(1 + (i % 30));
        appointment.time = times[i % times.size()];
        appointment.status = statuses[i % statuses.size()];
        appointment.description = "Regular checkup";
        
        db.addAppointment(appointment);
        count++;
    }
    
    cout << "Generated " << count << " appointments" << endl;
}

// Generate emergency queue
void generateEmergencyQueue(HospitalDB& db) {
    auto patients = db.getAllPatients();
    if (patients.empty()) return;
    
    vector<string> conditions = {
        "Cardiac Arrest", "Severe Trauma", "Stroke",
        "Respiratory Distress", "Severe Bleeding"
    };
    
    srand(time(nullptr));
    
    for (int i = 0; i < 50 && i < patients.size(); i++) {
        EmergencyPatient ep;
        ep.patientId = patients[i].id;
        ep.name = patients[i].firstName + " " + patients[i].lastName;
        ep.priority = 1 + (i % 4); // 1-4
        ep.arrivalTime = "2024-12-12 " + to_string(8 + (i % 12)) + ":00";
        ep.condition = conditions[i % conditions.size()];
        
        db.addEmergencyPatient(ep);
    }
    
    cout << "Generated emergency queue with " << db.getEmergencyQueueSize() << " patients" << endl;
}

// Generate hospital room graph
void generateHospitalGraph(HospitalDB& db) {
    // Create rooms
    vector<string> rooms = {
        "Emergency", "ICU", "Ward-A", "Ward-B", "Ward-C",
        "OT-1", "OT-2", "Lab", "Radiology", "Pharmacy",
        "Reception", "Waiting-Area"
    };
    
    for (const auto& room : rooms) {
        db.addRoom(room);
    }
    
    // Connect rooms with distances
    db.connectRooms("Reception", "Emergency", 10);
    db.connectRooms("Reception", "Waiting-Area", 5);
    db.connectRooms("Emergency", "ICU", 15);
    db.connectRooms("ICU", "OT-1", 20);
    db.connectRooms("ICU", "OT-2", 25);
    db.connectRooms("Ward-A", "Ward-B", 10);
    db.connectRooms("Ward-B", "Ward-C", 10);
    db.connectRooms("Lab", "Radiology", 15);
    db.connectRooms("Emergency", "Lab", 30);
    db.connectRooms("Pharmacy", "Reception", 12);
    db.connectRooms("Waiting-Area", "Ward-A", 20);
    
    cout << "Generated hospital room graph" << endl;
}

// Main data loader
void loadAllData(HospitalDB& db, const string& basePath) {
    cout << "Loading hospital data..." << endl;
    
    string dataPath = basePath;
    if (!dataPath.empty() && dataPath.back() != '/' && dataPath.back() != '\\') {
        dataPath += "/";
    }
    
    loadPatients(db, dataPath + "patients.csv");
    loadOrganizations(db, dataPath + "organizations.csv");
    loadEncounters(db, dataPath + "encounters.csv");
    loadProcedures(db, dataPath + "procedures.csv");
    generateAppointments(db);
    generateEmergencyQueue(db);
    generateHospitalGraph(db);
    
    cout << "\n=== Data Loading Complete ===" << endl;
    cout << "Total Patients: " << db.getPatientCount() << endl;
    cout << "Total Doctors: " << db.getDoctorCount() << endl;
    cout << "Total Appointments: " << db.getAppointmentCount() << endl;
    cout << "Emergency Queue: " << db.getEmergencyQueueSize() << endl;
    cout << "Medical Records: " << db.getAllMedicalRecords().size() << endl;
    cout << "Procedures: " << db.getAllProcedures().size() << endl;
}
