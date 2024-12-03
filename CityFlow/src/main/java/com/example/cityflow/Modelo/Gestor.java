package com.example.cityflow.Modelo;

public class Gestor {

    private String nombre;
    private String usuario;
    private String contraseña;
    private String correo;




    public Gestor(String nombre,String usuario, String contraseña, String correo) {
        this.nombre = nombre;
        this.contraseña=contraseña;
        this.correo=correo;
        this.usuario = usuario;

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



    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }




}
