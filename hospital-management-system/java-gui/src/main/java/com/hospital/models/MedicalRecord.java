package com.hospital.models;

public class MedicalRecord {
    private String id;
    private String date;
    private String patientId;
    private String encounterClass;
    private String description;
    private String reasonCode;
    private double cost;

    // Constructors
    public MedicalRecord() {}

    public MedicalRecord(String id, String date, String patientId, String encounterClass, 
                        String description, String reasonCode, double cost) {
        this.id = id;
        this.date = date;
        this.patientId = patientId;
        this.encounterClass = encounterClass;
        this.description = description;
        this.reasonCode = reasonCode;
        this.cost = cost;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getPatientId() { return patientId; }
    public void setPatientId(String patientId) { this.patientId = patientId; }

    public String getEncounterClass() { return encounterClass; }
    public void setEncounterClass(String encounterClass) { this.encounterClass = encounterClass; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getReasonCode() { return reasonCode; }
    public void setReasonCode(String reasonCode) { this.reasonCode = reasonCode; }

    public double getCost() { return cost; }
    public void setCost(double cost) { this.cost = cost; }
}
