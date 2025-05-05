package com.example.cityflow.Modelo;

public class UsuarioGlobal {
    private String nombre;
    private String usuario;
    private String contraseña;
    private String correo;
    private String rol;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public UsuarioGlobal(String nombre,String usuario,String contraseña, String correo, String rol) {
        this.contraseña=contraseña;
        this.correo=correo;
        this.rol=rol;
        this.usuario=usuario;
        this.nombre=nombre;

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

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }


}
