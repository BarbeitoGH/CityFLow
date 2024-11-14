package com.example.cityflow.Control;

import java.util.ArrayList;
import com.example.cityflow.Modelo.*;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Vector;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;


public class GsonController {


    public Vector<Usuario> desserializarJsonAArrayUsuario() {  // leer info de fichero y lo convierte en vector
        Vector<Usuario> listaUsuarios = new Vector<Usuario>();

        try (Reader reader = new FileReader("Usuarios.json")) {
            Gson gson = new Gson();
            Type tipoListaEmpleados = new TypeToken<Vector<Usuario>>(){}.getType();
            listaUsuarios = gson.fromJson(reader, tipoListaEmpleados);
        } catch (IOException e) {
            e.printStackTrace();
        }

        return listaUsuarios;
    }

    public Vector<Conductor> desserializarJsonAArrayConductor() {  // leer info de fichero y lo convierte en vector
        Vector<Conductor> listaConductores = new Vector<Conductor>();

        try (Reader reader = new FileReader("Conductores.json")) {
            Gson gson = new Gson();
            Type tipoListaEmpleados = new TypeToken<Vector<Conductor>>(){}.getType();
            listaConductores = gson.fromJson(reader, tipoListaEmpleados);
        } catch (IOException e) {
            e.printStackTrace();
        }

        return listaConductores;
    }

    public Vector<Gestor> desserializarJsonAArrayConductorGestor() {  // leer info de fichero y lo convierte en vector
        Vector<Gestor> listaGestores = new Vector<Gestor>();

        try (Reader reader = new FileReader("Gestores.json")) {
            Gson gson = new Gson();
            Type tipoListaEmpleados = new TypeToken<Vector<Gestor>>(){}.getType();
            listaGestores = gson.fromJson(reader, tipoListaEmpleados);
        } catch (IOException e) {
            e.printStackTrace();
        }

        return listaGestores;
    }

    public Vector<UsuarioGlobal> desserializarJsonAArrayUsuarioGlobales() {  // leer info de fichero y lo convierte en vector
        Vector<UsuarioGlobal> listaUsuariosGlobales = new Vector<UsuarioGlobal>();

        try (Reader reader = new FileReader("UsuariosGlobales.json")) {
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