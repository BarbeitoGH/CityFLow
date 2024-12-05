package com.example.cityflow.Control;

import com.example.cityflow.Modelo.UsuarioGlobal;
import com.jfoenix.controls.JFXHamburger;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class GestorController {

    @FXML
    private Label bienvenidolbl;

    @FXML
    private Button estadisticasbutton;

    @FXML
    private Button estadobutton;

    @FXML
    private JFXHamburger hamburguerbutton;

    @FXML
    private Button ubibutton;

    private UsuarioGlobal a;

    public void setUsuarioGlobal(UsuarioGlobal b) {
        a = b;
    }
    @FXML
    void initialize(){
        System.out.println(a.getNombre());
        if (a != null) {
            bienvenidolbl.setText("Bienvenido " + a.getUsuario());
        }
    }
    
}