package com.resq.app.activities;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.resq.app.R;

public class HospitalRegistrationActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hospital_registration);

        // Similar to DonorRegistrationActivity but for hospitals
        // Implementation left as exercise
        Toast.makeText(this,
                "Hospital registration - similar structure to donor registration",
                Toast.LENGTH_SHORT).show();
    }
}