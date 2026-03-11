package com.example.resq.model;

import android.content.Context;
import android.content.SharedPreferences;
import com.example.resq.utils.Constants;

public class UserSession {
    private SharedPreferences sharedPreferences;
    private SharedPreferences.Editor editor;
    private Context context;

    public UserSession(Context context) {
        this.context = context;
        sharedPreferences = context.getSharedPreferences(
                Constants.PREF_NAME, Context.MODE_PRIVATE);
        editor = sharedPreferences.edit();
    }

    /**
     * Save login session
     */
    public void createLoginSession(String userType, String email, int profileId) {
        editor.putBoolean(Constants.KEY_IS_LOGGED_IN, true);
        editor.putString(Constants.KEY_USER_TYPE, userType);
        editor.putString(Constants.KEY_USER_EMAIL, email);
        editor.putInt(Constants.KEY_PROFILE_ID, profileId);
        editor.apply();
    }

    /**
     * Check if user is logged in
     */
    public boolean isLoggedIn() {
        return sharedPreferences.getBoolean(Constants.KEY_IS_LOGGED_IN, false);
    }

    /**
     * Get user type
     */
    public String getUserType() {
        return sharedPreferences.getString(Constants.KEY_USER_TYPE, "");
    }

    /**
     * Get user email
     */
    public String getUserEmail() {
        return sharedPreferences.getString(Constants.KEY_USER_EMAIL, "");
    }

    /**
     * Get profile ID
     */
    public int getProfileId() {
        return sharedPreferences.getInt(Constants.KEY_PROFILE_ID, -1);
    }

    /**
     * Logout user
     */
    public void logoutUser() {
        editor.clear();
        editor.apply();
    }
}