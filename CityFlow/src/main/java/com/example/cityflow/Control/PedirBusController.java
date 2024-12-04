package com.example.cityflow.Control;

import com.example.cityflow.Modelo.Incidencia;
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
    private Label asuntoLbl;

    @FXML
    private TextField asuntoTxt;

    @FXML
    private Label descripciónLbl;

    @FXML
    private TextField descripciónTxt;

    @FXML
    private Button enviarBtn;

    @FXML
    private Label incidenciaLbl;

    @FXML
    private Label warningLbl;

    GsonController g = new GsonController();

    @FXML
    void enviar(ActionEvent event) {

        String asunto = asuntoTxt.getText();
        String descripcion = descripciónTxt.getText();
        Vector<Peticion> listaPeticiones = g.desserializarJsonAArrayPeticiones();


        if(asunto.isEmpty() || descripcion.isEmpty()){
            warningLbl.setText("Introduce datos para enviar la petición");

        }else{
            warningLbl.setText("");
            Peticion i = new Peticion(asunto,descripcion);
            listaPeticiones.add(i);
            JOptionPane.showMessageDialog(null,"Peticion registrada correctamente.");
            g.serializarArrayAJson(listaPeticiones,"FicherosDatos/Peticiones.json");
            Stage ventanaActual = (Stage) descripciónTxt.getScene().getWindow();
            ventanaActual.close();

        }

    }

    }



