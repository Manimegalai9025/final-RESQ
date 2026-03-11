package com.resq.app.activities;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.exampple.resq.R;
import com.example.resq.utils.Constants;
import com.example.resq.model.UserSession;

public class EligibilityResultActivity extends AppCompatActivity {

    private ImageView ivResultIcon;
    private TextView tvEligibilityStatus, tvConfidence, tvExplanation;
    private Button btnContinue;

    private String eligibilityStatus;
    private int eligibilityCode;
    private double confidence;
    private int donorId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_eligibility_result);

        // Get data from intent
        eligibilityStatus = getIntent().getStringExtra("eligibility_status");
        eligibilityCode = getIntent().getIntExtra("eligibility_code", 0);
        confidence = getIntent().getDoubleExtra("confidence", 0.0);
        donorId = getIntent().getIntExtra("donor_id", -1);

        initializeViews();
        displayResult();

        btnContinue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Save session and navigate to dashboard
                UserSession session = new UserSession(EligibilityResultActivity.this);
                session.createLoginSession(
                        Constants.USER_TYPE_DONOR,
                        getIntent().getStringExtra("email"),
                        donorId
                );

                Intent intent = new Intent(EligibilityResultActivity.this,
                        DonorDashboardActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            }
        });
    }

    private void initializeViews() {
        ivResultIcon = findViewById(R.id.ivResultIcon);
        tvEligibilityStatus = findViewById(R.id.tvEligibilityStatus);
        tvConfidence = findViewById(R.id.tvConfidence);
        tvExplanation = findViewById(R.id.tvExplanation);
        btnContinue = findViewById(R.id.btnContinue);
    }

    private void displayResult() {
        tvEligibilityStatus.setText(eligibilityStatus);
        tvConfidence.setText("Confidence: " + String.format("%.1f", confidence) + "%");

        // Set color and icon based on status
        if (eligibilityCode == Constants.ELIGIBLE) {
            tvEligibilityStatus.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
            tvExplanation.setText(
                    "✓ Congratulations! You meet all the medical criteria for blood donation.\n\n" +
                            "You will receive notifications when there are emergency requests for compatible blood groups in your area.\n\n" +
                            "Thank you for being a lifesaver!"
            );
        } else if (eligibilityCode == Constants.TEMPORARILY_NOT_ELIGIBLE) {
            tvEligibilityStatus.setTextColor(getResources().getColor(android.R.color.holo_orange_dark));
            tvExplanation.setText(
                    "⚠ You are temporarily not eligible to donate blood.\n\n" +
                            "This could be due to:\n" +
                            "• Recent donation (wait " + Constants.MIN_DONATION_GAP_MONTHS + " months)\n" +
                            "• Low hemoglobin levels\n" +
                            "• Blood pressure outside normal range\n" +
                            "• Low body weight\n\n" +
                            "Please consult with a healthcare provider and try again later."
            );
        } else {
            tvEligibilityStatus.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
            tvExplanation.setText(
                    "✗ Unfortunately, you are not eligible to donate blood at this time.\n\n" +
                            "This may be due to:\n" +
                            "• Age restrictions (must be " + Constants.MIN_AGE + "-" + Constants.MAX_AGE + ")\n" +
                            "• Chronic medical conditions\n" +
                            "• Other health concerns\n\n" +
                            "Thank you for your interest. Please consult a doctor for more information."
            );
        }
    }
}