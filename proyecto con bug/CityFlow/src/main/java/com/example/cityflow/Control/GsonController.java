package com.example.cityflow.Control;

import com.example.cityflow.Modelo.*;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.Vector;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

public class GsonController {

    public static Vector<UsuarioGlobal> listaUsuariosGlobales = new Vector<>();
    public static Vector<Usuario> listaUsuarios = new Vector<>();
    public static Vector<Conductor> listaConductores = new Vector<>();
    public static Vector<Gestor> listaGestores = new Vector<>();

    public static Vector<UsuarioGlobal> getListaUsuariosGlobales() {
        return listaUsuariosGlobales;
    }

    public static void setListaUsuariosGlobales(Vector<UsuarioGlobal> listaUsuariosGlobales) {
        listaUsuariosGlobales = listaUsuariosGlobales;
    }

    public static Vector<Usuario> getListaUsuarios() {
        return listaUsuarios;
    }

    public static void setListaUsuarios(Vector<Usuario> listaUsuarios) {
        listaUsuarios = listaUsuarios;
    }

    public static Vector<Conductor> getListaConductores() {
        return listaConductores;
    }

    public static void setListaConductores(Vector<Conductor> listaConductores) {
        listaConductores = listaConductores;
    }

    public static Vector<Gestor> getListaGestores() {
        return listaGestores;
    }

    public static void setListaGestores(Vector<Gestor> listaGestores) {
        listaGestores = listaGestores;
    }

    public Vector<Usuario> desserializarJsonAArrayUsuario() {  // leer info de fichero y lo convierte en vector
        Vector<Usuario> listaUsuarios = getListaUsuarios();

        try (Reader reader = new FileReader("FicherosDatos/Usuarios.json")) {
            Gson gson = new Gson();
            Type tipoListaEmpleados = new TypeToken<Vector<Usuario>>(){}.getType();
            listaUsuarios = gson.fromJson(reader, tipoListaEmpleados);
        } catch (IOException e) {
            e.printStackTrace();
        }

        return listaUsuarios;
    }

    public Vector<Conductor> desserializarJsonAArrayConductor() {  // leer info de fichero y lo convierte en vector
        Vector<Conductor> listaConductores = getListaConductores();

        try (Reader reader = new FileReader("FicherosDatos/Conductores.json")) {
            Gson gson = new Gson();
            Type tipoListaEmpleados = new TypeToken<Vector<Conductor>>(){}.getType();
            listaConductores = gson.fromJson(reader, tipoListaEmpleados);
        } catch (IOException e) {
            e.printStackTrace();
        }

        return listaConductores;
    }

    public Vector<Gestor> desserializarJsonAArrayConductorGestor() {  // leer info de fichero y lo convierte en vector
        Vector<Gestor> listaGestores = getListaGestores();

        try (Reader reader = new FileReader("FicherosDatos/Gestores.json")) {
            Gson gson = new Gson();
            Type tipoListaEmpleados = new TypeToken<Vector<Gestor>>(){}.getType();
            listaGestores = gson.fromJson(reader, tipoListaEmpleados);
        } catch (IOException e) {
            e.printStackTrace();
        }

        return listaGestores;
    }

    public Vector<UsuarioGlobal> desserializarJsonAArrayUsuarioGlobales() {  // leer info de fichero y lo convierte en vector
        Vector<UsuarioGlobal> listaUsuariosGlobales = getListaUsuariosGlobales();

        try (Reader reader = new FileReader("FicherosDatos/UsuariosGlobales.json")) {
            Gson gson = new Gson();
            Type tipoListaEmpleados = new TypeToken<Vector<UsuarioGlobal>>(){}.getType();
            listaUsuariosGlobales = gson.fromJson(reader, tipoListaEmpleados);
        } catch (IOException e) {
            e.printStackTrace();
        }

        return listaUsuariosGlobales;
    }

    public void serializarArrayAJson(Vector<?> informacion, String fichero) {  // guardar de vector a fichero
        Gson prettyGson = new GsonBuilder().setPrettyPrinting().create();
        try(FileWriter writer = new FileWriter(fichero)){
            prettyGson.toJson(informacion, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }

    }


}