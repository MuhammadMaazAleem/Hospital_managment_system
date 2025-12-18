package com.hospital.models;

public class EmergencyPatient {
    private String id;
    private String patientId;
    private String patientName;
    private int priority;
    private String description;
    private String arrivalTime;

    public EmergencyPatient() {}

    public EmergencyPatient(String id, String patientId, int priority, String description) {
        this.id = id;
        this.patientId = patientId;
        this.priority = priority;
        this.description = description;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getPatientId() { return patientId; }
    public void setPatientId(String patientId) { this.patientId = patientId; }

    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }

    public int getPriority() { return priority; }
    public void setPriority(int priority) { this.priority = priority; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(String arrivalTime) { this.arrivalTime = arrivalTime; }

    public String getPriorityLabel() {
        switch(priority) {
            case 1: return "Critical";
            case 2: return "Urgent";
            case 3: return "Moderate";
            default: return "Low";
        }
    }
}
