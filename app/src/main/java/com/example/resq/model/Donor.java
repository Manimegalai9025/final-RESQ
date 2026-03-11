package com.example.resq.model;

public class Donor {
    private int id;
    private int userId;
    private String name;
    private int age;
    private String gender;
    private double weight;
    private String bloodGroup;
    private int lastDonationMonths;
    private int hasIllness;
    private double hemoglobin;
    private int systolicBP;
    private int diastolicBP;
    private String phone;
    private double latitude;
    private double longitude;
    private String eligibilityStatus;
    private int eligibilityCode;

    // Constructor
    public Donor() {}

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getBloodGroup() { return bloodGroup; }
    public void setBloodGroup(String bloodGroup) { this.bloodGroup = bloodGroup; }

    public String getEligibilityStatus() { return eligibilityStatus; }
    public void setEligibilityStatus(String status) { this.eligibilityStatus = status; }

    public int getEligibilityCode() { return eligibilityCode; }
    public void setEligibilityCode(int code) { this.eligibilityCode = code; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}
