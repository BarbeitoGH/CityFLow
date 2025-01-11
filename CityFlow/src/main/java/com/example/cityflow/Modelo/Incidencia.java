package com.example.cityflow.Modelo;

import com.example.cityflow.HelloApplication;

public class Incidencia {
    private String asunto;
    private String descripcion;
    private String linea;

    public Incidencia (String asunto, String descripcion,String linea){
        this.asunto=asunto;
        this.descripcion=descripcion;
        this.linea=linea;
    }


    public String getAsunto() {
        return asunto;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
