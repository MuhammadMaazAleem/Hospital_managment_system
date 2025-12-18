package com.hospital.services;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.hospital.models.*;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

public class ApiService {
    private static final String BASE_URL = "http://localhost:8080/api";
    private static final Gson gson = new Gson();

    // GET request helper
    private static String httpGet(String urlString) throws Exception {
        URL url = new URL(urlString);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setRequestProperty("Content-Type", "application/json");

        BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder response = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            response.append(line);
        }
        reader.close();
        return response.toString();
    }

    // POST request helper
    private static String httpPost(String urlString, String jsonBody) throws Exception {
        URL url = new URL(urlString);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/json");
        conn.setDoOutput(true);

        OutputStream os = conn.getOutputStream();
        os.write(jsonBody.getBytes());
        os.flush();
        os.close();

        BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder response = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            response.append(line);
        }
        reader.close();
        return response.toString();
    }

    // Stats
    public static Stats getStats() throws Exception {
        String json = httpGet(BASE_URL + "/stats");
        return gson.fromJson(json, Stats.class);
    }

    // Patients
    public static List<Patient> getPatients() throws Exception {
        String json = httpGet(BASE_URL + "/patients");
        return gson.fromJson(json, new TypeToken<List<Patient>>(){}.getType());
    }

    public static List<Patient> searchPatients(String name) throws Exception {
        String json = httpGet(BASE_URL + "/search-patients?name=" + name);
        return gson.fromJson(json, new TypeToken<List<Patient>>(){}.getType());
    }

    public static Patient addPatient(String name, int age, String gender, String city, String phone) throws Exception {
        JSONObject jsonObj = new JSONObject();
        jsonObj.put("name", name);
        jsonObj.put("age", age);
        jsonObj.put("gender", gender);
        jsonObj.put("city", city);
        jsonObj.put("phone", phone);

        String response = httpPost(BASE_URL + "/add-patient", jsonObj.toString());
        return gson.fromJson(response, Patient.class);
    }

    // Doctors
    public static List<Doctor> getDoctors() throws Exception {
        String json = httpGet(BASE_URL + "/doctors");
        return gson.fromJson(json, new TypeToken<List<Doctor>>(){}.getType());
    }

    // Appointments
    public static List<Appointment> getAppointments() throws Exception {
        String json = httpGet(BASE_URL + "/appointments");
        return gson.fromJson(json, new TypeToken<List<Appointment>>(){}.getType());
    }

    public static Appointment addAppointment(String patientId, String doctorId, String date, String time, String description) throws Exception {
        JSONObject jsonObj = new JSONObject();
        jsonObj.put("patientId", patientId);
        jsonObj.put("doctorId", doctorId);
        jsonObj.put("date", date);
        jsonObj.put("time", time);
        jsonObj.put("description", description);

        String response = httpPost(BASE_URL + "/add-appointment", jsonObj.toString());
        return gson.fromJson(response, Appointment.class);
    }

    // Emergency Queue
    public static List<EmergencyPatient> getEmergencyQueue() throws Exception {
        String json = httpGet(BASE_URL + "/emergency-queue");
        return gson.fromJson(json, new TypeToken<List<EmergencyPatient>>(){}.getType());
    }

    // Medical Records
    public static List<MedicalRecord> getMedicalRecords() throws Exception {
        String json = httpGet(BASE_URL + "/medical-records");
        return gson.fromJson(json, new TypeToken<List<MedicalRecord>>(){}.getType());
    }

    public static List<MedicalRecord> getMedicalRecordsByPatient(String patientId) throws Exception {
        String json = httpGet(BASE_URL + "/medical-records?patientId=" + patientId);
        return gson.fromJson(json, new TypeToken<List<MedicalRecord>>(){}.getType());
    }

    // Procedures
    public static List<Procedure> getProcedures() throws Exception {
        String json = httpGet(BASE_URL + "/procedures");
        return gson.fromJson(json, new TypeToken<List<Procedure>>(){}.getType());
    }

    // Navigation
    public static List<String> getShortestPath(String from, String to) throws Exception {
        String json = httpGet(BASE_URL + "/shortest-path?from=" + from + "&to=" + to);
        PathResponse response = gson.fromJson(json, PathResponse.class);
        
        if (response.hasError()) {
            throw new Exception(response.getError());
        }
        
        return response.getPath();
    }
}
