package com.example.cityflow.Control;

import com.example.cityflow.Modelo.Usuario;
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
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;

public class UserController {

    @FXML
    private Label lbl1;

    @FXML
    private JFXHamburger hamburger;
    @FXML
    private Label lbl2;

    @FXML
    private Button verestadobutt;

    @FXML
    private Button verlinbtn;

    @FXML
    private Button verrutabtn;

    @FXML
    private Button verubibtn;

    private UsuarioGlobal a;

    public void setUsuarioGlobal(UsuarioGlobal b) {
        a = b;
    }
    @FXML
    void initialize(){
        System.out.println(a.getNombre());
        if (a != null) {
            lbl1.setText("Bienvenido " + a.getUsuario());
        }
    }
    @FXML
    void verRuta(ActionEvent event) {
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
    void sugerir(ActionEvent event) {
        try{

        FXMLLoader fxmlLoader = new FXMLLoader(com.example.cityflow.HelloApplication.class.getResource("Vista/pantallaSugerencia-view.fxml"));
        SugerenciaController controlador = new SugerenciaController();
        fxmlLoader.setController(controlador);
        Parent root = (Parent)fxmlLoader.load();
        Stage stage = new Stage();
        stage.setScene(new Scene(root));
        // opcion 1: abro nueva ventana sin cerrar la actual
        stage.initModality(Modality.WINDOW_MODAL);
        stage.initOwner(((Node)event.getSource()).getScene().getWindow());

        stage.show();

    }catch (Exception var6) {
        System.out.print(var6);
    }
}





}