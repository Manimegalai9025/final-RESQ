package com.example.resq.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.content.ContentValues;
import android.database.Cursor;
import com.example.resq.utils.Constants;

/**
 * RESQ - Database Helper
 * Manages local SQLite database for offline access
 */
public class DatabaseHelper extends SQLiteOpenHelper {

    // Table names
    private static final String TABLE_USERS = "users";
    private static final String TABLE_REQUESTS = "blood_requests";
    private static final String TABLE_NOTIFICATIONS = "notifications";

    // Common columns
    private static final String COL_ID = "id";

    // Users table columns
    private static final String COL_USER_TYPE = "user_type";
    private static final String COL_EMAIL = "email";
    private static final String COL_PASSWORD_HASH = "password_hash";
    private static final String COL_PROFILE_DATA = "profile_data";

    // Requests table columns
    private static final String COL_REQUEST_ID = "request_id";
    private static final String COL_HOSPITAL_NAME = "hospital_name";
    private static final String COL_BLOOD_GROUP = "blood_group";
    private static final String COL_UNITS_REQUIRED = "units_required";
    private static final String COL_SEVERITY = "severity_level";
    private static final String COL_PATIENT_CONDITION = "patient_condition";
    private static final String COL_LATITUDE = "latitude";
    private static final String COL_LONGITUDE = "longitude";
    private static final String COL_CREATED_AT = "created_at";

    // Notifications table columns
    private static final String COL_TITLE = "title";
    private static final String COL_MESSAGE = "message";
    private static final String COL_IS_READ = "is_read";
    private static final String COL_TIMESTAMP = "timestamp";

    public DatabaseHelper(Context context) {
        super(context, Constants.DATABASE_NAME, null, Constants.DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Create Users table
        String createUsersTable = "CREATE TABLE " + TABLE_USERS + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_USER_TYPE + " TEXT NOT NULL, " +
                COL_EMAIL + " TEXT UNIQUE NOT NULL, " +
                COL_PASSWORD_HASH + " TEXT NOT NULL, " +
                COL_PROFILE_DATA + " TEXT" +
                ")";
        db.execSQL(createUsersTable);

        // Create Requests table (cached requests)
        String createRequestsTable = "CREATE TABLE " + TABLE_REQUESTS + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_REQUEST_ID + " INTEGER, " +
                COL_HOSPITAL_NAME + " TEXT, " +
                COL_BLOOD_GROUP + " TEXT, " +
                COL_UNITS_REQUIRED + " INTEGER, " +
                COL_SEVERITY + " TEXT, " +
                COL_PATIENT_CONDITION + " TEXT, " +
                COL_LATITUDE + " REAL, " +
                COL_LONGITUDE + " REAL, " +
                COL_CREATED_AT + " TEXT" +
                ")";
        db.execSQL(createRequestsTable);

        // Create Notifications table
        String createNotificationsTable = "CREATE TABLE " + TABLE_NOTIFICATIONS + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_REQUEST_ID + " INTEGER, " +
                COL_TITLE + " TEXT, " +
                COL_MESSAGE + " TEXT, " +
                COL_IS_READ + " INTEGER DEFAULT 0, " +
                COL_TIMESTAMP + " TEXT" +
                ")";
        db.execSQL(createNotificationsTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_REQUESTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NOTIFICATIONS);
        onCreate(db);
    }

    /**
     * Insert user into local database
     */
    public long insertUser(String userType, String email, String passwordHash, String profileData) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_USER_TYPE, userType);
        values.put(COL_EMAIL, email);
        values.put(COL_PASSWORD_HASH, passwordHash);
        values.put(COL_PROFILE_DATA, profileData);

        long id = db.insert(TABLE_USERS, null, values);
        db.close();
        return id;
    }

    /**
     * Check if user exists
     */
    public boolean checkUser(String email, String passwordHash) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS,
                new String[]{COL_ID},
                COL_EMAIL + "=? AND " + COL_PASSWORD_HASH + "=?",
                new String[]{email, passwordHash},
                null, null, null);

        boolean exists = cursor.getCount() > 0;
        cursor.close();
        db.close();
        return exists;
    }

    /**
     * Get user profile data
     */
    public String getUserProfile(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS,
                new String[]{COL_PROFILE_DATA},
                COL_EMAIL + "=?",
                new String[]{email},
                null, null, null);

        String profileData = null;
        if (cursor.moveToFirst()) {
            profileData = cursor.getString(0);
        }
        cursor.close();
        db.close();
        return profileData;
    }

    /**
     * Cache blood request
     */
    public long cacheBloodRequest(int requestId, String hospitalName, String bloodGroup,
                                  int units, String severity, String condition,
                                  double lat, double lon, String createdAt) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_REQUEST_ID, requestId);
        values.put(COL_HOSPITAL_NAME, hospitalName);
        values.put(COL_BLOOD_GROUP, bloodGroup);
        values.put(COL_UNITS_REQUIRED, units);
        values.put(COL_SEVERITY, severity);
        values.put(COL_PATIENT_CONDITION, condition);
        values.put(COL_LATITUDE, lat);
        values.put(COL_LONGITUDE, lon);
        values.put(COL_CREATED_AT, createdAt);

        long id = db.insert(TABLE_REQUESTS, null, values);
        db.close();
        return id;
    }

    /**
     * Get all cached requests
     */
    public Cursor getCachedRequests() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.query(TABLE_REQUESTS, null, null, null, null, null,
                COL_CREATED_AT + " DESC");
    }

    /**
     * Add notification
     */
    public long addNotification(int requestId, String title, String message, String timestamp) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_REQUEST_ID, requestId);
        values.put(COL_TITLE, title);
        values.put(COL_MESSAGE, message);
        values.put(COL_TIMESTAMP, timestamp);

        long id = db.insert(TABLE_NOTIFICATIONS, null, values);
        db.close();
        return id;
    }

    /**
     * Get unread notification count
     */
    public int getUnreadNotificationCount() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_NOTIFICATIONS,
                new String[]{COL_ID},
                COL_IS_READ + "=0",
                null, null, null, null);

        int count = cursor.getCount();
        cursor.close();
        db.close();
        return count;
    }
}