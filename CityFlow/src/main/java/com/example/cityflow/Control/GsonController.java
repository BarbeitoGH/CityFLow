package com.example.cityflow.Control;

import com.example.cityflow.HelloApplication;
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


    private HelloApplication h;

    public Vector<Usuario> desserializarJsonAArrayUsuario() {  // leer info de fichero y lo convierte en vector
        Vector<Usuario> listaUsuarios = h.getListaUsuarios();

        try (Reader reader = new FileReader("FicherosDatos/Usuarios.json")) {
            Gson gson = new Gson();
            Type tipoListaEmpleados = new TypeToken<Vector<Usuario>>(){}.getType();
            listaUsuarios = gson.fromJson(reader, tipoListaEmpleados);
            if (listaUsuarios == null) {
                listaUsuarios = new Vector<>(); // Inicializa una lista vacía si el archivo está vacío
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return listaUsuarios;
    }

    public Vector<Conductor> desserializarJsonAArrayConductor() {  // leer info de fichero y lo convierte en vector
        Vector<Conductor> listaConductores = h.getListaConductores();

        try (Reader reader = new FileReader("FicherosDatos/Conductores.json")) {
            Gson gson = new Gson();
            Type tipoListaEmpleados = new TypeToken<Vector<Conductor>>(){}.getType();
            listaConductores = gson.fromJson(reader, tipoListaEmpleados);
            if (listaConductores == null) {
                listaConductores = new Vector<>(); // Inicializa una lista vacía si el archivo está vacío
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return listaConductores;
    }

    public Vector<Gestor> desserializarJsonAArrayGestor() {  // leer info de fichero y lo convierte en vector
        Vector<Gestor> listaGestores = h.getListaGestores();

        try (Reader reader = new FileReader("FicherosDatos/Gestores.json")) {
            Gson gson = new Gson();
            Type tipoListaEmpleados = new TypeToken<Vector<Gestor>>(){}.getType();
            listaGestores = gson.fromJson(reader, tipoListaEmpleados);
            if (listaGestores == null) {
                listaGestores = new Vector<>(); // Inicializa una lista vacía si el archivo está vacío
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return listaGestores;
    }

    public Vector<UsuarioGlobal> desserializarJsonAArrayUsuarioGlobales() {  // leer info de fichero y lo convierte en vector
        Vector<UsuarioGlobal> listaUsuariosGlobales = h.getListaUsuariosGlobales();

        try (Reader reader = new FileReader("FicherosDatos/UsuariosGlobales.json")) {
            Gson gson = new Gson();
            Type tipoListaEmpleados = new TypeToken<Vector<UsuarioGlobal>>(){}.getType();
            listaUsuariosGlobales = gson.fromJson(reader, tipoListaEmpleados);
            if (listaUsuariosGlobales == null) {
                listaUsuariosGlobales = new Vector<>(); // Inicializa una lista vacía si el archivo está vacío
            }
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