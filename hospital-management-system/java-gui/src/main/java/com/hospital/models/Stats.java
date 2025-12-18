package com.hospital.models;

public class Stats {
    private int patients;
    private int doctors;
    private int appointments;
    private int emergencyQueue;

    public Stats() {}

    public Stats(int patients, int doctors, int appointments, int emergencyQueue) {
        this.patients = patients;
        this.doctors = doctors;
        this.appointments = appointments;
        this.emergencyQueue = emergencyQueue;
    }

    public int getPatients() { return patients; }
    public void setPatients(int patients) { this.patients = patients; }

    public int getDoctors() { return doctors; }
    public void setDoctors(int doctors) { this.doctors = doctors; }

    public int getAppointments() { return appointments; }
    public void setAppointments(int appointments) { this.appointments = appointments; }

    public int getEmergencyQueue() { return emergencyQueue; }
    public void setEmergencyQueue(int emergencyQueue) { this.emergencyQueue = emergencyQueue; }
}
