package com.example.mobileimup;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class PickupActivity5 extends AppCompatActivity {

    ImageView backBtn;
    TextView tibaDalamText;
    TextView tibaDalamWaktu;

    int waktu = 10; // 10 menit sesuai desain

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pickup5);

        // INIT
        backBtn = findViewById(R.id.backBtn);
        tibaDalamText = findViewById(R.id.tibaDalamTitle);
        tibaDalamWaktu = findViewById(R.id.tibaDalamWaktu);

        // BACK BUTTON
        backBtn.setOnClickListener(v -> finish());

        // ====== OPSIONAL: COUNTDOWN 10 → 0 menit ======
        startCountdown();
    }

    private void startCountdown() {
        Handler handler = new Handler();

        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                if (waktu >= 0) {
                    tibaDalamWaktu.setText(waktu + " menit");
                    waktu--;

                    handler.postDelayed(this, 60000); // tiap 1 menit
                }
            }
        }, 0);
    }
}
