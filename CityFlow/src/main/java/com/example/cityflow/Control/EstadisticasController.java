package com.example.cityflow.Control;

import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.layout.AnchorPane;
import javafx.scene.Scene;
import javafx.application.Platform;
import java.sql.*;

public class EstadisticasController {

    @FXML private BarChart<String, Number> chartValidacionesDia;
    @FXML private BarChart<String, Number> chartUsuariosUnicos;
    @FXML private BarChart<String, Number> chartHorasPico;
    @FXML private BarChart<String, Number> chartPorBus;
    @FXML private BarChart<String, Number> chartTopUsuarios;
    @FXML private BarChart<String, Number> chartUsoPorSensor;
    @FXML private BarChart<String, Number> chartValidacionesPorZona;
    @FXML private BarChart<String, Number> chartPorDiaSemana;
    @FXML private BarChart<String, Number> chartSensoresPorUsuario;
    @FXML private BarChart<String, Number> chartPromedioSensor;
    @FXML private BarChart<String, Number> chartMensajesEntreUsuarios;
    @FXML private BarChart<String, Number> chartTiposPeticiones;
    @FXML private AnchorPane rootPane;

    private static final String DB_URL = "jdbc:mariadb://195.235.211.197/pii2_Cityflow";
    private static final String DB_USER = "pii2_Cityflow";
    private static final String DB_PASS = "secure_password";

    @FXML
    public void initialize() {
        Platform.runLater(() -> {
            Scene scene = rootPane.getScene();
            if (scene != null) {
                for (BarChart<String, Number> chart : new BarChart[]{
                        chartValidacionesDia, chartUsuariosUnicos, chartHorasPico, chartPorBus,
                        chartTopUsuarios, chartUsoPorSensor, chartValidacionesPorZona, chartPorDiaSemana,
                        chartSensoresPorUsuario, chartPromedioSensor, chartMensajesEntreUsuarios, chartTiposPeticiones
                }) {
                    scene.widthProperty().addListener((obs, oldVal, newVal) -> ajustarGrafico(chart));
                    scene.heightProperty().addListener((obs, oldVal, newVal) -> ajustarGrafico(chart));
                }
            }
        });

        mostrarValidacionesPorDia(chartValidacionesDia);
        mostrarUsuariosUnicosPorDia(chartUsuariosUnicos);
        mostrarValidacionesPorHora(chartHorasPico);
        mostrarValidacionesPorBus(chartPorBus);
        mostrarTopUsuarios(chartTopUsuarios);
        mostrarUsoPorSensor(chartUsoPorSensor);
        mostrarValidacionesPorZona(chartValidacionesPorZona);
        mostrarPorDiaSemana(chartPorDiaSemana);
        mostrarSensoresPorUsuario(chartSensoresPorUsuario);
        mostrarPromedioSensor(chartPromedioSensor);
        mostrarMensajesEntreUsuarios(chartMensajesEntreUsuarios);
        mostrarTiposPeticiones(chartTiposPeticiones);
    }

    private void ajustarGrafico(BarChart<String, Number> chart) {
        chart.setPrefWidth(rootPane.getWidth() - 40);
        chart.setPrefHeight(rootPane.getHeight() / 3 - 20);
    }

    private void ejecutarConsulta(BarChart<String, Number> chart, String sql, String campoX, String campoY, String tituloSerie) {
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName(tituloSerie);
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                String x = rs.getString(campoX);
                int y = rs.getInt(campoY);
                series.getData().add(new XYChart.Data<>(x, y));
            }
            chart.getData().clear();
            chart.getData().add(series);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Nuevos métodos

    private void mostrarUsoPorSensor(BarChart<String, Number> chart) {
        String sql = "SELECT tipo AS campo, COUNT(*) AS total FROM historicodatosrfid r JOIN sensor s ON r.id_sensor = s.id_sensor GROUP BY tipo ORDER BY total DESC";
        ejecutarConsulta(chart, sql, "campo", "total", "Uso por Tipo de Sensor");
    }

    private void mostrarValidacionesPorZona(BarChart<String, Number> chart) {
        String sql = "SELECT ubicacion AS campo, COUNT(*) AS total FROM historicodatosrfid r JOIN sensor s ON r.id_sensor = s.id_sensor GROUP BY ubicacion ORDER BY total DESC";
        ejecutarConsulta(chart, sql, "campo", "total", "Validaciones por Ubicación");
    }

