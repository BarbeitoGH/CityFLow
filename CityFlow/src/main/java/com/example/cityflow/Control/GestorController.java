package com.example.cityflow.Control;

import com.example.cityflow.Estructuras.ListaEnlazada;
import com.example.cityflow.HelloApplication;
import com.example.cityflow.Modelo.ConexionBBDD;
import com.example.cityflow.Modelo.UsuarioGlobal;
import com.jfoenix.controls.JFXHamburger;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.FileWriter;
import java.io.IOException;

public class GestorController {

    @FXML
    private Label bienvenidolbl;

    @FXML
    private Button estadisticasbutton;

    @FXML
    private Button estadobutton;

    @FXML
    private JFXHamburger hamburguer;

    @FXML
    private Button ubibutton;
    @FXML
    private Button solicitudes;

    @FXML
    private Button solicitudesSoporte;

    private UsuarioGlobal a;
    private ConexionBBDD base;

    public void setUsuarioGlobal(UsuarioGlobal b,ConexionBBDD base) {
        a = b;
        this.base= base;
    }
    @FXML
    void initialize(){
        System.out.println(a.getNombre());
        if (a != null) {
            bienvenidolbl.setText("Bienvenido " + a.getUsuario());
        }
    }
    @FXML
    void verUbi(ActionEvent event) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(com.example.cityflow.HelloApplication.class.getResource("Vista/usuario-verruta-view.fxml"));
            UsuarioVerRutaController usuarioVerRutaControlador = new UsuarioVerRutaController();
            fxmlLoader.setController(usuarioVerRutaControlador);
            Parent root = (Parent)fxmlLoader.load();
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            // opcion 1: abro nueva ventana sin cerrar la actual
            stage.initModality(Modality.WINDOW_MODAL);
            stage.initOwner(((Node)event.getSource()).getScene().getWindow());

            stage.show();

        } catch (Exception var6) {
            System.out.print(var6);
        }
    }
    @FXML
    void regresar(MouseEvent event) {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Vista/ver-perfil.fxml"));
        VerPerfilController controladorLogin = new VerPerfilController();
        controladorLogin.setUsuarioGlobal(this.a,base);
        fxmlLoader.setController(controladorLogin);
        Parent root = null;
        try {
            root = fxmlLoader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        Stage stage = new Stage();
        stage.setScene(new Scene(root));
        stage.show();

        // Cierra la ventana actual
        Stage ventanaActual = (Stage) ((Node) event.getSource()).getScene().getWindow();
        ventanaActual.close();
    }
    @FXML
    void aforoUbi(ActionEvent event) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(com.example.cityflow.HelloApplication.class.getResource("Vista/usuario-verUbi.fxml"));
            UserAforoUbi usuarioVerUbi = new UserAforoUbi();
            fxmlLoader.setController(usuarioVerUbi);
            Parent root = (Parent)fxmlLoader.load();
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            // opcion 1: abro nueva ventana sin cerrar la actual
            stage.initModality(Modality.WINDOW_MODAL);
            stage.initOwner(((Node)event.getSource()).getScene().getWindow());

            stage.show();

        } catch (Exception var6) {
            System.out.print(var6);
        }
    }
    @FXML
    void abrirChat(ActionEvent event) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(com.example.cityflow.HelloApplication.class.getResource("Vista/chatGestor.fxml"));
            ChatGestor usuarioVerUbi = new ChatGestor();
            fxmlLoader.setController(usuarioVerUbi);
            Parent root = (Parent)fxmlLoader.load();
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            // opcion 1: abro nueva ventana sin cerrar la actual
            stage.initModality(Modality.WINDOW_MODAL);
            stage.initOwner(((Node)event.getSource()).getScene().getWindow());

            stage.show();

        } catch (Exception var6) {
            System.out.print(var6);
        }
    }
    @FXML
    void estadisticas(ActionEvent event) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(com.example.cityflow.HelloApplication.class.getResource("Vista/gestor-estadisticas.fxml"));
            EstadisticasController estadisticas = new EstadisticasController();
            fxmlLoader.setController(estadisticas);
            Parent root = (Parent)fxmlLoader.load();
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            // opcion 1: abro nueva ventana sin cerrar la actual
            stage.initModality(Modality.WINDOW_MODAL);
            stage.initOwner(((Node)event.getSource()).getScene().getWindow());

            stage.show();

        } catch (Exception var6) {
            System.out.print(var6);
        }
    }
    @FXML
    void solicitudes(ActionEvent event) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Vista/verSolicitudes.fxml"));
            // Instancia el controlador y lo asigna al FXMLLoader
            VerSolicitudesController controller = new VerSolicitudesController();
            fxmlLoader.setController(controller);
            Parent root = fxmlLoader.load();

            // Primero, se inyecta la información necesaria
            controller.setUsuarioGlobal(a, base);
            // Ahora que ya se ha establecido 'base', se pueden cargar los datos
            controller.cargarTablas();

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.initModality(Modality.WINDOW_MODAL);
            stage.initOwner(((Node) event.getSource()).getScene().getWindow());
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void soporte(ActionEvent event) {
        try {
            // Cargar el archivo FXML para la ventana de gestión de soporte
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/com/example/cityflow/Vista/vistaChatSoportedeSoporte.fxml"));
            ChatSoporteGestorController controller = new ChatSoporteGestorController();
            fxmlLoader.setController(controller);
            // Cargar la vista (el controlador se configura automáticamente desde fx:controller)
            Parent root = fxmlLoader.load();
            controller.setDatos(a, base);

            // Crear una nueva ventana para el chat del gestor
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.initModality(Modality.WINDOW_MODAL);
            stage.initOwner(((Node) event.getSource()).getScene().getWindow());
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }










}