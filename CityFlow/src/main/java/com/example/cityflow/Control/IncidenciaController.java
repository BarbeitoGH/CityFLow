package com.example.cityflow.Control;


import com.example.cityflow.HelloApplication;
import com.example.cityflow.Modelo.Incidencia;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import javax.swing.*;
import java.util.Vector;

public class IncidenciaController {

    @FXML
    private Label warningLbl;

    @FXML
    private Label asuntoLbl;

    @FXML
    private TextField asuntoTxt;

    @FXML
    private Label descripciónLbl;

    GsonController g = new GsonController();

    @FXML
    private TextField descripciónTxt;

    @FXML
    private Button enviarBtn;

    @FXML
    private Label incidenciaLbl;

    HelloApplication h = new HelloApplication();

    @FXML
    void enviar(ActionEvent event) {

        String asunto = asuntoTxt.getText();
        String descripcion = descripciónTxt.getText();
        Vector<Incidencia>listaIncidencias = g.desserializarJsonAArrayIncidencia();


        if(asunto.isEmpty() || descripcion.isEmpty()){
            warningLbl.setText("Introduce datos para enviar la petición");

        }else{
            warningLbl.setText("");
            Incidencia i = new Incidencia(asunto,descripcion);
            listaIncidencias.add(i);
            JOptionPane.showMessageDialog(null,"Incidencia registrada correctamente.");
            g.serializarArrayAJson(listaIncidencias,"FicherosDatos/Incidencias.json");
            Stage ventanaActual = (Stage) descripciónTxt.getScene().getWindow();
            ventanaActual.close();

        }

    }

}

