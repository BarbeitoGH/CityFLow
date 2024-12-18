package com.example.cityflow.Modelo;

public class LineaAutobus {
    private String nombre;
    private String rutaImagen;

    public LineaAutobus(String nombre, String rutaImagen) {
        this.nombre = nombre;
        this.rutaImagen = rutaImagen;
    }

    public String getNombre() {
        return nombre;
    }

    public String getRutaImagen() {
        return rutaImagen;
    }

    @Override
    public String toString() {
        return nombre; // Esto permite que se muestre el nombre en el ChoiceBox
    }
}

