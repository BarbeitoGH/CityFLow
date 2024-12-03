package com.example.cityflow.Modelo;

public class Usuario {
    private String usuario;
    private String nombre;
    private String contraseña;
    private String correo;



    public Usuario(String nombre,String usuario, String contraseña, String correo) {
        this.nombre = nombre;
        this.contraseña=contraseña;
        this.usuario=usuario;
        this.correo=correo;

    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }
    public String getCorreo() {
        return correo;
    }
    public void setCorreo(String correo) {
        this.correo = correo;
    }


}
