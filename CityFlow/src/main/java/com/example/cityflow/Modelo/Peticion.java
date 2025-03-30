package com.example.cityflow.Modelo;

public class Peticion {
    private int idPeticion;
    private int idUsuario;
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

    public Peticion(int idPeticion, int idUsuario, String motivo, String lugar) {
        this.idPeticion = idPeticion;
        this.idUsuario = idUsuario;
        this.motivo = motivo;
        this.lugar = lugar;
    }

    public int getIdPeticion() {
        return idPeticion;
    }

    public int getIdUsuario() {
        return idUsuario;
    }


}
