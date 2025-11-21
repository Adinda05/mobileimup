package com.example.mobileimup;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.Toast;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        LinearLayout btnPickup = findViewById(R.id.btnPickup);

        btnPickup.setOnClickListener(v -> {
            Toast.makeText(this, "Pickup Requested!", Toast.LENGTH_SHORT).show();
        });
    }
}
