package com.example.aboutme;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Android cargará automáticamente el XML normal o el de Land según la posición
        setContentView(R.layout.activity_main);

        // 1. Referencia a la imagen de perfil
        ImageView imgPerfil = findViewById(R.id.imgPerfil);

        // URL de la imagen (Asegúrate de tener conexión a internet en el emulador)
        String urlImagen = "https://images.pexels.com/photos/1036623/pexels-photo-1036623.jpeg";

        // 2. Uso de Glide para cargar y cachear la imagen (Requisito de la evaluación)
        Glide.with(this)
                .load(urlImagen)
                .placeholder(android.R.drawable.ic_menu_gallery) // Imagen mientras carga
                .error(android.R.drawable.stat_notify_error)      // Imagen si falla
                .centerCrop()
                .into(imgPerfil);

        // 3. Configurar el Intent Explícito (Punto 1 de la evaluación)
        Button btnIrAContacto = findViewById(R.id.btnIrAContacto);
        btnIrAContacto.setOnClickListener(v -> {
            // Navegación explícita a la segunda pantalla
            Intent intent = new Intent(MainActivity.this, ContactActivity.class);
            startActivity(intent);
        });
    }
}
