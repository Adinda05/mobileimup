package com.example.mobileimup;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;

public class HomeActivity extends AppCompatActivity {

    LinearLayout btnPickup, btnCaraDaurUlang, btnTempatSampah;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Hubungkan dengan view di XML
        btnPickup = findViewById(R.id.btnPickup);
        btnCaraDaurUlang = findViewById(R.id.btnCaraDaurUlang);
        btnTempatSampah = findViewById(R.id.btnTempatSampah);

        // 1. Penjemputan Sampah
        btnPickup.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, PickupActivity.class);
            startActivity(intent);
        });

        // 2. Cara Daur Ulang
        btnCaraDaurUlang.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, RecyclingActivity.class);
            startActivity(intent);
        });

        // 3. Tempat Pembuangan Sampah (Maps)
        btnTempatSampah.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, DisposalActivity.class);
            startActivity(intent);
        });
    }
}
