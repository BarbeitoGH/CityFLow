package com.example.cityflow.Control;

import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.application.Platform;
import java.sql.*;

public class EstadisticasController {

    @FXML private BarChart<String, Number> chartValidacionesDia;
    @FXML private BarChart<String, Number> chartUsuariosUnicos;
    @FXML private BarChart<String, Number> chartHorasPico;
    @FXML private BarChart<String, Number> chartPorBus;
    @FXML private BarChart<String, Number> chartTopUsuarios;
    @FXML private AnchorPane rootPane;

    private static final String DB_URL = "jdbc:mariadb://195.235.211.197/pii2_Cityflow";
    private static final String DB_USER = "pii2_Cityflow";
    private static final String DB_PASS = "secure_password";

    @FXML
    public void initialize() {
        Platform.runLater(() -> {
            Scene scene = rootPane.getScene();
            if (scene != null) {
                scene.widthProperty().addListener((obs, oldVal, newVal) -> ajustarGrafico(chartValidacionesDia));
                scene.heightProperty().addListener((obs, oldVal, newVal) -> ajustarGrafico(chartValidacionesDia));
                scene.widthProperty().addListener((obs, oldVal, newVal) -> ajustarGrafico(chartUsuariosUnicos));
                scene.heightProperty().addListener((obs, oldVal, newVal) -> ajustarGrafico(chartUsuariosUnicos));
                scene.widthProperty().addListener((obs, oldVal, newVal) -> ajustarGrafico(chartHorasPico));
                scene.heightProperty().addListener((obs, oldVal, newVal) -> ajustarGrafico(chartHorasPico));
                scene.widthProperty().addListener((obs, oldVal, newVal) -> ajustarGrafico(chartPorBus));
                scene.heightProperty().addListener((obs, oldVal, newVal) -> ajustarGrafico(chartPorBus));
                scene.widthProperty().addListener((obs, oldVal, newVal) -> ajustarGrafico(chartTopUsuarios));
                scene.heightProperty().addListener((obs, oldVal, newVal) -> ajustarGrafico(chartTopUsuarios));
            }
        });

        mostrarValidacionesPorDia(chartValidacionesDia);
        mostrarUsuariosUnicosPorDia(chartUsuariosUnicos);
        mostrarValidacionesPorHora(chartHorasPico);
        mostrarValidacionesPorBus(chartPorBus);
        mostrarTopUsuarios(chartTopUsuarios);
    }

    private void ajustarGrafico(BarChart<String, Number> chart) {
        chart.setPrefWidth(rootPane.getWidth() - 40);
        chart.setPrefHeight(rootPane.getHeight() / 3 - 20);
    }

    private void mostrarValidacionesPorDia(BarChart<String, Number> chart) {
        String sql = "SELECT DATE(timestamp) AS fecha, COUNT(*) AS total FROM historicodatosrfid GROUP BY fecha ORDER BY fecha";
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Validaciones por Día");
        ejecutarConsulta(chart, sql, "fecha", "total", series);
    }

    private void mostrarUsuariosUnicosPorDia(BarChart<String, Number> chart) {
        String sql = "SELECT DATE(timestamp) AS fecha, COUNT(DISTINCT dato) AS total FROM historicodatosrfid GROUP BY fecha ORDER BY fecha";
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Usuarios Únicos por Día");
        ejecutarConsulta(chart, sql, "fecha", "total", series);
    }

    private void mostrarValidacionesPorHora(BarChart<String, Number> chart) {
        String sql = "SELECT HOUR(timestamp) AS hora, COUNT(*) AS total FROM historicodatosrfid GROUP BY hora ORDER BY hora";
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Validaciones por Hora");
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                String hora = String.format("%02d:00", rs.getInt("hora"));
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
        String sql = "SELECT s.matricula AS bus, COUNT(*) AS total " +
                "FROM historicodatosrfid r JOIN sensor s ON r.id_sensor = s.id_sensor " +
                "GROUP BY s.matricula ORDER BY total DESC";
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Validaciones por Autobús");
        ejecutarConsulta(chart, sql, "bus", "total", series);
    }

    private void mostrarTopUsuarios(BarChart<String, Number> chart) {
        String sql = "SELECT dato, COUNT(*) AS total FROM historicodatosrfid GROUP BY dato ORDER BY total DESC LIMIT 5";
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Top 5 Usuarios RFID");
        ejecutarConsulta(chart, sql, "dato", "total", series);
    }

    private void ejecutarConsulta(BarChart<String, Number> chart, String sql, String campoX, String campoY, XYChart.Series<String, Number> series) {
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
}
