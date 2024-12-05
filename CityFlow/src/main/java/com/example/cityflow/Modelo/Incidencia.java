package com.example.cityflow.Modelo;

import com.example.cityflow.HelloApplication;

public class Incidencia {
    private String asunto;
    private String descripcion;

    public Incidencia (String asunto, String descripcion){
        this.asunto=asunto;
        this.descripcion=descripcion;
    }


    public String getAsunto() {
        return asunto;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
