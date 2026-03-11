package com.resq.app.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.resq.app.R;
import com.resq.app.database.UserSession;

public class HospitalDashboardActivity extends AppCompatActivity {

    private TextView tvHospitalName;
    private Button btnPostRequest, btnLogout;
    private UserSession session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hospital_dashboard);

        session = new UserSession(this);

        tvHospitalName = findViewById(R.id.tvHospitalName);
        btnPostRequest = findViewById(R.id.btnPostRequest);
        btnLogout = findViewById(R.id.btnLogout);

        tvHospitalName.setText("Hospital Dashboard");

        btnPostRequest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(HospitalDashboardActivity.this,
                        "Post request feature - to be implemented", Toast.LENGTH_SHORT).show();
            }
        });

        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                session.logoutUser();
                Intent intent = new Intent(HospitalDashboardActivity.this, LoginActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            }
        });
    }
}
