package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TableLayout;

import androidx.appcompat.app.AppCompatActivity;

public class VistaDeProducto extends AppCompatActivity {

    private TableLayout tabla;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vista_de_producto);

        tabla = findViewById(R.id.tabla_Productos);

        actualizarTabla();

        Button btnVolver = findViewById(R.id.btn_Volver);
        btnVolver.setOnClickListener(v -> finish());
    }

    // con esti se actualiza la tabla
    private void actualizarTabla() {
        AdaptadorTabla.llenarTabla(this, tabla, GestionProductos.getInstance().getProductos());
    }

    @Override
    protected void onResume() {
        super.onResume();
        actualizarTabla();
    }
}

