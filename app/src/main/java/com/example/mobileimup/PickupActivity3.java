package com.example.mobileimup;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import java.util.ArrayList;

public class PickupActivity3 extends AppCompatActivity {

    EditText inputJenis;
    ImageView iconJenis;
    ListView listJenis;
    ArrayList<String> jenisList;
    boolean dropdownOpen = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pickup3);

        inputJenis = findViewById(R.id.inputJenis);
        iconJenis = findViewById(R.id.iconJenis);
        listJenis = findViewById(R.id.listJenis);

        // Daftar jenis sampah
        jenisList = new ArrayList<>();
        jenisList.add("Organik");
        jenisList.add("Anorganik");
        jenisList.add("B3");
        jenisList.add("Elektronik");
        jenisList.add("Campuran");

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, jenisList);

        listJenis.setAdapter(adapter);

        // Open dropdown
        inputJenis.setOnClickListener(v -> toggleDropdown());
        iconJenis.setOnClickListener(v -> toggleDropdown());

        // Select from dropdown
        listJenis.setOnItemClickListener((parent, view, position, id) -> {
            inputJenis.setText(jenisList.get(position));
            listJenis.setVisibility(View.GONE);
            dropdownOpen = false;
            iconJenis.setRotation(0);
        });
    }

    private void toggleDropdown() {
        dropdownOpen = !dropdownOpen;

        if (dropdownOpen) {
            listJenis.setVisibility(View.VISIBLE);
            iconJenis.setRotation(180);
        } else {
            listJenis.setVisibility(View.GONE);
            iconJenis.setRotation(0);
        }
    }
}
