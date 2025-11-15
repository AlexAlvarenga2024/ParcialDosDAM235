package sv.edu.ues.dam135.parcialdosdam235;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // Esperar 3 segundos antes de ir al MainActivity (o LoginActivity)
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
            @Override
            public void run() {
                // Cambia MainActivity por la próxima pantalla (LoginActivity cuando la crees)
                Intent intent = new Intent(SplashActivity.this, MainActivity.class);
                startActivity(intent);
                finish(); // Cierra el splash para que no vuelva atrás
            }
        }, 3000); // 3000 milisegundos = 3 segundos
    }
}
