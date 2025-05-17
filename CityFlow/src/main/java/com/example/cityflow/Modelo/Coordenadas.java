package com.example.cityflow.Modelo;

import java.util.Random;

public class Coordenadas {

    private static final double MIN_LAT = 40.30;
    private static final double MAX_LAT = 40.55;
    private static final double MIN_LON = -3.90;
    private static final double MAX_LON = -3.55;
    private static final Random RANDOM = new Random();

    private final double latitud;
    private final double longitud;

    // Constructor para coordenadas reales
    public Coordenadas(double latitud, double longitud) {
        this.latitud = latitud;
        this.longitud = longitud;
    }
    public Coordenadas() {
        this.latitud = getLatitudMadrid();
        this.longitud = getLongitudMadrid();
    }

    // Getters
    public double getLatitud() {
        return latitud;
    }

    public double getLongitud() {
        return longitud;
    }

    // Coordenadas aleatorias (estáticas)
    public static double getLatitudMadrid() {
        return MIN_LAT + (MAX_LAT - MIN_LAT) * RANDOM.nextDouble();
    }

    public static double getLongitudMadrid() {
        return MIN_LON + (MAX_LON - MIN_LON) * RANDOM.nextDouble();
    }
}
