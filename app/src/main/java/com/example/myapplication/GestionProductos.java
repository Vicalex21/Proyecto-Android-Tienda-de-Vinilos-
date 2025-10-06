package com.example.myapplication;

import java.util.ArrayList;
import java.util.List;

public class GestionProductos {

    private static GestionProductos instance;
    private List<Producto> productos;

    private GestionProductos() {
        productos = new ArrayList<>();
    }

    public static GestionProductos getInstance() {
        if (instance == null) {
            instance = new GestionProductos();
        }
        return instance;
    }

    public void agregarProducto(Producto p) {
        productos.add(p);
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public void limpiarProductos() {
        productos.clear();
    }
}
