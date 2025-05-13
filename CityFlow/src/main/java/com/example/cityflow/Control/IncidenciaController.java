package com.example.cityflow.Control;

import com.example.cityflow.Estructuras.ListaEnlazada;
import com.example.cityflow.Modelo.ConexionBBDD;
import com.example.cityflow.Modelo.Incidencia;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class IncidenciaController {

    @FXML
    private ChoiceBox<String> lineChoiceBox;

    @FXML
    private Label warningLbl;

    @FXML
    private TextField asuntoTxt;

    @FXML
    private TextArea descripciónTxt;

    @FXML
    private Button enviarBtn;

    private ListaEnlazada<Incidencia> lista;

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
    public void initialize() {
        // Inicializar la lista
        GsonController g = new GsonController();
        lista = g.desserializarJsonAListaIncidencia();
        if (lista == null) {
            lista = new ListaEnlazada<>();
        }

        // Añadir líneas al ChoiceBox
        lineChoiceBox.getItems().addAll("Línea 1", "Línea 2", "Línea 3", "Línea 4", "Línea 5");
        lineChoiceBox.setValue("Línea 1");
    }

    @FXML
    void enviar(ActionEvent event) {
        String asunto = asuntoTxt.getText().trim();
        String descripcion = descripciónTxt.getText().trim();
        String lineaSeleccionada = lineChoiceBox.getValue();

        if (asunto.isEmpty() || descripcion.isEmpty() || lineaSeleccionada == null) {
            warningLbl.setText("Todos los campos son obligatorios.");
            return;
        }

        // Crear una nueva incidencia
        Incidencia incidencia = new Incidencia(asunto, descripcion, lineaSeleccionada);

        // Guardar la incidencia en BBDD
        boolean registrada = base.realizarSugerencia(usuarioId, lineaSeleccionada, asunto, descripcion);

        if (registrada) {
            // Mostrar confirmación
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Incidencia Registrada");
            alert.setHeaderText(null);
            alert.setContentText("Incidencia registrada correctamente.");
            alert.showAndWait();

            // Cerrar la ventana
            Stage ventanaActual = (Stage) descripciónTxt.getScene().getWindow();
            ventanaActual.close();
        } else {
            // Mostrar mensaje de error
            warningLbl.setText("Error al registrar la incidencia. Intente nuevamente.");
        }
    }
}