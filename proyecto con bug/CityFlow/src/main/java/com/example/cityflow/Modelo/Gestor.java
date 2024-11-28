package com.example.cityflow.Modelo;

public class Gestor {

    private String nombre;
    private String contraseña;
    private String correo;
    private int id;



    public Gestor(String nombre, String contraseña, String correo, int id) {
        this.nombre = nombre;
        this.contraseña=contraseña;
        this.correo=correo;
        this.id = id;

    }
    public String getNombre() {
        return nombre;
    }

    public String getContraseña() {
        return contraseña;
    }

    public String getCorreo() {
        return correo;
    }

    public int getId() {
        return id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }

    public void setId(int id) {
        this.id = id;
    }


}
