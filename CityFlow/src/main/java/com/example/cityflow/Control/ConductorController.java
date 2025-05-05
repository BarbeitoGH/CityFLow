package com.example.cityflow.Control;

import com.example.cityflow.HelloApplication;
import com.example.cityflow.Modelo.ConexionBBDD;
import com.example.cityflow.Modelo.UsuarioGlobal;

import com.jfoenix.controls.JFXHamburger;
import com.sothawo.mapjfx.*;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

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


    public void setUsuarioGlobal(UsuarioGlobal b,ConexionBBDD base) {
        a = b;
        this.base= base;
    }

    private List<Marker> marcadores = new ArrayList<>(); // Lista para almacenar marcadores
    private boolean marcadoresAgregados = false;
    private ConexionBBDD base;


    @FXML
    void initialize() {
        if (a != null) {
            lbl1.setText("Bienvenido, " + a.getUsuario());
        } else {
            lbl1.setText("Bienvenido, Conductor"); // Texto por defecto si no se pasa un usuario
        }

        // Inicializar MapView
        mapa.initialize(Configuration.builder().showZoomControls(true).build());

        // Establecer el tipo de mapa
        mapa.setMapType(MapType.OSM);

        // Coordenada inicial (Madrid)
        Coordinate madrid = new Coordinate(40.4168, -3.7038);
        mapa.setCenter(madrid);
        mapa.setZoom(12);

        // Escuchar cuando el mapa esté listo
        mapa.initializedProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue) {
                // Agregar marcadores si no se han agregado ya
                if (!marcadoresAgregados) {
                    agregarMarcador(40.4168, -3.7038, "Estás Aquí"); // Marcador inicial
                    agregarMarcador(40.4154, -3.7074, "Plaza Mayor");
                    agregarMarcador(40.4138, -3.6833, "Parque Retiro");
                    marcadoresAgregados = true;
                }
                // Reagregar marcadores al refrescar el mapa
                restaurarMarcadores();
            }
        });
    }

    /**
     * Agregar un marcador al mapa y guardarlo en la lista.
     */
    private void agregarMarcador(double latitud, double longitud, String nombre) {
        URL iconUrl = getClass().getResource("/Images/marker.png");
        if (iconUrl == null) {
            System.err.println("Ícono no encontrado en /Images/marker.png");
            return;
        }

        Marker marcador = new Marker(iconUrl);
        marcador.setPosition(new Coordinate(latitud, longitud));
        marcador.setVisible(true);

        // Guardar en la lista
        marcadores.add(marcador);

        // Agregar al mapa
        mapa.addMarker(marcador);
    }

    /**
     * Restaurar todos los marcadores desde la lista al mapa.
     */
    private void restaurarMarcadores() {
        for (Marker marcador : marcadores) {
            mapa.addMarker(marcador);
        }
    }
    @FXML
    void generarIncidencia(ActionEvent event) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(com.example.cityflow.HelloApplication.class.getResource("Vista/pantallaIncidencia-view.fxml"));
            IncidenciaController controladorIncidencia = new IncidenciaController();
            controladorIncidencia.setConexionBBDD(base);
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
    void abrirChat(ActionEvent event) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(com.example.cityflow.HelloApplication.class.getResource("Vista/chatbotConductor.fxml"));
            ChatConductorController usuarioVerUbi = new ChatConductorController();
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
    void pedirBus(ActionEvent event) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(com.example.cityflow.HelloApplication.class.getResource("Vista/pantallaPedirBus-view.fxml"));
            PedirBusController controladorPedirBus = new PedirBusController();
            controladorPedirBus.setUsuarioGlobal(a,base);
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
}