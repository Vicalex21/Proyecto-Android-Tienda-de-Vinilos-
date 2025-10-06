package com.example.myapplication;

import android.net.Uri;

public class Producto {
    private String nombre;
    private int cantidad;
    private double precio;
    private String imagenUriString; // Guardar URI como String

    public Producto(String nombre, int cantidad, double precio, Uri imagenUri) {
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.precio = precio;
        this.imagenUriString = imagenUri != null ? imagenUri.toString() : null;
    }

    public Uri getImagenUri() {
        return imagenUriString != null ? Uri.parse(imagenUriString) : null;
    }

    public void setImagenUri(Uri imagenUri) {
        this.imagenUriString = imagenUri != null ? imagenUri.toString() : null;
    }

    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
}
