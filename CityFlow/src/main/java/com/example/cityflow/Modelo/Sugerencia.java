package com.example.cityflow.Modelo;

public class Sugerencia {
    private String asunto;
    private String descripcion;

    public Sugerencia (String asunto, String descripcion){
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

