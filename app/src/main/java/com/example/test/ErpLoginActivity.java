package com.example.test;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class ErpLoginActivity extends AppCompatActivity {

    private EditText etErpUsername, etErpPassword;
    private Button btnErpLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_erp_login);

        etErpUsername = findViewById(R.id.et_erp_username);
        etErpPassword = findViewById(R.id.et_erp_password);
        btnErpLogin = findViewById(R.id.btn_erp_login);

        btnErpLogin.setOnClickListener(v -> {
            String username = etErpUsername.getText().toString().trim();
            String password = etErpPassword.getText().toString().trim();
            // Implement the logic to fetch attendance using these credentials
        });
    }
}