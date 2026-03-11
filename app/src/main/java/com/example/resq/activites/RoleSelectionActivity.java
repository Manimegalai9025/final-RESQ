package com.resq.app.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.resq.app.R;

public class RoleSelectionActivity extends AppCompatActivity {

    private Button btnDonor, btnHospital;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_role_selection);

        btnDonor = findViewById(R.id.btnDonor);
        btnHospital = findViewById(R.id.btnHospital);

        btnDonor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(RoleSelectionActivity.this,
                        DonorRegistrationActivity.class);
                startActivity(intent);
            }
        });

        btnHospital.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(RoleSelectionActivity.this,
                        HospitalRegistrationActivity.class);
                startActivity(intent);
            }
        });
    }
}