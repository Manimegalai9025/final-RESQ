package com.example.resq.model;

public class BloodRequest {
    private int id;
    private int hospitalId;
    private String hospitalName;
    private String bloodGroup;
    private int unitsRequired;
    private String patientCondition;
    private String severityLevel;
    private double latitude;
    private double longitude;
    private String createdAt;
    private String status;
    private String address;
    private String phone;

    // Constructor
    public BloodRequest() {}

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getHospitalName() { return hospitalName; }
    public void setHospitalName(String name) { this.hospitalName = name; }

    public String getBloodGroup() { return bloodGroup; }
    public void setBloodGroup(String group) { this.bloodGroup = group; }

    public int getUnitsRequired() { return unitsRequired; }
    public void setUnitsRequired(int units) { this.unitsRequired = units; }

    public String getPatientCondition() { return patientCondition; }
    public void setPatientCondition(String condition) { this.patientCondition = condition; }

    public String getSeverityLevel() { return severityLevel; }
    public void setSeverityLevel(String level) { this.severityLevel = level; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String created) { this.createdAt = created; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}
