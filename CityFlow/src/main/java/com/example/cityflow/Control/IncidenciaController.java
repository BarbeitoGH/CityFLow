package com.example.cityflow.Control;

import com.example.cityflow.Estructuras.ListaEnlazada;
import com.example.cityflow.Modelo.Incidencia;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import javax.swing.*;
import java.util.Vector;

public class IncidenciaController {
    @FXML
    private ChoiceBox<String> lineChoiceBox;
    @FXML
    private Label warningLbl;

    @FXML
    private TextField asuntoTxt;

    @FXML
    private TextField descripciónTxt;

    @FXML
    private Button enviarBtn;
private ListaEnlazada<Incidencia> lista;
    private Vector<Incidencia> listaIncidencias;

    @FXML
    public void initialize() {
        // Inicializar el Vector
        GsonController g = new GsonController();
        lista = g.desserializarJsonAListaIncidencia(); // Cargar las incidencias existentes desde el archivo JSON

        if (listaIncidencias == null) {
            listaIncidencias = new Vector<>();
        }

        // Añadir las líneas al ChoiceBox
        lineChoiceBox.getItems().addAll("Línea 1", "Línea 2", "Línea 3", "Línea 4", "Línea 5");
        lineChoiceBox.setValue("Línea 1"); // Seleccionar un valor por defecto
    }

    @FXML
    void enviar(ActionEvent event) {
        String asunto = asuntoTxt.getText();
        String descripcion = descripciónTxt.getText();
        String lineaSeleccionada = lineChoiceBox.getValue(); // Obtener la línea seleccionada

        if (asunto.isEmpty() || descripcion.isEmpty() || lineaSeleccionada == null) {
            warningLbl.setText("Introduce todos los datos para enviar la petición");
        } else {
            warningLbl.setText("");
            // Crear una nueva incidencia con la línea seleccionada
            Incidencia i = new Incidencia(asunto, descripcion, lineaSeleccionada);

            // Agregar la incidencia al Vector
            lista.insert(i);

            JOptionPane.showMessageDialog(null, "Incidencia registrada correctamente.");

            // Serializar el Vector actualizado a JSON
            GsonController g = new GsonController();
            g.serializarListaAJson(lista, "FicherosDatos/Incidencias.json");

            // Cerrar la ventana
            Stage ventanaActual = (Stage) descripciónTxt.getScene().getWindow();
            ventanaActual.close();
        }
    }
}
