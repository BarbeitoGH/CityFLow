package com.example.cityflow.Control;

import com.example.cityflow.HelloApplication;
import com.example.cityflow.Modelo.Sugerencia;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import javax.swing.*;
import java.util.Vector;

public class SugerenciaController {


    public class PleaseProvideControllerClassName {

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
        private Label sugerenciaLbl;

        @FXML
        private Label warningLbl;
        GsonController g = new GsonController();
        @FXML
        void enviar(ActionEvent event) {

            String asunto = asuntoTxt.getText();
            String descripcion = descripciónTxt.getText();
            Vector<Sugerencia> listaSugerencias = g.desserializarJsonAArraySugerencia();


            if(asunto.isEmpty() || descripcion.isEmpty()){
                warningLbl.setText("Introduce datos para enviar la petición");

            }else{
                warningLbl.setText("");
                Sugerencia s = new Sugerencia(asunto,descripcion);
                listaSugerencias.add(s);
                JOptionPane.showMessageDialog(null,"Sugerencia registrada correctamente.");
                g.serializarArrayAJson(listaSugerencias,"FicherosDatos/Sugerencias.json");
                Stage ventanaActual = (Stage) descripciónTxt.getScene().getWindow();
                ventanaActual.close();

            }

        }

    }

        }

