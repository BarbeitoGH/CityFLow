package com.example.cityflow;

import com.example.cityflow.Control.*;
import com.example.cityflow.Modelo.*;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Vector;

public class HelloApplication extends Application {


   private static Vector<UsuarioGlobal> listaUsuariosGlobales = new Vector<>();
   private static Vector<Usuario> listaUsuarios = new Vector<>();
   private static Vector<Conductor> listaConductores = new Vector<>();
   private static Vector<Gestor> listaGestores = new Vector<>();

   private static Vector<Incidencia> listaIncidencias = new Vector<>();

   private static Vector<Peticion> listaPeticiones = new Vector<>();

   private static Vector<Sugerencia> listaSugerencias = new Vector<>();

    public static Vector<UsuarioGlobal> getListaUsuariosGlobales() {
        return listaUsuariosGlobales;
    }

    public static void setListaUsuariosGlobales(Vector<UsuarioGlobal> listaUsuariosGlobales) {
        HelloApplication.listaUsuariosGlobales = listaUsuariosGlobales;
    }

    public static Vector<Usuario> getListaUsuarios() {
        return listaUsuarios;
    }

    public static void setListaUsuarios(Vector<Usuario> listaUsuarios) {
        HelloApplication.listaUsuarios = listaUsuarios;
    }

    public static Vector<Conductor> getListaConductores() {
        return listaConductores;
    }

    public static void setListaConductores(Vector<Conductor> listaConductores) {
        HelloApplication.listaConductores = listaConductores;
    }

    public static Vector<Gestor> getListaGestores() {
        return listaGestores;
    }

    public static Vector<Peticion>getListaPeticiones(){ return listaPeticiones;}


    public static void setListaGestores(Vector<Gestor> listaGestores) {
        HelloApplication.listaGestores = listaGestores;
    }

    public static Vector<Incidencia> getListaIncidencias() {
        return listaIncidencias;
    }

    public static Vector<Sugerencia> getListaSugerencias() {
        return listaSugerencias;
    }



    @Override
    public void start(Stage stage) throws IOException {
        GsonController gsonController = new GsonController();

        // Deserializamos las listas desde los archivos JSON
        setListaUsuariosGlobales(gsonController.desserializarJsonAArrayUsuarioGlobales());
        setListaUsuarios(gsonController.desserializarJsonAArrayUsuario());
        setListaConductores(gsonController.desserializarJsonAArrayConductor());
        setListaGestores(gsonController.desserializarJsonAArrayGestor());

        FXMLLoader   fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Vista/hello-view.fxml"));
        LoginController controladorLogin = new LoginController();
        fxmlLoader.setController(controladorLogin);
        Parent root = (Parent)fxmlLoader.load();
        stage.setScene(new Scene(root));
        stage.setResizable(true);
        stage.show();

    }

    public static void main(String[] args) {

        launch();
    }

}