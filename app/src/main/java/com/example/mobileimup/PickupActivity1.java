package com.example.mobileimup;

import androidx.appcompat.app.AppCompatActivity;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Toast;

public class PickupActivity extends AppCompatActivity {

    EditText inputName, inputPhone, inputAddress, inputDetail;
    EditText inputJenis, inputBerat;
    RelativeLayout dropJenis, dropBerat;
    ImageView backBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pickup);

        // ----------------------------
        // CONNECT XML TO JAVA
        // ----------------------------
        backBtn = findViewById(R.id.backBtn);

        inputName = findViewById(R.id.inputName);
        inputPhone = findViewById(R.id.inputPhone);
        inputAddress = findViewById(R.id.inputAddress);
        inputDetail = findViewById(R.id.inputDetail);

        inputJenis = findViewById(R.id.inputJenis);
        inputBerat = findViewById(R.id.inputBerat);

        dropJenis = findViewById(R.id.dropJenisContainer);
        dropBerat = findViewById(R.id.dropBeratContainer);


        // ----------------------------
        // BACK BUTTON / KEMBALI
        // ----------------------------
        backBtn.setOnClickListener(v -> finish());


        // ----------------------------
        // DROPDOWN JENIS SAMPAH
        // ----------------------------
        dropJenis.setOnClickListener(v -> showJenisDialog());

        // ----------------------------
        // DROPDOWN PERKIRAAN BERAT
        // ----------------------------
        dropBerat.setOnClickListener(v -> showBeratDialog());

    }


    // ====================================================
    // DIALOG PILIHAN JENIS SAMPAH
    // ====================================================
    private void showJenisDialog() {
        final String[] jenisList = {
                "Plastik",
                "Kertas",
                "Botol Kaca",
                "Organik",
                "Elektronik",
                "Campuran"
        };

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Pilih Jenis Sampah");
        builder.setItems(jenisList, (dialog, which) -> {
            inputJenis.setText(jenisList[which]);
        });

        builder.show();
    }


    // ====================================================
    // DIALOG PERKIRAAN BERAT
    // ====================================================
    private void showBeratDialog() {
        final String[] beratList = {
                "< 1 kg",
                "1 - 3 kg",
                "3 - 5 kg",
                "5 - 10 kg",
                "> 10 kg"
        };

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Perkiraan Berat");
        builder.setItems(beratList, (dialog, which) -> {
            inputBerat.setText(beratList[which]);
        });

        builder.show();
    }


    // ====================================================
    // EXAMPLE: SUBMIT / KIRIM DATA (Opsional)
    // ====================================================
    private void submitPickupForm() {

        String nama = inputName.getText().toString().trim();
        String phone = inputPhone.getText().toString().trim();
        String alamat = inputAddress.getText().toString().trim();
        String detail = inputDetail.getText().toString().trim();
        String jenis = inputJenis.getText().toString().trim();
        String berat = inputBerat.getText().toString().trim();

        if (nama.isEmpty() || phone.isEmpty() || alamat.isEmpty()
                || jenis.isEmpty() || berat.isEmpty()) {
            Toast.makeText(this, "Semua data harus diisi!", Toast.LENGTH_SHORT).show();
            return;
        }

        Toast.makeText(this, "Form berhasil dikirim!", Toast.LENGTH_SHORT).show();

        // TODO:
        // Kirim ke Firebase / API Anda di sini
    }
}
