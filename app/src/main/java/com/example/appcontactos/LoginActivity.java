package com.example.appcontactos;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private EditText etEmail, etPassword;
    private CheckBox cbRecordar;

    private static final String PREFS_FILE = "preferencias_file";
    private static final String KEY_SESION_ACTIVA = "sesion_activa";
    private static final String KEY_RECORDAR = "recordar";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_PASSWORD = "password";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        SharedPreferences prefs = getSharedPreferences(PREFS_FILE, Context.MODE_PRIVATE);
        boolean sesionActiva = prefs.getBoolean(KEY_SESION_ACTIVA, false);

        if (sesionActiva) {
            navegarAMain();
            return;
        }

        setContentView(R.layout.activity_login);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        cbRecordar = findViewById(R.id.cbRecordar);
        Button btnLogin = findViewById(R.id.btnLogin);

        boolean recordar = prefs.getBoolean(KEY_RECORDAR, false);
        if (recordar) {
            String emailGuardado = prefs.getString(KEY_EMAIL, "");
            String passGuardado = prefs.getString(KEY_PASSWORD, "");
            etEmail.setText(emailGuardado);
            etPassword.setText(passGuardado);
            cbRecordar.setChecked(true);
        }

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                gestionarLogin();
            }
        });
    }

    private void gestionarLogin() {
        SharedPreferences prefs = getSharedPreferences(PREFS_FILE, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();

        if (cbRecordar.isChecked()) {
            editor.putString(KEY_EMAIL, etEmail.getText().toString());
            editor.putString(KEY_PASSWORD, etPassword.getText().toString());
            editor.putBoolean(KEY_RECORDAR, true);
        } else {
            editor.remove(KEY_EMAIL);
            editor.remove(KEY_PASSWORD);
            editor.putBoolean(KEY_RECORDAR, false);
        }

        editor.putBoolean(KEY_SESION_ACTIVA, true);
        editor.apply();

        navegarAMain();
    }

    private void navegarAMain() {
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
        finish();
    }
}
