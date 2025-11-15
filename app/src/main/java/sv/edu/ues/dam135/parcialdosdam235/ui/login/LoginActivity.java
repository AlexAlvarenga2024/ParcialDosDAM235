package sv.edu.ues.dam135.parcialdosdam235.ui.login;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import sv.edu.ues.dam135.parcialdosdam235.HomeActivity;
import sv.edu.ues.dam135.parcialdosdam235.RegistroActivity;

public class LoginActivity extends AppCompatActivity {

    EditText etEmail, etPassword;
    CheckBox cbRecordar;
    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        cbRecordar = findViewById(R.id.cbRecordar);
        prefs = getSharedPreferences("MediAppPrefs", MODE_PRIVATE);

        // Si el usuario marcó "recordar", mostramos su correo
        etEmail.setText(prefs.getString("email", ""));

        findViewById(R.id.btnLogin).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                login();
            }
        });

        findViewById(R.id.tvRegistrar).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(LoginActivity.this, RegistroActivity.class));
            }
        });
    }

    private void login() {
        String email = etEmail.getText().toString().trim();
        String pass = etPassword.getText().toString().trim();

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Correo no válido");
            return;
        }

        if (pass.length() < 8) {
            etPassword.setError("Contraseña mínima de 8 caracteres");
            return;
        }

        if (cbRecordar.isChecked()) {
            prefs.edit().putString("email", email).apply();
        }

        Toast.makeText(this, "Inicio de sesión exitoso", Toast.LENGTH_SHORT).show();
        startActivity(new Intent(LoginActivity.this, HomeActivity.class));
        finish();
    }
}
