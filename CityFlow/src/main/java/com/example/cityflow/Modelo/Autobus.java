package com.example.cityflow.Modelo;

public class Autobus {

    private int linea;
    private int max_asientos;
    private int current_aforo;
    private String localizacion;

    public Autobus(int linea, int max_asientos, int current_aforo, String localizacion) {
        this.linea = linea;
        this.max_asientos = max_asientos;
        this.current_aforo = current_aforo;
        this.localizacion = localizacion;

    }
}
