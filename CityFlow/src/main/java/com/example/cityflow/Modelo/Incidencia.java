package com.example.cityflow.Modelo;

import com.example.cityflow.HelloApplication;

public class Incidencia {
    private String asunto;
    private String descripcion;
    private String linea;
    private int idSugerencia;   // o idIncidencia, según prefieras nombrarlo
    private int idUsuario;

    public Incidencia (String asunto, String descripcion,String linea){
        this.asunto=asunto;
        this.descripcion=descripcion;
        this.linea=linea;
    }

    public Incidencia(int idSugerencia, int idUsuario, String linea, String asunto, String descripcion) {
        this.idSugerencia = idSugerencia;
        this.idUsuario = idUsuario;
        this.linea = linea;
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

    public String getLinea() {
        return linea;
    }
}
