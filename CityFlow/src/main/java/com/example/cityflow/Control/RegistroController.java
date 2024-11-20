package com.example.cityflow.Control;

import com.example.cityflow.HelloApplication;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import javafx.stage.Modality;
import javafx.stage.Stage;

import javax.swing.*;

import java.io.IOException;

import static javax.swing.JOptionPane.showInputDialog;


public class RegistroController {

    @FXML
    private Label warninglbl2;

    @FXML
    private Label contraseñalbl;

    @FXML
    private TextField contrasenatext;

    @FXML
    private Label lblCredenciales;

    @FXML
    private Label lblNombreApellidos;

    @FXML
    private TextField nombreyapetext;

    @FXML
    private Button registrarsebutton;

    @FXML
    private Label usuariolbl;

    @FXML
    private TextField usuariotext;
    @FXML
    private Label correolbl;

    @FXML
    private TextField correotxt;

    @FXML
    void registrarse(ActionEvent event) {
        String usuario = this.usuariotext.getText();
        String password = this.contrasenatext.getText();
        String nombreyape = this.nombreyapetext.getText();
        String correo=this.correotxt.getText();

        if(!usuario.isEmpty() && !password.isEmpty() && !nombreyape.isEmpty()&& !correo.isEmpty()){
            this.warninglbl2.setText(" ");
            JOptionPane.showMessageDialog(null,"Te has registrado correctamente.");
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Vista/hello-view.fxml"));
            LoginController controladorLogin = new LoginController();
            fxmlLoader.setController(controladorLogin);
            Parent root = null;
            try {
                root = (Parent)fxmlLoader.load();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            // opcion 1: abro nueva ventana sin cerrar la actual
            //stage.initModality(Modality.WINDOW_MODAL);
            //stage.initOwner(((Node)event.getSource()).getScene().getWindow());

            // abro la nueva ventana
            stage.show();

            Stage ventanaActual = (Stage) usuariotext.getScene().getWindow();
            ventanaActual.close();

        }else {
            this.warninglbl2.setText("Por favor, introduce credenciales válidas");
        }

    }

}