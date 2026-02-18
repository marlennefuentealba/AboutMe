package com.example.aboutme;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class ContactActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact);

        // Botón LinkedIn
        findViewById(R.id.btn_linkedin).setOnClickListener(v ->
                startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.linkedin.com")))
        );

        // Botón WhatsApp
        findViewById(R.id.btn_llamar).setOnClickListener(v ->
                startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/56912345678")))
        );

        // Botón Email
        findViewById(R.id.btn_email).setOnClickListener(v ->
                startActivity(new Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:marlenne@correo.com")))
        );
    }
}
