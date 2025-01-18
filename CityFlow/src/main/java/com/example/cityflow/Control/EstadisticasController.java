package com.example.cityflow.Control;

import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.control.Label;
import javafx.scene.control.TabPane;
import javafx.scene.chart.XYChart;

public class EstadisticasController {

    @FXML
    private BarChart<String, Number> barChartCO2;

    @FXML
    private BarChart<String, Number> barChartUsoBus;

    @FXML
    private CategoryAxis co2CategoryAxis;

    @FXML
    private NumberAxis co2NumberAxis;

    @FXML
    private CategoryAxis combustibleCategoryAxis;

    @FXML
    private NumberAxis combustibleNumberAxis;

    @FXML
    private CategoryAxis horasPicoCategoryAxis;

    @FXML
    private NumberAxis horasPicoNumberAxis;

    @FXML
    private LineChart<String, Number> lineChartCombustible;

    @FXML
    private LineChart<String, Number> lineChartHorasPico;

    @FXML
    private TabPane tabPaneEstadisticas;

    @FXML
    private Label tituloLabel;

    @FXML
    private CategoryAxis usoBusCategoryAxis;

    @FXML
    private NumberAxis usoBusNumberAxis;

    @FXML
    public void initialize() {
        initBarChartUsoBus();
        initLineChartHorasPico();
        initBarChartCO2();
        initLineChartCombustible();
    }

    private void initBarChartUsoBus() {
        barChartUsoBus.getData().clear();

        XYChart.Series<String, Number> linea1 = new XYChart.Series<>();
        linea1.setName("Línea 1");
        linea1.getData().add(new XYChart.Data<>("Lunes", 120));
        linea1.getData().add(new XYChart.Data<>("Martes", 140));
        linea1.getData().add(new XYChart.Data<>("Miércoles", 180));

        XYChart.Series<String, Number> linea2 = new XYChart.Series<>();
        linea2.setName("Línea 2");
        linea2.getData().add(new XYChart.Data<>("Lunes", 100));
        linea2.getData().add(new XYChart.Data<>("Martes", 130));
        linea2.getData().add(new XYChart.Data<>("Miércoles", 150));

        barChartUsoBus.getData().addAll(linea1, linea2);
    }

    private void initLineChartHorasPico() {
        lineChartHorasPico.getData().clear();

        XYChart.Series<String, Number> serieHoras = new XYChart.Series<>();
        serieHoras.setName("Pasajeros por hora");
        serieHoras.getData().add(new XYChart.Data<>("06:00", 30));
        serieHoras.getData().add(new XYChart.Data<>("08:00", 80));
        serieHoras.getData().add(new XYChart.Data<>("10:00", 50));
        serieHoras.getData().add(new XYChart.Data<>("12:00", 90));
        serieHoras.getData().add(new XYChart.Data<>("14:00", 120));
        serieHoras.getData().add(new XYChart.Data<>("16:00", 150));

        lineChartHorasPico.getData().add(serieHoras);
    }

    private void initBarChartCO2() {
        barChartCO2.getData().clear();

        XYChart.Series<String, Number> reduccionCO2 = new XYChart.Series<>();
        reduccionCO2.setName("Reducción de CO₂ por línea");
        reduccionCO2.getData().add(new XYChart.Data<>("Línea A", 50));
        reduccionCO2.getData().add(new XYChart.Data<>("Línea B", 35));
        reduccionCO2.getData().add(new XYChart.Data<>("Línea C", 60));

        barChartCO2.getData().add(reduccionCO2);
    }

    private void initLineChartCombustible() {
        lineChartCombustible.getData().clear();

        XYChart.Series<String, Number> consumoCombustible = new XYChart.Series<>();
        consumoCombustible.setName("Consumo por mes");
        consumoCombustible.getData().add(new XYChart.Data<>("Enero", 30));
        consumoCombustible.getData().add(new XYChart.Data<>("Febrero", 28));
        consumoCombustible.getData().add(new XYChart.Data<>("Marzo", 32));

        lineChartCombustible.getData().add(consumoCombustible);
    }
}
