package com.example.cityflow.Modelo;

import com.example.cityflow.Control.*;
import com.example.cityflow.HelloApplication;

import java.util.Vector;

public class Conductor {

    private HelloApplication h;
    private String nombre;
    private String contraseña;
    private String correo;
    private int id;
    private int ruta;


    public Conductor(String nombre, String contraseña, String correo, int id, int ruta) {
        this.nombre = nombre;
        this.contraseña=contraseña;
        this.correo=correo;
        this.id = id;
        this.ruta=ruta;
        h.getListaConductores().add(this);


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
    public int getRuta() {
        return ruta;
    }

    public void setRuta(int ruta) {
        this.ruta = ruta;
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
