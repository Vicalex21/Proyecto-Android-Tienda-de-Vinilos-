package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnFormulario = findViewById(R.id.btn_Formulario);
        Button btnVerProductos = findViewById(R.id.btn_VerProductos);

        btnFormulario.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, FormularioDeEntrada.class);
            startActivity(intent);
        });

        btnVerProductos.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, VistaDeProducto.class);
            startActivity(intent);
        });
    }
}
