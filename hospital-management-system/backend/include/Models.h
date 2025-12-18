#ifndef MODELS_H
#define MODELS_H

#include <string>
#include <vector>
#include <sstream>
#include <iomanip>

struct Patient {
    std::string id;
    std::string birthdate;
    std::string firstName;
    std::string lastName;
    std::string gender;
    std::string race;
    std::string ethnicity;
    std::string address;
    std::string city;
    std::string state;
    std::string zip;
    
    std::string toJSON() const {
        std::stringstream ss;
        ss << "{"
           << "\"id\":\"" << id << "\","
           << "\"birthdate\":\"" << birthdate << "\","
           << "\"firstName\":\"" << firstName << "\","
           << "\"lastName\":\"" << lastName << "\","
           << "\"gender\":\"" << gender << "\","
           << "\"race\":\"" << race << "\","
           << "\"ethnicity\":\"" << ethnicity << "\","
           << "\"address\":\"" << address << "\","
           << "\"city\":\"" << city << "\","
           << "\"state\":\"" << state << "\","
           << "\"zip\":\"" << zip << "\""
           << "}";
        return ss.str();
    }
};

struct Doctor {
    std::string id;
    std::string name;
    std::string specialization;
    std::string organization;
    std::string address;
    std::string city;
    std::string state;
    int availableSlots;
    
    std::string toJSON() const {
        std::stringstream ss;
        ss << "{"
           << "\"id\":\"" << id << "\","
           << "\"name\":\"" << name << "\","
           << "\"specialization\":\"" << specialization << "\","
           << "\"organization\":\"" << organization << "\","
           << "\"address\":\"" << address << "\","
           << "\"city\":\"" << city << "\","
           << "\"state\":\"" << state << "\","
           << "\"availableSlots\":" << availableSlots
           << "}";
        return ss.str();
    }
};

struct Appointment {
    std::string id;
    std::string patientId;
    std::string doctorId;
    std::string date;
    std::string time;
    std::string status;
    std::string description;
    
    std::string toJSON() const {
        std::stringstream ss;
        ss << "{"
           << "\"id\":\"" << id << "\","
           << "\"patientId\":\"" << patientId << "\","
           << "\"doctorId\":\"" << doctorId << "\","
           << "\"date\":\"" << date << "\","
           << "\"time\":\"" << time << "\","
           << "\"status\":\"" << status << "\","
           << "\"description\":\"" << description << "\""
           << "}";
        return ss.str();
    }
};

struct EmergencyPatient {
    std::string patientId;
    std::string name;
    int priority; // 1 = Critical, 2 = Urgent, 3 = Moderate, 4 = Low
    std::string arrivalTime;
    std::string condition;
    
    bool operator<(const EmergencyPatient& other) const {
        return priority > other.priority; // Min heap (lower number = higher priority)
    }
    
    std::string toJSON() const {
        std::stringstream ss;
        ss << "{"
           << "\"patientId\":\"" << patientId << "\","
           << "\"name\":\"" << name << "\","
           << "\"priority\":" << priority << ","
           << "\"arrivalTime\":\"" << arrivalTime << "\","
           << "\"condition\":\"" << condition << "\""
           << "}";
        return ss.str();
    }
};

struct MedicalRecord {
    std::string id;
    std::string patientId;
    std::string date;
    std::string encounterClass;
    std::string description;
    std::string reasonCode;
    double cost;
    
    std::string toJSON() const {
        std::stringstream ss;
        ss << "{"
           << "\"id\":\"" << id << "\","
           << "\"patientId\":\"" << patientId << "\","
           << "\"date\":\"" << date << "\","
           << "\"encounterClass\":\"" << encounterClass << "\","
           << "\"description\":\"" << description << "\","
           << "\"reasonCode\":\"" << reasonCode << "\","
           << "\"cost\":" << std::fixed << std::setprecision(2) << cost
           << "}";
        return ss.str();
    }
};

struct Procedure {
    std::string id;
    std::string date;
    std::string patientId;
    std::string encounterId;
    std::string code;
    std::string description;
    double baseCost;
    std::string reasonCode;
    
    std::string toJSON() const {
        std::stringstream ss;
        ss << "{"
           << "\"id\":\"" << id << "\","
           << "\"date\":\"" << date << "\","
           << "\"patientId\":\"" << patientId << "\","
           << "\"encounterId\":\"" << encounterId << "\","
           << "\"code\":\"" << code << "\","
           << "\"description\":\"" << description << "\","
           << "\"baseCost\":" << std::fixed << std::setprecision(2) << baseCost << ","
           << "\"reasonCode\":\"" << reasonCode << "\""
           << "}";
        return ss.str();
    }
};

#endif
