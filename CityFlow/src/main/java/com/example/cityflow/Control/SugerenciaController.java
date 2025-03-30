package com.example.cityflow.Control;

import com.example.cityflow.HelloApplication;
import com.example.cityflow.Modelo.ConexionBBDD;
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

        private ConexionBBDD base;

        public void setConexionBBDD(ConexionBBDD base) {
            this.base = base;
        }
        @FXML
        void enviarSugerencia(ActionEvent event) {

            String asunto = asuntoTxt.getText();
            String descripcion = descripciónTxt.getText();



            if(asunto.isEmpty() || descripcion.isEmpty()){
                warningLbl.setText("Introduce datos para enviar la petición");

            }else{
                warningLbl.setText("");
                Sugerencia s = new Sugerencia(asunto,descripcion);
                base.agregarSugerencia("null",asunto,descripcion);
                JOptionPane.showMessageDialog(null,"Sugerencia registrada correctamente.");

                Stage ventanaActual = (Stage) descripciónTxt.getScene().getWindow();
                ventanaActual.close();

            }

        }

    }


