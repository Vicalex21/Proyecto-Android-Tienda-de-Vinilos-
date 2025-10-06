package com.example.myapplication;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class FormularioDeEntrada extends AppCompatActivity {

    private Uri imageUri;
    private ImageView preview;

    private final ActivityResultLauncher<Intent> imagePickerLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    imageUri = result.getData().getData();

                    // Permisos de uri
                    final int takeFlags = result.getData().getFlags()
                            & (Intent.FLAG_GRANT_READ_URI_PERMISSION
                            | Intent.FLAG_GRANT_WRITE_URI_PERMISSION);
                    getContentResolver().takePersistableUriPermission(imageUri, takeFlags);

                    // Esti carga la imagen
                    preview.setImageURI(imageUri);
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_formulario_de_entrada);

        preview = findViewById(R.id.imgPreview);

        // Btn Seleccionar Imagen
        Button btnImagen = findViewById(R.id.btn_SeleccionarImagen);
        btnImagen.setOnClickListener(v -> abrirGaleria());

        // Btn Agregar Producto
        Button btnAgregar = findViewById(R.id.btnGuardar);
        btnAgregar.setOnClickListener(v -> agregarProducto());

        // Btn Volver
        Button btnVolver = findViewById(R.id.btn_Volver);
        btnVolver.setOnClickListener(v -> finish()); // Cierra la actividad actual
    }

    private void abrirGaleria() {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.setType("image/*");
        intent.addFlags(Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION);
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        imagePickerLauncher.launch(intent);
    }

    private void agregarProducto() {
        EditText etNombre = findViewById(R.id.et_Nombre);
        EditText etPrecio = findViewById(R.id.et_Precio);
        EditText etCantidad = findViewById(R.id.et_Cantidad);

        String nombre = etNombre.getText().toString();
        String precioStr = etPrecio.getText().toString();
        String cantidadStr = etCantidad.getText().toString();

        if(nombre.isEmpty() || precioStr.isEmpty() || cantidadStr.isEmpty() || imageUri == null) {
            Toast.makeText(this, "Completa todos los campos y selecciona una imagen", Toast.LENGTH_SHORT).show();
            return;
        }

        double precio = Double.parseDouble(precioStr);
        int cantidad = Integer.parseInt(cantidadStr);

        Producto nuevoProducto = new Producto(nombre, cantidad, precio, imageUri);
        GestionProductos.getInstance().agregarProducto(nuevoProducto);

        Toast.makeText(this, "Producto agregado correctamente", Toast.LENGTH_SHORT).show();

        // Limpia
        etNombre.setText("");
        etPrecio.setText("");
        etCantidad.setText("");
        preview.setImageURI(null);
        imageUri = null;
    }
}

