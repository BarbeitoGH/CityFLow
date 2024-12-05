package com.example.cityflow.Modelo;

public class Peticion {
    private String lugar;
    private String motivo;

    public Peticion (String lugar,String motivo){
        this.lugar=lugar;
        this.motivo=motivo;
    }

    public String getLugar(){
        return this.lugar;
    }

    public String getMotivo(){
        return this.motivo;
    }
}
