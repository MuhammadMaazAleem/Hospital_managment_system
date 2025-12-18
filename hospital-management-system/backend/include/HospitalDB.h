#ifndef HOSPITALDB_H
#define HOSPITALDB_H

#include "AVLTree.h"
#include "HashMap.h"
#include "PriorityQueue.h"
#include "Graph.h"
#include "LinkedList.h"
#include "Models.h"
#include <vector>
#include <string>
#include <memory>
#include <algorithm>

class HospitalDB {
private:
    AVLTree<std::string, Patient> patientTree;
    HashMap<std::string, Doctor> doctorMap;
    PriorityQueue<EmergencyPatient> emergencyQueue;
    Graph hospitalGraph;
    LinkedList<Appointment> appointmentList;
    std::vector<MedicalRecord> medicalRecords;
    std::vector<Procedure> procedures;
    
public:
    // Patient operations
    void addPatient(const Patient& patient) {
        patientTree.insert(patient.id, patient);
    }
    
    bool getPatient(const std::string& id, Patient& patient) {
        return patientTree.search(id, patient);
    }
    
    std::vector<Patient> getAllPatients() {
        return patientTree.inorderValues();
    }
    
    std::vector<Patient> searchPatientsByName(const std::string& name) {
        std::vector<Patient> result;
        auto allPatients = getAllPatients();
        std::string lowerName = name;
        std::transform(lowerName.begin(), lowerName.end(), lowerName.begin(), ::tolower);
        
        for (const auto& patient : allPatients) {
            std::string fullName = patient.firstName + " " + patient.lastName;
            std::transform(fullName.begin(), fullName.end(), fullName.begin(), ::tolower);
            if (fullName.find(lowerName) != std::string::npos) {
                result.push_back(patient);
            }
        }
        return result;
    }
    
    // Doctor operations
    void addDoctor(const Doctor& doctor) {
        doctorMap.insert(doctor.id, doctor);
    }
    
    bool getDoctor(const std::string& id, Doctor& doctor) {
        return doctorMap.find(id, doctor);
    }
    
    std::vector<Doctor> getAllDoctors() {
        return doctorMap.getAllValues();
    }
    
    std::vector<Doctor> getDoctorsBySpecialization(const std::string& specialization) {
        std::vector<Doctor> result;
        auto allDoctors = getAllDoctors();
        
        for (const auto& doctor : allDoctors) {
            if (doctor.specialization.find(specialization) != std::string::npos) {
                result.push_back(doctor);
            }
        }
        return result;
    }
    
    // Emergency queue operations
    void addEmergencyPatient(const EmergencyPatient& patient) {
        emergencyQueue.push(patient);
    }
    
    EmergencyPatient getNextEmergencyPatient() {
        return emergencyQueue.pop();
    }
    
    std::vector<EmergencyPatient> getAllEmergencyPatients() {
        return emergencyQueue.getAllElements();
    }
    
    bool hasEmergencyPatients() {
        return !emergencyQueue.empty();
    }
    
    // Appointment operations
    void addAppointment(const Appointment& appointment) {
        appointmentList.pushBack(appointment);
    }
    
    std::vector<Appointment> getAllAppointments() {
        return appointmentList.toVector();
    }
    
    std::vector<Appointment> getAppointmentsByPatient(const std::string& patientId) {
        std::vector<Appointment> result;
        for (const auto& appointment : appointmentList) {
            if (appointment.patientId == patientId) {
                result.push_back(appointment);
            }
        }
        return result;
    }
    
    std::vector<Appointment> getAppointmentsByDoctor(const std::string& doctorId) {
        std::vector<Appointment> result;
        for (const auto& appointment : appointmentList) {
            if (appointment.doctorId == doctorId) {
                result.push_back(appointment);
            }
        }
        return result;
    }
    
    // Graph operations for room allocation
    void addRoom(const std::string& roomId) {
        hospitalGraph.addVertex(roomId);
    }
    
    void connectRooms(const std::string& room1, const std::string& room2, double distance = 1.0) {
        hospitalGraph.addEdge(room1, room2, distance);
    }
    
    std::vector<std::string> findShortestPath(const std::string& start, const std::string& end) {
        auto result = hospitalGraph.dijkstra(start, end);
        return result.second;
    }
    
    std::vector<std::string> getConnectedRooms(const std::string& room) {
        return hospitalGraph.bfs(room);
    }
    
    // Medical records operations
    void addMedicalRecord(const MedicalRecord& record) {
        medicalRecords.push_back(record);
    }
    
    std::vector<MedicalRecord> getMedicalRecordsByPatient(const std::string& patientId) {
        std::vector<MedicalRecord> result;
        for (const auto& record : medicalRecords) {
            if (record.patientId == patientId) {
                result.push_back(record);
            }
        }
        return result;
    }
    
    std::vector<MedicalRecord> getAllMedicalRecords() {
        return medicalRecords;
    }
    
    // Procedure operations
    void addProcedure(const Procedure& procedure) {
        procedures.push_back(procedure);
    }
    
    std::vector<Procedure> getProceduresByPatient(const std::string& patientId) {
        std::vector<Procedure> result;
        for (const auto& procedure : procedures) {
            if (procedure.patientId == patientId) {
                result.push_back(procedure);
            }
        }
        return result;
    }
    
    std::vector<Procedure> getAllProcedures() {
        return procedures;
    }
    
    // Statistics
    size_t getPatientCount() const {
        return patientTree.size();
    }
    
    size_t getDoctorCount() const {
        return doctorMap.size();
    }
    
    size_t getAppointmentCount() const {
        return appointmentList.size();
    }
    
    size_t getEmergencyQueueSize() const {
        return emergencyQueue.size();
    }
};

#endif
