package com.example.cityflow.Control;

import com.example.cityflow.HelloApplication;
import com.example.cityflow.Modelo.UsuarioGlobal;

import com.jfoenix.controls.JFXHamburger;
import com.sothawo.mapjfx.*;

import java.io.IOException;
import java.net.URL;

import javafx.animation.TranslateTransition;
import javafx.event.ActionEvent;
import javafx.scene.input.MouseEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Tooltip;
import javafx.stage.Modality;
import javafx.stage.Stage;

import com.jfoenix.controls.JFXHamburger;
import com.sothawo.mapjfx.MapView;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import javafx.util.Duration;


public class ConductorController {
    @FXML
    private JFXHamburger hamburguesa;
    @FXML
    private Button incidenciaBtn;
    @FXML
    private VBox slideMenu;

    @FXML
    private MapView mapa;

    @FXML
    private Label lbl1;

    @FXML
    private Label lbl2;

    @FXML
    private Button pedirAutobusBtn;

    @FXML
    private Button verLineaBtn;

    @FXML
    private Button verubibtn;
    private UsuarioGlobal a;
    private boolean isMenuOpen = false;

    public void setUsuarioGlobal(UsuarioGlobal b) {
        a = b;
    }



    @FXML
    void initialize() {


        if (a != null) {
            lbl1.setText("Bienvenido " + a.getUsuario());
        }

        // Inicializar MapView
        mapa.initialize(Configuration.builder().showZoomControls(true).build());

        // Establecer el tipo de mapa
        mapa.setMapType(MapType.OSM);

        // Coordenada de Madrid
        Coordinate madrid = new Coordinate(40.4168, -3.7038);

        // Centrar el mapa en Madrid
        mapa.setCenter(madrid);
        mapa.setZoom(12);

        // Configurar marcadores y etiquetas después de que el mapa esté listo
        // TODO - hay veces que se refresca solo el mapa y se pierden los marcadores... es cosa de la libreria, pero se podria forzar el repintarlos en alguna otra funcion
        mapa.initializedProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue && !marcadoresAgregados) {
                // Aqui pondreis los marcadores que querais representar
                agregarMarcadores(40.4154, -3.7074, "Plaza Mayor");
                agregarMarcadores(40.4138, -3.6833, "Parque Retiro");
                marcadoresAgregados = true;  // Evita re-agregar marcadores
            }
        });
    }

    private boolean marcadoresAgregados = false;
    private void agregarMarcadores(double latitude, double longitud, String nombre) {
        // Ruta del ícono personalizado
        URL iconUrl = getClass().getResource("/Images/marker.png");
        if (iconUrl == null) {
            System.err.println("Icono no encontrado Images/marker.png");
            return;
        }

        // Crear marcador personalizado
        Marker customMarker = new Marker(iconUrl);
        customMarker.setPosition(new Coordinate(latitude, longitud));
        customMarker.setVisible(true);

        // Esto es para poner etiqueta al marcador, pero es un poco feo... lo dejo comentado y veis si os es útil y podéis personalizarlo con css
        // Agregar etiqueta al marcador
        /*MapLabel labelPlazaMayor = new MapLabel(nombre)
                .setPosition(new Coordinate(latitude, longitud))
                .setVisible(true);
        customMarker.attachLabel(labelPlazaMayor);*/

        // Agregar el marcador al mapa
        mapa.addMarker(customMarker);
    }

    @FXML
    void generarIncidencia(ActionEvent event) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(com.example.cityflow.HelloApplication.class.getResource("Vista/pantallaIncidencia-view.fxml"));
            IncidenciaController controladorIncidencia = new IncidenciaController();
            fxmlLoader.setController(controladorIncidencia);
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
    void pedirBus(ActionEvent event) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(com.example.cityflow.HelloApplication.class.getResource("Vista/pantallaPedirBus-view.fxml"));
            PedirBusController controladorPedirBus = new PedirBusController();
            fxmlLoader.setController(controladorPedirBus);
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
    void verPerfil(MouseEvent event) {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Vista/ver-perfil.fxml"));
        VerPerfilController controladorLogin = new VerPerfilController();
        controladorLogin.setUsuarioGlobal(this.a);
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
}