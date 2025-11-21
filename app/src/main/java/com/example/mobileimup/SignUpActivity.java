package com.example.mobileimup;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.content.Intent;
import android.widget.TextView;
import android.widget.Toast;

public class SignUpActivity extends AppCompatActivity {

    EditText emailInput, passwordInput, confirmPasswordInput;
    Button btnSignup;
    ImageView backBtn;
    TextView loginHere;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);

        // Initialize layout components
        backBtn = findViewById(R.id.backBtn);
        emailInput = findViewById(R.id.emailInput);
        passwordInput = findViewById(R.id.passwordInput);
        confirmPasswordInput = findViewById(R.id.confirmPasswordInput);
        btnSignup = findViewById(R.id.btnSignup);
        loginHere = findViewById(R.id.loginHere);

        // Back button (finish activity)
        backBtn.setOnClickListener(v -> finish());

        // Redirect to Login
        loginHere.setOnClickListener(v -> {
            Intent intent = new Intent(SignUpActivity.this, LoginActivity.class);
            startActivity(intent);
        });

        // Sign Up button clicked
        btnSignup.setOnClickListener(v -> {
            String email = emailInput.getText().toString().trim();
            String pass = passwordInput.getText().toString().trim();
            String confirmPass = confirmPasswordInput.getText().toString().trim();

            // Simple validation
            if (email.isEmpty() || pass.isEmpty() || confirmPass.isEmpty()) {
                Toast.makeText(SignUpActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!pass.equals(confirmPass)) {
                Toast.makeText(SignUpActivity.this, "Passwords do not match", Toast.LENGTH_SHORT).show();
                return;
            }

            // Action after successful signup (go to HomeActivity)
            Intent intent = new Intent(SignUpActivity.this, HomeActivity.class);
            startActivity(intent);
            Toast.makeText(SignUpActivity.this, "Account Created!", Toast.LENGTH_SHORT).show();
        });
    }
}
