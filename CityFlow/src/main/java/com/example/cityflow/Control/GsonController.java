package com.example.cityflow.Control;

import com.example.cityflow.Estructuras.ListaEnlazada;
import com.example.cityflow.HelloApplication;
import com.example.cityflow.Modelo.*;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.ArrayList;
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

    public Vector<Incidencia> desserializarJsonAArrayIncidencia() {  // leer info de fichero y lo convierte en vector
        Vector<Incidencia> listaIncidencias = h.getListaIncidencias();

        try (Reader reader = new FileReader("FicherosDatos/Incidencias.json")) {
            Gson gson = new Gson();
            Type tipoListaEmpleados = new TypeToken<Vector<Incidencia>>(){}.getType();
            listaIncidencias = gson.fromJson(reader, tipoListaEmpleados);
            if (listaIncidencias == null) {
                listaIncidencias = new Vector<>(); // Inicializa una lista vacía si el archivo está vacío
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return listaIncidencias;
    }

    public ListaEnlazada<Incidencia> desserializarJsonAListaIncidencia() {
        // Crear la lista enlazada vacía
        ListaEnlazada<Incidencia> listaIncidencias = new ListaEnlazada<>();

        try (Reader reader = new FileReader("FicherosDatos/Incidencias.json")) {
            Gson gson = new Gson();
            // Indicamos que vamos a convertir a un ArrayList de Incidencia
            Type tipoListaIncidencias = new TypeToken<ArrayList<Incidencia>>(){}.getType();

            // Deserializamos el archivo JSON
            ArrayList<Incidencia> listaDesdeJson = gson.fromJson(reader, tipoListaIncidencias);

            // Si el JSON está vacío, gson.fromJson retornará null;
            // Evita NullPointerException inicializando el ArrayList si es necesario
            if (listaDesdeJson == null) {
                listaDesdeJson = new ArrayList<>();
            }

            // Pasamos todos los elementos del ArrayList a la ListaEnlazada
            for (Incidencia incidencia : listaDesdeJson) {
                listaIncidencias.insert(incidencia);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        // Retornamos nuestra lista enlazada con las incidencias
        return listaIncidencias;
    }

    public Vector<Peticion> desserializarJsonAArrayPeticiones() {  // leer info de fichero y lo convierte en vector
        Vector<Peticion> listaPeticiones = h.getListaPeticiones();

        try (Reader reader = new FileReader("FicherosDatos/Peticiones.json")) {
            Gson gson = new Gson();
            Type tipoListaEmpleados = new TypeToken<Vector<Peticion>>(){}.getType();
            listaPeticiones = gson.fromJson(reader, tipoListaEmpleados);
            if (listaPeticiones == null) {
                listaPeticiones = new Vector<>(); // Inicializa una lista vacía si el archivo está vacío
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return listaPeticiones;
    }

    public Vector<Sugerencia> desserializarJsonAArraySugerencia() {  // leer info de fichero y lo convierte en vector
        Vector<Sugerencia> listaSugerencias = h.getListaSugerencias();

        try (Reader reader = new FileReader("FicherosDatos/Sugerencias.json")) {
            Gson gson = new Gson();
            Type tipoListaUsuarios = new TypeToken<Vector<Incidencia>>(){}.getType();
            listaSugerencias = gson.fromJson(reader, tipoListaUsuarios);
            if (listaSugerencias == null) {
                listaSugerencias = new Vector<>(); // Inicializa una lista vacía si el archivo está vacío
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return listaSugerencias;
    }



    public void serializarArrayAJson(Vector<?> informacion, String fichero) {  // guardar de vector a fichero
        Gson prettyGson = new GsonBuilder().setPrettyPrinting().create();
        try(FileWriter writer = new FileWriter(fichero)){
            prettyGson.toJson(informacion, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
    public <T> void serializarListaAJson(ListaEnlazada<T> informacion, String fichero) {
        Gson prettyGson = new GsonBuilder().setPrettyPrinting().create();

        // Convertir la ListaEnlazada a ArrayList
        ArrayList<T> arrayParaSerializar = new ArrayList<>();
        for (T elemento : informacion) {
            arrayParaSerializar.add(elemento);
        }

        try (FileWriter writer = new FileWriter(fichero)) {
            // Serializar a JSON usando Gson
            prettyGson.toJson(arrayParaSerializar, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    //listas enlazadas








}