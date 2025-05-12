package com.example.cityflow.Modelo;

public class EstadisticasNumericas {

    private int dato;
    private int id_sensor;

    public EstadisticasNumericas(int dato, int id_sensor) {
        this.dato = dato;
        this.id_sensor = id_sensor;

    }
    public int getIdSensor() {
        return id_sensor;
    }

    public int getDato() {
        return dato;
    }

    public String toString() {
        return "dato: " + dato +
                ", sensor con id:" + id_sensor +
                '}';
    }
}
