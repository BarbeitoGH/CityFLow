package com.example.cityflow.Control;

import com.example.cityflow.Modelo.Usuario;
import com.example.cityflow.Modelo.UsuarioGlobal;
import com.jfoenix.controls.JFXHamburger;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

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

    public void setUsuarioGlobal(UsuarioGlobal a) {
        this.a = a;

    }
    @FXML
    public void initialize(){
        if (a != null) {
            lbl1.setText("Bienvenido " + a.getNombre());
        }
    }




}