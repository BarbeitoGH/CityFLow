package com.example.cityflow.Control;

import java.util.Random;

public class Coordenadas {
    private static final double MIN_LAT = 40.30;
    private static final double MAX_LAT = 40.55;

    // Rango aproximado de longitudes para Madrid (por ejemplo, de -3.90 a -3.55)
    private static final double MIN_LON = -3.90;
    private static final double MAX_LON = -3.55;

    private static final Random RANDOM = new Random();

    /**
     * Retorna una latitud aleatoria dentro del rango aproximado de Madrid.
     */
    public static double getLatitudMadrid() {
        return MIN_LAT + (MAX_LAT - MIN_LAT) * RANDOM.nextDouble();
    }

    /**
     * Retorna una longitud aleatoria dentro del rango aproximado de Madrid.
     */
    public static double getLongitudMadrid() {
        return MIN_LON + (MAX_LON - MIN_LON) * RANDOM.nextDouble();
    }
}
