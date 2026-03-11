package com.example.resq.utils;

/**
 * RESQ - Application Constants
 * Contains all configuration constants
 */
public class Constants {

    // API Configuration
    public static final String BASE_URL = "http://10.0.2.2:5000/api/";  // For Android Emulator
    // Use "http://YOUR_COMPUTER_IP:5000/api/" for real device

    // Endpoints
    public static final String ENDPOINT_REGISTER_DONOR = "register_donor";
    public static final String ENDPOINT_REGISTER_HOSPITAL = "register_hospital";
    public static final String ENDPOINT_LOGIN = "login";
    public static final String ENDPOINT_CHECK_ELIGIBILITY = "check_eligibility";
    public static final String ENDPOINT_POST_REQUEST = "post_request";
    public static final String ENDPOINT_GET_MATCHED_DONORS = "get_matched_donors";
    public static final String ENDPOINT_GET_REQUESTS = "get_requests";

    // SharedPreferences Keys
    public static final String PREF_NAME = "RESQPrefs";
    public static final String KEY_IS_LOGGED_IN = "isLoggedIn";
    public static final String KEY_USER_TYPE = "userType";
    public static final String KEY_USER_ID = "userId";
    public static final String KEY_USER_EMAIL = "userEmail";
    public static final String KEY_PROFILE_ID = "profileId";

    // User Types
    public static final String USER_TYPE_DONOR = "donor";
    public static final String USER_TYPE_HOSPITAL = "hospital";

    // Blood Groups
    public static final String[] BLOOD_GROUPS = {
            "A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"
    };

    // Eligibility Status
    public static final int ELIGIBLE = 1;
    public static final int TEMPORARILY_NOT_ELIGIBLE = 0;
    public static final int PERMANENTLY_NOT_ELIGIBLE = -1;

    // Severity Levels
    public static final String SEVERITY_LOW = "LOW";
    public static final String SEVERITY_MEDIUM = "MEDIUM";
    public static final String SEVERITY_CRITICAL = "CRITICAL";

    // Hospital Types
    public static final String[] HOSPITAL_TYPES = {
            "Government Hospital",
            "Private Hospital",
            "Trauma Center",
            "Multi-Specialty Hospital",
            "Emergency Care Center"
    };

    // Notification Channels
    public static final String CHANNEL_ID = "resq_emergency_channel";
    public static final String CHANNEL_NAME = "Emergency Blood Requests";

    // Request Codes
    public static final int REQUEST_LOGIN = 1001;
    public static final int REQUEST_REGISTER = 1002;
    public static final int REQUEST_LOCATION_PERMISSION = 1003;

    // Database
    public static final String DATABASE_NAME = "resq_local.db";
    public static final int DATABASE_VERSION = 1;

    // Validation
    public static final int MIN_AGE = 18;
    public static final int MAX_AGE = 65;
    public static final int MIN_WEIGHT = 50;
    public static final double MIN_HEMOGLOBIN_MALE = 13.0;
    public static final double MIN_HEMOGLOBIN_FEMALE = 12.5;
    public static final int MIN_DONATION_GAP_MONTHS = 3;
}
