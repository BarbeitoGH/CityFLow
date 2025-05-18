package com.example.cityflow.Control;

import com.example.cityflow.Modelo.PythonIntegration;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.paint.Color;

public class PrediccionController {

    @FXML private TextField lineaField;
    @FXML private TextField paradaField;
    @FXML private TextField horaField;
    @FXML private ChoiceBox<String> diaSemanaBox;
    @FXML private Label resultadoLabel;

    // Umbral que dispara la alerta
    private static final double UMBRAL_SATURACION = 85.0;

    // Endpoint del servicio Flask
    private static final String ENDPOINT_OCUPACION =
            "http://localhost:8000/predecir";

    @FXML
    private void initialize() {
        if (diaSemanaBox.getItems().isEmpty()) {
            diaSemanaBox.getItems().addAll(
                    "Lunes", "Martes", "Miércoles", "Jueves",
                    "Viernes", "Sábado", "Domingo"
            );
        }
    }

    /** Acción del botón «Predecir». */
    @FXML
    private void predecirOcupacion() {
        try {
            int linea  = Integer.parseInt(lineaField.getText());
            int parada = Integer.parseInt(paradaField.getText());
            int hora   = Integer.parseInt(horaField.getText());

            String diaEsp = diaSemanaBox.getValue();
            if (diaEsp == null) {
                mostrarError("Debes seleccionar un día de la semana.");
                return;
            }
            String diaEn = traducirDiaASistema(diaEsp);

            double pred = obtenerPrediccion(linea, parada, hora, diaEn);

            resultadoLabel.setText(String.format("Ocupación estimada: %.2f%%", pred));
            resultadoLabel.setTextFill(Color.DARKBLUE);

            if (pred >= UMBRAL_SATURACION) {
                mostrarAlertaSaturacion(pred);
            }
        } catch (NumberFormatException e) {
            mostrarError("Introduce valores numéricos válidos.");
        }
    }

    /** Llama al servicio Python y extrae el valor numérico. */
    private double obtenerPrediccion(int linea, int parada, int hora, String diaEn) {
        String json = String.format(
                "{\"linea\":%d,\"parada\":%d,\"hora\":%d,\"dia_semana\":\"%s\"}",
                linea, parada, hora, diaEn
        );

        String resp = PythonIntegration.postJson(json, ENDPOINT_OCUPACION);
        if (!resp.contains("ocupacion")) {
            mostrarError("No se pudo obtener la predicción.");
            return 0.0;
        }
        // Ejemplo de respuesta: {"ocupacion": 74.35}
        String num = resp.replaceAll("[^\\d.]", "");
        return Double.parseDouble(num);
    }

    private void mostrarAlertaSaturacion(double valor) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Alerta de Saturación");
        alert.setHeaderText("Alta ocupación estimada");
        alert.setContentText(String.format(
                "Se prevé una ocupación del %.1f%%. Considere rutas alternativas o refuerzos.",
                valor
        ));
        alert.showAndWait();
    }

    private void mostrarError(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText("Entrada inválida");
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    /** Convierte día en castellano → inglés para la API. */
    private String traducirDiaASistema(String dia) {
        return switch (dia) {
            case "Lunes"      -> "Monday";
            case "Martes"     -> "Tuesday";
            case "Miércoles"  -> "Wednesday";
            case "Jueves"     -> "Thursday";
            case "Viernes"    -> "Friday";
            case "Sábado"     -> "Saturday";
            case "Domingo"    -> "Sunday";
            default           -> dia;
        };
    }
}