    private void mostrarPorDiaSemana(BarChart<String, Number> chart) {
        String sql = "SELECT DAYNAME(timestamp) AS campo, COUNT(*) AS total FROM historicodatosrfid GROUP BY campo ORDER BY FIELD(campo, 'Monday','Tuesday','Wednesday','Thursday','Friday','Saturday','Sunday')";
        ejecutarConsulta(chart, sql, "campo", "total", "Validaciones por Día de la Semana");
    }

    private void mostrarSensoresPorUsuario(BarChart<String, Number> chart) {
        String sql = "SELECT u.nombre AS campo, COUNT(s.id_sensor) AS total FROM sensor s JOIN usuarioglobal u ON s.id_usuario = u.id GROUP BY u.id ORDER BY total DESC LIMIT 5";
        ejecutarConsulta(chart, sql, "campo", "total", "Sensores por Usuario");
    }

    private void mostrarPromedioSensor(BarChart<String, Number> chart) {
        String sql = "SELECT s.matricula AS campo, COUNT(r.id_sensor)/COUNT(DISTINCT DATE(r.timestamp)) AS total FROM historicodatosrfid r JOIN sensor s ON r.id_sensor = s.id_sensor GROUP BY s.id_sensor ORDER BY total DESC LIMIT 5";
        ejecutarConsulta(chart, sql, "campo", "total", "Promedio Diario por Sensor");
    }

    private void mostrarMensajesEntreUsuarios(BarChart<String, Number> chart) {
        String sql = "SELECT CONCAT(u1.nombre, ' - ', u2.nombre) AS campo, COUNT(*) AS total FROM chatea c JOIN usuarioglobal u1 ON c.id_usuario1 = u1.id JOIN usuarioglobal u2 ON c.id_usuario2 = u2.id GROUP BY campo ORDER BY total DESC LIMIT 5";
        ejecutarConsulta(chart, sql, "campo", "total", "Mensajes entre Usuarios");
    }

    private void mostrarTiposPeticiones(BarChart<String, Number> chart) {
        String sql = "SELECT motivo AS campo, COUNT(*) AS total FROM peticion GROUP BY motivo ORDER BY total DESC LIMIT 5";
        ejecutarConsulta(chart, sql, "campo", "total", "Tipos de Peticiones");
    }

    // Métodos existentes se mantienen igual
    private void mostrarValidacionesPorDia(BarChart<String, Number> chart) {
        String sql = "SELECT DATE(timestamp) AS campo, COUNT(*) AS total FROM historicodatosrfid GROUP BY campo ORDER BY campo";
        ejecutarConsulta(chart, sql, "campo", "total", "Validaciones por Día");
    }

    private void mostrarUsuariosUnicosPorDia(BarChart<String, Number> chart) {
        String sql = "SELECT DATE(timestamp) AS campo, COUNT(DISTINCT dato) AS total FROM historicodatosrfid GROUP BY campo ORDER BY campo";
        ejecutarConsulta(chart, sql, "campo", "total", "Usuarios Únicos por Día");
    }

    private void mostrarValidacionesPorHora(BarChart<String, Number> chart) {
        String sql = "SELECT HOUR(timestamp) AS campo, COUNT(*) AS total FROM historicodatosrfid GROUP BY campo ORDER BY campo";
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Validaciones por Hora");
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                String hora = String.format("%02d:00", rs.getInt("campo"));
                int total = rs.getInt("total");
                series.getData().add(new XYChart.Data<>(hora, total));
            }
            chart.getData().clear();
            chart.getData().add(series);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void mostrarValidacionesPorBus(BarChart<String, Number> chart) {
        String sql = "SELECT s.matricula AS campo, COUNT(*) AS total FROM historicodatosrfid r JOIN sensor s ON r.id_sensor = s.id_sensor GROUP BY campo ORDER BY total DESC";
        ejecutarConsulta(chart, sql, "campo", "total", "Validaciones por Autobús");
    }

    private void mostrarTopUsuarios(BarChart<String, Number> chart) {
        String sql = "SELECT dato AS campo, COUNT(*) AS total FROM historicodatosrfid GROUP BY campo ORDER BY total DESC LIMIT 5";
        ejecutarConsulta(chart, sql, "campo", "total", "Top 5 Usuarios RFID");
    }
}