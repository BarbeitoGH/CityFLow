package com.example.cityflow.Control;

import com.example.cityflow.Modelo.ConexionBBDD;
import com.example.cityflow.Modelo.Sugerencia;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import javax.swing.*;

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
    private int usuarioId; // ID del usuario actual

    /**
     * Configura la conexión a la base de datos y el ID del usuario.
     *
     * @param base       La conexión a la base de datos.
     * @param usuarioId  El ID del usuario actual.
     */
    public void setDatos(ConexionBBDD base, int usuarioId) {
        this.base = base;
        this.usuarioId = usuarioId;
    }

    public void setConexionBBDD(ConexionBBDD base) {
        this.base = base;
    }

    @FXML
    void enviarSugerencia(ActionEvent event) {

        String asunto = asuntoTxt.getText();
        String descripcion = descripciónTxt.getText();

        if (asunto.isEmpty() || descripcion.isEmpty()) {
            warningLbl.setText("Introduce datos para enviar la sugerencia");
        } else {
            warningLbl.setText("");
            Sugerencia s = new Sugerencia(asunto, descripcion);

            // Llamamos al método realizarSugerencia con los parámetros correctos
            boolean registrada = base.realizarSugerencia(usuarioId, "null", asunto, descripcion);

            if (registrada) {
                JOptionPane.showMessageDialog(null, "Sugerencia registrada correctamente.");
                Stage ventanaActual = (Stage) descripciónTxt.getScene().getWindow();
                ventanaActual.close();
            } else {
                JOptionPane.showMessageDialog(null, "Error al registrar la sugerencia. Inténtalo de nuevo.");
            }
        }
    }
}