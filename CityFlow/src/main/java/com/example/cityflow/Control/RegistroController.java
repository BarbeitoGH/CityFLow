package com.example.cityflow.Control;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class RegistroController {

    @FXML
    private Label warninglbl2;

    @FXML
    private Button RegistrarseButon;

    @FXML
    private TextField TextFieldContra;

    @FXML
    private TextField TextFieldNya;

    @FXML
    private TextField TextFieldUs;

    @FXML
    private ImageView imagenLogo;

    @FXML
    private Label lblContra;

    @FXML
    private Label lblGoLog;

    @FXML
    private Label lblInfo;

    @FXML
    private Label lblNombreYApellidos;

    @FXML
    private Label lblUsu;


    void registrar(ActionEvent event){


        String nombreyape = this.TextFieldNya.getText();
        String username = this.TextFieldUs.getText();
        String password = this.TextFieldContra.getText();
        if (!username.isEmpty() && !password.isEmpty() && !nombreyape.isEmpty()){
            this.warninglbl2.setText("");

        }else{
            this.warninglbl2.setText("Introduce todas las credenciales necesarias");
        }
    }

}