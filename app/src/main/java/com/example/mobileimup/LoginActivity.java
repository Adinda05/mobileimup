package com.example.mobileimup;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.content.Intent;
import android.widget.ImageView;
import android.widget.TextView;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        ImageView backLogin = findViewById(R.id.backLogin);
        TextView signupHere = findViewById(R.id.signupHere);
        Button btnLoginNow = findViewById(R.id.btnLoginNow);

        backLogin.setOnClickListener(v -> finish());

        signupHere.setOnClickListener(v -> {
            startActivity(new Intent(LoginActivity.this, SignUpActivity.class));
        });

        btnLoginNow.setOnClickListener(v -> {
            startActivity(new Intent(LoginActivity.this, HomeActivity.class));
        });
    }
}
