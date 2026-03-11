package com.example.resq.model;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

public class ApiResponse {

    @SerializedName("success")
    private boolean success;

    @SerializedName("message")
    private String message;

    @SerializedName("user_type")
    private String userType;

    @SerializedName("profile")
    private JsonObject profile;

    @SerializedName("donor_id")
    private int donorId;

    @SerializedName("hospital_id")
    private int hospitalId;

    @SerializedName("eligibility_status")
    private String eligibilityStatus;

    @SerializedName("eligibility_code")
    private int eligibilityCode;

    @SerializedName("confidence")
    private double confidence;

    @SerializedName("request_id")
    private int requestId;

    @SerializedName("severity_level")
    private String severityLevel;

    // Getters
    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    public String getUserType() { return userType; }
    public JsonObject getProfile() { return profile; }
    public int getDonorId() { return donorId; }
    public int getHospitalId() { return hospitalId; }
    public String getEligibilityStatus() { return eligibilityStatus; }
    public int getEligibilityCode() { return eligibilityCode; }
    public double getConfidence() { return confidence; }
    public int getRequestId() { return requestId; }
    public String getSeverityLevel() { return severityLevel; }
}