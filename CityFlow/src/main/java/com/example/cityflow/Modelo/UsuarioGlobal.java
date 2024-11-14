package com.example.cityflow.Modelo;

public class UsuarioGlobal {

    private String contraseña;
    private String correo;
    private String rol;

    public UsuarioGlobal(String contraseña, String correo, String rol) {
        this.contraseña=contraseña;
        this.correo=correo;
        this.rol=rol;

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
}
