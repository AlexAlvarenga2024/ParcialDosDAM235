package sv.edu.ues.dam135.parcialdosdam235;

import android.os.Bundle;
import android.util.Patterns;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.firestore.FirebaseFirestore;

public class RegistroActivity extends AppCompatActivity {

    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro);

        db = FirebaseFirestore.getInstance();

        EditText etEmail = findViewById(R.id.etEmailRegistro);
        EditText etNombre = findViewById(R.id.etNombre);
        EditText etPassword = findViewById(R.id.etPasswordRegistro);
        Button btnRegistrar = findViewById(R.id.btnRegistrar);

        btnRegistrar.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            String nombre = etNombre.getText().toString().trim();
            String pass = etPassword.getText().toString().trim();

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etEmail.setError("Correo inválido");
                return;
            }
            if (nombre.length() < 7) {
                etNombre.setError("Nombre mínimo de 7 caracteres");
                return;
            }
            if (pass.length() < 8) {
                etPassword.setError("Contraseña mínima de 8 caracteres");
                return;
            }

            Paciente paciente = new Paciente(email, nombre, pass);

            db.collection("pacientes").document(email).set(paciente)
                    .addOnSuccessListener(aVoid ->
                            Toast.makeText(this, "Paciente registrado", Toast.LENGTH_SHORT).show())
                    .addOnFailureListener(e ->
                            Toast.makeText(this, "Error al registrar", Toast.LENGTH_SHORT).show());

            finish();
        });
    }
}
