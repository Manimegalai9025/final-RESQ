package com.example.resq.activities;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;
import com.example.resq.R;
import com.example.resq.database.UserSession;

public class MainActivity extends AppCompatActivity {

    private static final int SPLASH_DURATION = 2000; // 2 seconds

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Show splash screen then navigate
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                UserSession session = new UserSession(MainActivity.this);

                Intent intent;
                if (session.isLoggedIn()) {
                    // User already logged in, go to appropriate dashboard
                    if ("donor".equals(session.getUserType())) {
                        intent = new Intent(MainActivity.this, DonorDashboardActivity.class);
                    } else {
                        intent = new Intent(MainActivity.this, HospitalDashboardActivity.class);
                    }
                } else {
                    // Not logged in, go to login
                    intent = new Intent(MainActivity.this, LoginActivity.class);
                }

                startActivity(intent);
                finish();
            }
        }, SPLASH_DURATION);
    }
}
