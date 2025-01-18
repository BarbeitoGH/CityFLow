package com.example.cityflow.Control;

public class Bus {

    private String nombre;
    private double latitude;
    private double longitude;
    private int currentPassengers;  // cuánta gente hay dentro
    private int maxCapacity;        // aforo total

    public Bus(String nombre, double latitude, double longitude, int currentPassengers, int maxCapacity) {
        this.nombre = nombre;
        this.latitude = latitude;
        this.longitude = longitude;
        this.currentPassengers = currentPassengers;
        this.maxCapacity = maxCapacity;
    }

    public String getNombre() {
        return nombre;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public int getCurrentPassengers() {
        return currentPassengers;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    // Puedes añadir setters si lo necesitas
    @Override
    public String toString() {
        // Por defecto, ChoiceBox llamará a toString() para mostrar el texto
        // Devuelve el nombre del bus o línea
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public void setCurrentPassengers(int currentPassengers) {
        this.currentPassengers = currentPassengers;
    }

    public void setMaxCapacity(int maxCapacity) {
        this.maxCapacity = maxCapacity;
    }
}