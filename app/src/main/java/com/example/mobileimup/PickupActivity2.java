package com.example.mobileimup;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.Manifest;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.*;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import java.io.IOException;
import java.util.Calendar;

public class Pickup2Activity extends AppCompatActivity {

    EditText inputJenis, inputBerat, inputDate, inputTime;
    LinearLayout uploadContainer;
    ImageView backBtn;

    // Untuk foto
    Uri selectedImageUri;

    // Gallery launcher
    ActivityResultLauncher<Intent> galleryLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pickup2);

        // =================== INIT VIEW ===================
        inputJenis = findViewById(R.id.inputJenis);
        inputBerat = findViewById(R.id.inputBerat);
        inputDate = findViewById(R.id.inputDate);
        inputTime = findViewById(R.id.inputTime);
        uploadContainer = findViewById(R.id.uploadContainer);
        backBtn = findViewById(R.id.backBtn);

        // =================== BACK BUTTON ===================
        backBtn.setOnClickListener(v -> finish());

        // =================== DROPDOWN JENIS SAMPAH ===================
        inputJenis.setOnClickListener(v -> showJenisPicker());

        // =================== DROPDOWN BERAT ===================
        inputBerat.setOnClickListener(v -> showBeratPicker());

        // =================== DATE PICKER ===================
        inputDate.setOnClickListener(v -> showDatePicker());

        // =================== TIME PICKER ===================
        inputTime.setOnClickListener(v -> showTimePicker());

        // =================== UPLOAD FOTO ===================
        uploadContainer.setOnClickListener(v -> chooseImage());

        // Gallery launcher
        galleryLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getData() != null) {
                        selectedImageUri = result.getData().getData();

                        // Render thumbnail ke upload container
                        ImageView img = new ImageView(this);
                        img.setImageURI(selectedImageUri);
                        img.setAdjustViewBounds(true);
                        img.setScaleType(ImageView.ScaleType.CENTER_CROP);

                        uploadContainer.removeAllViews();
                        uploadContainer.addView(img);
                    }
                }
        );
    }

    // =============================== DROPDOWN JENIS SAMPAH ===============================
    private void showJenisPicker() {
        final String[] jenis = {
                "Organik",
                "Anorganik",
                "Elektronik",
                "Kertas",
                "Plastik",
                "Kaca"
        };

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Pilih Jenis Sampah");
        builder.setItems(jenis, (dialog, which) -> inputJenis.setText(jenis[which]));
        builder.show();
    }

    // =============================== DROPDOWN BERAT ===============================
    private void showBeratPicker() {
        final String[] berat = {
                "< 1 Kg",
                "1 - 5 Kg",
                "5 - 10 Kg",
                "> 10 Kg"
        };

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Pilih Perkiraan Berat");
        builder.setItems(berat, (dialog, which) -> inputBerat.setText(berat[which]));
        builder.show();
    }

    // =============================== DATE PICKER ===============================
    private void showDatePicker() {
        Calendar c = Calendar.getInstance();

        DatePickerDialog dp = new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) ->
                        inputDate.setText(dayOfMonth + "/" + (month + 1) + "/" + year),
                c.get(Calendar.YEAR),
                c.get(Calendar.MONTH),
                c.get(Calendar.DAY_OF_MONTH)
        );

        dp.show();
    }

    // =============================== TIME PICKER ===============================
    private void showTimePicker() {
        Calendar c = Calendar.getInstance();

        TimePickerDialog tp = new TimePickerDialog(
                this,
                (view, hour, minute) ->
                        inputTime.setText(String.format("%02d:%02d", hour, minute)),
                c.get(Calendar.HOUR_OF_DAY),
                c.get(Calendar.MINUTE),
                true
        );

        tp.show();
    }

    // =============================== UPLOAD FOTO ===============================
    private void chooseImage() {
        Intent intent = new Intent(Intent.ACTION_PICK);
        intent.setType("image/*");
        galleryLauncher.launch(intent);
    }
}
