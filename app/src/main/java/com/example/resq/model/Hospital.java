package com.example.resq.model;

public class Hospital {
    private int id;
    private int userId;
    private String hospitalName;
    private String licenseNumber;
    private String address;
    private String phone;
    private double latitude;
    private double longitude;
    private String hospitalType;

    // Constructor
    public Hospital() {}

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getHospitalName() { return hospitalName; }
    public void setHospitalName(String name) { this.hospitalName = name; }

    public String getLicenseNumber() { return licenseNumber; }
    public void setLicenseNumber(String license) { this.licenseNumber = license; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getHospitalType() { return hospitalType; }
    public void setHospitalType(String type) { this.hospitalType = type; }
}
