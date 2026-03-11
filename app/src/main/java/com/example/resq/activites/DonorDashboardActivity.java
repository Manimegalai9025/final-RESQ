package com.example.resq.activities;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.resq.R;
import com.example.resq.database.UserSession;
import com.example.resq.model.ApiResponse;
import com.example.resq.network.RetrofitClient;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DonorDashboardActivity extends AppCompatActivity {

    private TextView tvDonorName, tvBloodGroup, tvEligibilityBadge, tvEmptyState;
    private ImageButton btnNotifications, btnLogout;
    private RecyclerView rvRequests;

    private UserSession session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_donor_dashboard);

        session = new UserSession(this);

        initializeViews();
        loadDonorProfile();
        loadBloodRequests();

        // Logout button
        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                session.logoutUser();
                Intent intent = new Intent(DonorDashboardActivity.this, LoginActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            }
        });

        // Notifications button
        btnNotifications.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(DonorDashboardActivity.this,
                        "Notifications feature coming soon!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void initializeViews() {
        tvDonorName = findViewById(R.id.tvDonorName);
        tvBloodGroup = findViewById(R.id.tvBloodGroup);
        tvEligibilityBadge = findViewById(R.id.tvEligibilityBadge);
        tvEmptyState = findViewById(R.id.tvEmptyState);
        btnNotifications = findViewById(R.id.btnNotifications);
        btnLogout = findViewById(R.id.btnLogout);
        rvRequests = findViewById(R.id.rvRequests);

        rvRequests.setLayoutManager(new LinearLayoutManager(this));
    }

    private void loadDonorProfile() {
        // For demo, set static values
        // In production, load from local database or API
        tvDonorName.setText("Donor Profile");
        tvBloodGroup.setText("O+");
        tvEligibilityBadge.setText("✓ ELIGIBLE TO DONATE");
        tvEligibilityBadge.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
    }

    private void loadBloodRequests() {
        Call<ApiResponse> call = RetrofitClient.getInstance()
                .getApiService()
                .getBloodRequests();

        call.enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    // TODO: Parse requests and update RecyclerView
                    // For now, show empty state
                    tvEmptyState.setVisibility(View.VISIBLE);
                    tvEmptyState.setText("No emergency requests at the moment");
                }
            }

            @Override
            public void onFailure(Call<ApiResponse> call, Throwable t) {
                Toast.makeText(DonorDashboardActivity.this,
                        "Failed to load requests", Toast.LENGTH_SHORT).show();
            }
        });
    }
}

