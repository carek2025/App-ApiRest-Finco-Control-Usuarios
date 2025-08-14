package com.example.fincologinapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    TextView welcomeText, emailText, tokenText;
    Button logoutButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        welcomeText = findViewById(R.id.welcomeText);
        emailText = findViewById(R.id.emailText);
        tokenText = findViewById(R.id.tokenText);
        logoutButton = findViewById(R.id.logoutButton);

        // Datos enviados desde el Login
        String nombre = getIntent().getStringExtra("nombre");
        String email = getIntent().getStringExtra("email");
        String token = getIntent().getStringExtra("token");

        welcomeText.setText("¡Bienvenido, " + (nombre != null ? nombre : "Usuario") + "!");
        emailText.setText(email != null ? email : "");
        tokenText.setText(token != null ? token : "");

        logoutButton.setOnClickListener(v -> {
            // Limpia sesión si guardaste token en SharedPreferences (opcional)
            // startActivity para volver al login
            Intent i = new Intent(DashboardActivity.this, LoginActivity.class);
            i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(i);
            finish();
        });
    }
}