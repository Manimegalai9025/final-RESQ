package com.example.resq.activities;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.resq.AppCompatActivity;
import androidx.core.resq.ActivityCompat;
import com.google.android.gms.location.*;
import com.google.gson.JsonObject;
import com.example.resq.R;
import com.example.resq.model.ApiResponse;
import com.example.resq.network.RetrofitClient;
import com.example.resq.utils.Constants;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * RESQ - Donor Registration Activity
 * Collects donor information and checks eligibility
 */
public class DonorRegistrationActivity extends AppCompatActivity {

    // UI Elements
    private EditText etName, etEmail, etPassword, etAge, etWeight, etPhone;
    private EditText etHemoglobin, etSystolicBP, etDiastolicBP, etLastDonation;
    private Spinner spinnerGender, spinnerBloodGroup;
    private CheckBox cbHasIllness;
    private Button btnRegister;
    private ProgressBar progressBar;
    private TextView tvLocation;

    // Location
    private FusedLocationProviderClient fusedLocationClient;
    private double latitude = 0.0;
    private double longitude = 0.0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_donor_registration);

        initializeViews();
        setupSpinners();
        setupLocation();

        // Register button click
        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                attemptRegistration();
            }
        });
    }

    /**
     * Initialize all views
     */
    private void initializeViews() {
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etAge = findViewById(R.id.etAge);
        etWeight = findViewById(R.id.etWeight);
        etPhone = findViewById(R.id.etPhone);
        etHemoglobin = findViewById(R.id.etHemoglobin);
        etSystolicBP = findViewById(R.id.etSystolicBP);
        etDiastolicBP = findViewById(R.id.etDiastolicBP);
        etLastDonation = findViewById(R.id.etLastDonation);

        spinnerGender = findViewById(R.id.spinnerGender);
        spinnerBloodGroup = findViewById(R.id.spinnerBloodGroup);

        cbHasIllness = findViewById(R.id.cbHasIllness);
        btnRegister = findViewById(R.id.btnRegister);
        progressBar = findViewById(R.id.progressBar);
        tvLocation = findViewById(R.id.tvLocation);
    }

    /**
     * Setup spinners
     */
    private void setupSpinners() {
        // Gender spinner
        String[] genders = {"Male", "Female"};
        ArrayAdapter<String> genderAdapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, genders);
        genderAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerGender.setAdapter(genderAdapter);

        // Blood group spinner
        ArrayAdapter<String> bloodGroupAdapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, Constants.BLOOD_GROUPS);
        bloodGroupAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerBloodGroup.setAdapter(bloodGroupAdapter);
    }

    /**
     * Setup location services
     */
    private void setupLocation() {
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);
        getCurrentLocation();
    }

    /**
     * Get current location
     */
    private void getCurrentLocation() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                    Constants.REQUEST_LOCATION_PERMISSION);
            return;
        }

        fusedLocationClient.getLastLocation()
                .addOnSuccessListener(this, location -> {
                    if (location != null) {
                        latitude = location.getLatitude();
                        longitude = location.getLongitude();
                        tvLocation.setText("Location: " +
                                String.format("%.4f, %.4f", latitude, longitude));
                    } else {
                        // Use default location (Chennai coordinates for demo)
                        latitude = 13.0827;
                        longitude = 80.2707;
                        tvLocation.setText("Using default location");
                    }
                });
    }

    /**
     * Attempt registration
     */
    private void attemptRegistration() {
        // Get all input values
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String ageStr = etAge.getText().toString().trim();
        String weightStr = etWeight.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String hemoglobinStr = etHemoglobin.getText().toString().trim();
        String systolicStr = etSystolicBP.getText().toString().trim();
        String diastolicStr = etDiastolicBP.getText().toString().trim();
        String lastDonationStr = etLastDonation.getText().toString().trim();

        String gender = spinnerGender.getSelectedItem().toString();
        String bloodGroup = spinnerBloodGroup.getSelectedItem().toString();
        int hasIllness = cbHasIllness.isChecked() ? 1 : 0;

        // Validation
        if (name.isEmpty()) {
            etName.setError("Name is required");
            etName.requestFocus();
            return;
        }

        if (email.isEmpty()) {
            etEmail.setError("Email is required");
            etEmail.requestFocus();
            return;
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Enter valid email");
            etEmail.requestFocus();
            return;
        }

        if (password.isEmpty() || password.length() < 6) {
            etPassword.setError("Password must be at least 6 characters");
            etPassword.requestFocus();
            return;
        }

        if (ageStr.isEmpty()) {
            etAge.setError("Age is required");
            etAge.requestFocus();
            return;
        }

        int age = Integer.parseInt(ageStr);
        if (age < Constants.MIN_AGE || age > Constants.MAX_AGE) {
            etAge.setError("Age must be between " + Constants.MIN_AGE +
                    " and " + Constants.MAX_AGE);
            etAge.requestFocus();
            return;
        }

        if (weightStr.isEmpty()) {
            etWeight.setError("Weight is required");
            etWeight.requestFocus();
            return;
        }

        double weight = Double.parseDouble(weightStr);
        if (weight < Constants.MIN_WEIGHT) {
            etWeight.setError("Weight must be at least " + Constants.MIN_WEIGHT + " kg");
            etWeight.requestFocus();
            return;
        }

        if (phone.isEmpty() || phone.length() < 10) {
            etPhone.setError("Enter valid phone number");
            etPhone.requestFocus();
            return;
        }

        if (hemoglobinStr.isEmpty()) {
            etHemoglobin.setError("Hemoglobin level is required");
            etHemoglobin.requestFocus();
            return;
        }

        if (systolicStr.isEmpty()) {
            etSystolicBP.setError("Systolic BP is required");
            etSystolicBP.requestFocus();
            return;
        }

        if (diastolicStr.isEmpty()) {
            etDiastolicBP.setError("Diastolic BP is required");
            etDiastolicBP.requestFocus();
            return;
        }

        if (lastDonationStr.isEmpty()) {
            etLastDonation.setError("Last donation period is required");
            etLastDonation.requestFocus();
            return;
        }

        // Check location
        if (latitude == 0.0 && longitude == 0.0) {
            Toast.makeText(this, "Please enable location services", Toast.LENGTH_SHORT).show();
            return;
        }

        // Parse numeric values
        double hemoglobin = Double.parseDouble(hemoglobinStr);
        int systolicBP = Integer.parseInt(systolicStr);
        int diastolicBP = Integer.parseInt(diastolicStr);
        int lastDonation = Integer.parseInt(lastDonationStr);

        // Show progress
        progressBar.setVisibility(View.VISIBLE);
        btnRegister.setEnabled(false);

        // Create JSON request
        JsonObject donorData = new JsonObject();
        donorData.addProperty("email", email);
        donorData.addProperty("password", password);
        donorData.addProperty("name", name);
        donorData.addProperty("age", age);
        donorData.addProperty("gender", gender);
        donorData.addProperty("weight", weight);
        donorData.addProperty("blood_group", bloodGroup);
        donorData.addProperty("last_donation_months", lastDonation);
        donorData.addProperty("has_illness", hasIllness);
        donorData.addProperty("hemoglobin", hemoglobin);
        donorData.addProperty("systolic_bp", systolicBP);
        donorData.addProperty("diastolic_bp", diastolicBP);
        donorData.addProperty("phone", phone);
        donorData.addProperty("latitude", latitude);
        donorData.addProperty("longitude", longitude);

        // Make API call
        Call<ApiResponse> call = RetrofitClient.getInstance()
                .getApiService()
                .registerDonor(donorData);

        call.enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                progressBar.setVisibility(View.GONE);
                btnRegister.setEnabled(true);

                if (response.isSuccessful() && response.body() != null) {
                    ApiResponse apiResponse = response.body();

                    if (apiResponse.isSuccess()) {
                        // Navigate to eligibility result screen
                        Intent intent = new Intent(DonorRegistrationActivity.this,
                                EligibilityResultActivity.class);
                        intent.putExtra("eligibility_status", apiResponse.getEligibilityStatus());
                        intent.putExtra("eligibility_code", apiResponse.getEligibilityCode());
                        intent.putExtra("confidence", apiResponse.getConfidence());
                        intent.putExtra("donor_id", apiResponse.getDonorId());
                        startActivity(intent);
                        finish();
                    } else {
                        Toast.makeText(DonorRegistrationActivity.this,
                                apiResponse.getMessage(), Toast.LENGTH_LONG).show();
                    }
                } else {
                    Toast.makeText(DonorRegistrationActivity.this,
                            "Registration failed. Please try again.",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ApiResponse> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                btnRegister.setEnabled(true);

                Toast.makeText(DonorRegistrationActivity.this,
                        "Network error: " + t.getMessage(),
                        Toast.LENGTH_LONG).show();
            }
        });
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == Constants.REQUEST_LOCATION_PERMISSION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                getCurrentLocation();
            } else {
                Toast.makeText(this, "Location permission required", Toast.LENGTH_SHORT).show();
            }
        }
    }
}