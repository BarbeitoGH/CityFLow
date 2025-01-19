package com.example.cityflow.Control;

import com.example.cityflow.Modelo.Peticion;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import javax.swing.*;
import java.util.Vector;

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

    private GsonController gsonController = new GsonController();

    @FXML
    void enviar(ActionEvent event) {
        String lugar = lugarTxt.getText().trim();
        String motivo = motivoTxt.getText().trim();
        if (lugar.isEmpty() || motivo.isEmpty()) {
            warningLbl.setText("Por favor, completa todos los campos antes de enviar.");
            return;
        }
        warningLbl.setText("");
        Vector<Peticion> listaPeticiones = gsonController.desserializarJsonAArrayPeticiones();
        Peticion nuevaPeticion = new Peticion(lugar, motivo);
        listaPeticiones.add(nuevaPeticion);
        gsonController.serializarArrayAJson(listaPeticiones, "FicherosDatos/Peticiones.json");
        JOptionPane.showMessageDialog(null, "Petición registrada correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        Stage ventanaActual = (Stage) enviarBtn.getScene().getWindow();
        ventanaActual.close();
    }
}