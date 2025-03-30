package com.example.cityflow.Control;

import com.example.cityflow.Modelo.ConexionBBDD;
import com.example.cityflow.Modelo.Peticion;
import com.example.cityflow.Modelo.UsuarioGlobal;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import javax.swing.*;

public class PedirBusController {

    @FXML
    private Label lugarLbl;

    @FXML
    private TextField lugarTxt;

    @FXML
    private Label motivoLbl;

    @FXML
    private TextField motivoTxt;

    @FXML
    private Button enviarBtn;

    @FXML
    private Label warningLbl;

    ConexionBBDD base;
    UsuarioGlobal a ;

    @FXML
    void enviar(ActionEvent event) {
        String lugar = lugarTxt.getText().trim();
        String motivo = motivoTxt.getText().trim();
        if (lugar.isEmpty() || motivo.isEmpty()) {
            warningLbl.setText("Por favor, completa todos los campos antes de enviar.");
            return;
        }else{
            warningLbl.setText("");
            Peticion nuevaPeticion = new Peticion(lugar, motivo);
            base.pedirBus(motivo,lugar);
            JOptionPane.showMessageDialog(null, "Petición registrada correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            Stage ventanaActual = (Stage) enviarBtn.getScene().getWindow();
            ventanaActual.close();
        }

    }

    public void setUsuarioGlobal(UsuarioGlobal a, ConexionBBDD base) {
        this.base = base;
        this.a = a;

    }
}