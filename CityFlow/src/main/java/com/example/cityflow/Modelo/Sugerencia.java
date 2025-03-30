package com.example.cityflow.Modelo;

public class Sugerencia {
    private String asunto;
    private String descripcion;

    private int idSugerencia;
    private int idUsuario;

    public Sugerencia (String asunto, String descripcion){
        this.asunto=asunto;
        this.descripcion=descripcion;
    }


    public Sugerencia(int idSugerencia, int idUsuario, String asunto, String descripcion) {
        this.idSugerencia = idSugerencia;
        this.idUsuario = idUsuario;
        this.asunto = asunto;
        this.descripcion = descripcion;
    }


    public String getAsunto() {
        return asunto;
    }

    public String getDescripcion() {
        return descripcion;
    }
    public int getIdSugerencia() {
        return idSugerencia;
    }

    public int getIdUsuario() {
        return idUsuario;
    }
}

