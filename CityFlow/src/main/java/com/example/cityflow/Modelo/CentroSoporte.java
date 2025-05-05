package com.example.cityflow.Modelo;

public class CentroSoporte {
    private int idCentro;
    private String nombre;
    private String niveles;       // Puedes almacenar "L1", "L2", "L3" o combinaciones (por ejemplo: "L1,L2")
    private String localizacion;

    public CentroSoporte(int idCentro, String nombre, String niveles, String localizacion) {
        this.idCentro = idCentro;
        this.nombre = nombre;
        this.niveles = niveles;
        this.localizacion = localizacion;
    }

    // Getters y setters
    public int getIdCentro() {
        return idCentro;
    }
    public void setIdCentro(int idCentro) {
        this.idCentro = idCentro;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getNiveles() {
        return niveles;
    }
    public void setNiveles(String niveles) {
        this.niveles = niveles;
    }
    public String getLocalizacion() {
        return localizacion;
    }
    public void setLocalizacion(String localizacion) {
        this.localizacion = localizacion;
    }
}
