package com.example.cityflow.Modelo;

public class EstadisticasRFID {
    private String dato;
    private int id_sensor;

    public EstadisticasRFID(String dato, int id_sensor) {
        this.dato = dato;
        this.id_sensor = id_sensor;

    }
    public int getIdSensor() {
        return id_sensor;
    }

    public String getDato() {
        return dato;
    }
}
