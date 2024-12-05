package com.example.cityflow.Control;

import com.example.cityflow.Modelo.UsuarioGlobal;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class ConductorController {

    @FXML
    private Label lbl1;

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

        if (a != null) {
            lbl1.setText("Bienvenido " + a.getUsuario());
        }
    }

}
