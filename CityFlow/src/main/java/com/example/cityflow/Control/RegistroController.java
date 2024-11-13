package com.example.cityflow.Control;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class RegistroController {

    @FXML
    private Label warninglbl2;

    @FXML
    private Label contraseñalbl;

    @FXML
    private TextField contraseñatext;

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
    void registrarse(ActionEvent event) {
        String usuario = this.usuariotext.getText();
        String password = this.contraseñatext.getText();
        String nombreyape = this.nombreyapetext.getText();

        if(!usuario.isEmpty() && !password.isEmpty() && !nombreyape.isEmpty()){
            this.warninglbl2.setText(" ");
        }else {
            this.warninglbl2.setText("Por favor, introduce credenciales válidas");
        }

    }

}


