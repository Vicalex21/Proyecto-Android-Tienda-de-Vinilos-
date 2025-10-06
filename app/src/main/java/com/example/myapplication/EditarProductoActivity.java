package com.example.myapplication;

import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class EditarProductoActivity extends AppCompatActivity {

    private Uri imageUri;
    private ImageView preview;
    private int posicion;
    private Producto producto;

    private final ActivityResultLauncher<android.content.Intent> imagePickerLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if(result.getResultCode() == RESULT_OK && result.getData() != null){
                    imageUri = result.getData().getData();
                    final int takeFlags = result.getData().getFlags() &
                            (android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION | android.content.Intent.FLAG_GRANT_WRITE_URI_PERMISSION);
                    getContentResolver().takePersistableUriPermission(imageUri, takeFlags);
                    preview.setImageURI(imageUri);
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editar_producto);

        preview = findViewById(R.id.imgPreview);
        EditText etNombre = findViewById(R.id.et_Nombre);
        EditText etPrecio = findViewById(R.id.et_Precio);
        EditText etCantidad = findViewById(R.id.et_Cantidad);

        // Obtener posición del producto
        posicion = getIntent().getIntExtra("posicion", -1);
        if(posicion != -1){
            producto = GestionProductos.getInstance().getProductos().get(posicion);
            // Cargar datos
            etNombre.setText(producto.getNombre());
            etPrecio.setText(String.valueOf(producto.getPrecio()));
            etCantidad.setText(String.valueOf(producto.getCantidad()));
            Uri uri = producto.getImagenUri();
            if(uri != null){
                preview.setImageURI(uri);
                imageUri = uri;
            }
        }

        // Seleccionar nueva imagen
        Button btnImagen = findViewById(R.id.btn_SeleccionarImagen);
        btnImagen.setOnClickListener(v -> {
            android.content.Intent intent = new android.content.Intent(android.content.Intent.ACTION_OPEN_DOCUMENT);
            intent.setType("image/*");
            intent.addFlags(android.content.Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION);
            intent.addFlags(android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION);
            imagePickerLauncher.launch(intent);
        });

        // Guardar cambios
        Button btnGuardar = findViewById(R.id.btnGuardar);
        btnGuardar.setOnClickListener(v -> {
            String nombre = etNombre.getText().toString();
            String precioStr = etPrecio.getText().toString();
            String cantidadStr = etCantidad.getText().toString();

            if(nombre.isEmpty() || precioStr.isEmpty() || cantidadStr.isEmpty() || imageUri == null){
                Toast.makeText(this, "Completa todos los campos y selecciona una imagen", Toast.LENGTH_SHORT).show();
                return;
            }

            double precio = Double.parseDouble(precioStr);
            int cantidad = Integer.parseInt(cantidadStr);

            producto.setNombre(nombre);
            producto.setPrecio(precio);
            producto.setCantidad(cantidad);
            producto.setImagenUri(imageUri);

            Toast.makeText(this, "Producto actualizado", Toast.LENGTH_SHORT).show();
            finish(); // Regresar a la lista
        });

        // Botón volver
        Button btnVolver = findViewById(R.id.btn_Volver);
        btnVolver.setOnClickListener(v -> finish());
    }
}
