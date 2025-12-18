package com.hospital.models;

public class Patient {
    private String id;
    private String firstName;
    private String lastName;
    private String birthdate;
    private String gender;
    private String city;
    private String state;
    private String zip;
    private String address;
    private String race;
    private String ethnicity;

    // Constructors
    public Patient() {}

    public Patient(String id, String firstName, String lastName, String gender) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getFullName() { 
        return (firstName != null ? firstName : "") + " " + (lastName != null ? lastName : "");
    }

    public String getBirthdate() { return birthdate; }
    public void setBirthdate(String birthdate) { this.birthdate = birthdate; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getZip() { return zip; }
    public void setZip(String zip) { this.zip = zip; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getRace() { return race; }
    public void setRace(String race) { this.race = race; }

    public String getEthnicity() { return ethnicity; }
    public void setEthnicity(String ethnicity) { this.ethnicity = ethnicity; }

    @Override
    public String toString() {
        return getFullName() + " (" + id + ")";
    }
}
