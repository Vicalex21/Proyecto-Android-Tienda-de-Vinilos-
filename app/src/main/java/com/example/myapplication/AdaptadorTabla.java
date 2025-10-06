package com.example.myapplication;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.widget.ImageView;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.widget.Toast;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class AdaptadorTabla {

    public static void llenarTabla(Context context, TableLayout tabla, List<Producto> productos) {
        tabla.removeAllViews(); // Limpiar la tabla

        // --- Encabezado ---
        TableRow header = new TableRow(context);
        header.setBackgroundColor(Color.parseColor("#992c4b"));
        String[] titulos = {"Nombre", "Cantidad", "Precio", "Imagen"};

        for (String titulo : titulos) {
            TextView tv = new TextView(context);
            tv.setText(titulo);
            tv.setTextColor(Color.WHITE);
            tv.setPadding(24, 16, 24, 16);
            tv.setTextSize(16);
            tv.setGravity(android.view.Gravity.CENTER);
            tv.setTypeface(null, android.graphics.Typeface.BOLD);
            header.addView(tv);
        }
        tabla.addView(header);

        // --- Filas de productos ---
        for (int i = 0; i < productos.size(); i++) {
            Producto p = productos.get(i);
            TableRow fila = new TableRow(context);

            // Alternar color de fondo
            fila.setBackgroundColor(i % 2 == 0 ? Color.parseColor("#444444") : Color.parseColor("#555555"));

            // Nombre
            TextView tvNombre = new TextView(context);
            tvNombre.setText(p.getNombre());
            tvNombre.setTextColor(Color.WHITE);
            tvNombre.setPadding(24, 16, 24, 16);
            tvNombre.setGravity(android.view.Gravity.CENTER);

            // Cantidad
            TextView tvCantidad = new TextView(context);
            tvCantidad.setText(String.valueOf(p.getCantidad()));
            tvCantidad.setTextColor(Color.WHITE);
            tvCantidad.setPadding(24, 16, 24, 16);
            tvCantidad.setGravity(android.view.Gravity.CENTER);

            // Precio
            TextView tvPrecio = new TextView(context);
            NumberFormat formato = NumberFormat.getInstance(new Locale("es", "CL"));
            tvPrecio.setText("$ " + formato.format(Math.round(p.getPrecio())));
            tvPrecio.setTextColor(Color.WHITE);
            tvPrecio.setPadding(24, 16, 24, 16);
            tvPrecio.setGravity(android.view.Gravity.CENTER);

            // Imagen
            ImageView img = new ImageView(context);
            Uri imgUri = p.getImagenUri();
            if (imgUri != null) img.setImageURI(imgUri);
            img.setLayoutParams(new TableRow.LayoutParams(230, 230));
            img.setScaleType(ImageView.ScaleType.CENTER_CROP);

            // Bordes redondeados para la imagen
            GradientDrawable drawable = new GradientDrawable();
            drawable.setCornerRadius(12f);
            drawable.setColor(Color.parseColor("#222222")); // Fondo oscuro
            img.setBackground(drawable);
            img.setPadding(4, 4, 4, 4);

            // Agregar celdas a la fila
            fila.addView(tvNombre);
            fila.addView(tvCantidad);
            fila.addView(tvPrecio);
            fila.addView(img);

            // --- Evento de mantener presionado para editar/eliminar ---
            final int index = i;
            fila.setOnLongClickListener(v -> {
                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                builder.setTitle("Opciones");
                builder.setItems(new CharSequence[]{"Editar", "Eliminar"}, (dialog, which) -> {
                    switch (which) {
                        case 0: // Editar
                            // Abrir EditarProductoActivity
                            Intent intent = new Intent(context, EditarProductoActivity.class);
                            intent.putExtra("posicion", index); // pasamos la posición del producto
                            context.startActivity(intent);
                            break;
                        case 1: // Eliminar
                            productos.remove(index);
                            llenarTabla(context, tabla, productos); // Refrescar tabla
                            Toast.makeText(context, "Producto eliminado", Toast.LENGTH_SHORT).show();
                            break;
                    }
                });
                builder.show();
                return true; // Evento consumido
            });

            // Agregar fila a la tabla
            tabla.addView(fila);
        }
    }
}

