package com.example.mobileimup;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

public class PickupActivity4 extends AppCompatActivity {

    RelativeLayout dropBeratBtn;
    LinearLayout dropListBerat;

    TextView txtBerat, berat1, berat2, berat3, berat4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pickup4);

        dropBeratBtn = findViewById(R.id.dropBeratBtn);
        dropListBerat = findViewById(R.id.dropListBerat);

        txtBerat = findViewById(R.id.txtBerat);

        berat1 = findViewById(R.id.berat1);
        berat2 = findViewById(R.id.berat2);
        berat3 = findViewById(R.id.berat3);
        berat4 = findViewById(R.id.berat4);

        // --- BUKA / TUTUP DROPDOWN ---
        dropBeratBtn.setOnClickListener(v -> {
            if (dropListBerat.getVisibility() == View.VISIBLE) {
                dropListBerat.setVisibility(View.GONE);
            } else {
                dropListBerat.setVisibility(View.VISIBLE);
            }
        });

        // --- PILIHAN BERAT ---
        berat1.setOnClickListener(v -> pilihBerat("> 10 kg"));
        berat2.setOnClickListener(v -> pilihBerat("5–10 kg"));
        berat3.setOnClickListener(v -> pilihBerat("1–5 kg"));
        berat4.setOnClickListener(v -> pilihBerat("< 1 kg"));
    }

    private void pilihBerat(String value) {
        txtBerat.setText(value);
        dropListBerat.setVisibility(View.GONE);
    }
}
