package com.example.cityflow.Control;


import com.example.cityflow.Modelo.UsuarioGlobal;

import com.sothawo.mapjfx.Coordinate;
import com.sothawo.mapjfx.MapType;
import com.sothawo.mapjfx.MapView;
import javafx.event.ActionEvent;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Modality;
import javafx.stage.Stage;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;



import java.net.URL;
import java.util.ResourceBundle;

public class ConductorController {

    @FXML
    private Button incidenciaBtn;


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

    private Button verubibtn;
    private UsuarioGlobal a;

    public void setUsuarioGlobal(UsuarioGlobal b) {
        a = b;
    }
    @FXML
    void initialize(){

        if (a != null) {
            lbl1.setText("Bienvenido " + a.getUsuario());
        }
    }
    @FXML
    public void initialize(URL url, ResourceBundle resourceBundle) {
        // Inicializar MapView
        mapa.initialize();

        // Establecer el tipo de mapa (OpenStreetMap en este caso)
        mapa.setMapType(MapType.OSM);

        // Centrar el mapa en Madrid
        Coordinate madrid = new Coordinate(40.4168, -3.7038);
        mapa.setCenter(madrid);

        // Establecer un nivel de zoom
        mapa.setZoom(12);

        // Si tienes más inicializaciones de la clase, añádelas aquí
        if (a != null) {
            lbl1.setText("Bienvenido " + a.getUsuario());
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


}