package com.example.cityflow.Control;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.chart.*;
import javafx.scene.control.Button;
import javafx.scene.control.TabPane;

import java.util.Random;

public class EstadisticasController {

    @FXML
    private BarChart<?, ?> barChartCO2;

    @FXML
    private BarChart<?, ?> barChartComparativas;

    @FXML
    private BarChart<?, ?> barChartDiasActividad;

    @FXML
    private BarChart<?, ?> barChartFrecuenciaUso;

    @FXML
    private BarChart<?, ?> barChartLineasConcurridas;

    @FXML
    private BarChart<?, ?> barChartUsoBus;

    @FXML
    private CategoryAxis co2CategoryAxis;

    @FXML
    private NumberAxis co2NumberAxis;

    @FXML
    private CategoryAxis combustibleCategoryAxis;

    @FXML
    private NumberAxis combustibleNumberAxis;

    @FXML
    private CategoryAxis comparativasCategoryAxis;

    @FXML
    private NumberAxis comparativasNumberAxis;

    @FXML
    private CategoryAxis diasActividadCategoryAxis;

    @FXML
    private NumberAxis diasActividadNumberAxis;

    @FXML
    private CategoryAxis evolucionCategoryAxis;

    @FXML
    private NumberAxis evolucionNumberAxis;

    @FXML
    private CategoryAxis frecuenciaUsoCategoryAxis;

    @FXML
    private NumberAxis frecuenciaUsoNumberAxis;

    @FXML
    private CategoryAxis horasPicoCategoryAxis;

    @FXML
    private NumberAxis horasPicoNumberAxis;

    @FXML
    private LineChart<?, ?> lineChartCombustible;

    @FXML
    private LineChart<?, ?> lineChartEvolucion;

    @FXML
    private LineChart<?, ?> lineChartHorasPico;

    @FXML
    private LineChart<?, ?> lineChartPromedioUsuarios;

    @FXML
    private LineChart<?, ?> lineChartTendencias;

    @FXML
    private CategoryAxis lineasConcurridasCategoryAxis;

    @FXML
    private NumberAxis lineasConcurridasNumberAxis;

    @FXML
    private PieChart pieChartAbonos;

    @FXML
    private CategoryAxis promedioUsuariosCategoryAxis;

    @FXML
    private NumberAxis promedioUsuariosNumberAxis;

    @FXML
    private TabPane tabPaneEstadisticas;

    @FXML
    private CategoryAxis tendenciasCategoryAxis;

    @FXML
    private NumberAxis tendenciasNumberAxis;

    @FXML
    private CategoryAxis usoBusCategoryAxis;

    @FXML
    private NumberAxis usoBusNumberAxis;

    @FXML
    private Button volverButton;

    // Método principal que se llama tras cargar la vista FXML
    @FXML
    public void initialize() {
        // Inicializamos cada gráfico con datos falsos de ejemplo:
        initBarChartUsoBus();
        initLineChartHorasPico();
        initBarChartFrecuenciaUso();
        initPieChartAbonos();
        initBarChartLineasConcurridas();
        initLineChartPromedioUsuarios();
        initLineChartTendencias();
        initBarChartDiasActividad();
        initBarChartCO2();
        initLineChartCombustible();
        initBarChartComparativas();
        initLineChartEvolucion();
    }

    @FXML
    void volverMenuPrincipal(ActionEvent event) {
        // Lógica para volver al menú principal o cambiar de escena
    }

    // ---------------------------------------------------------------------
    // Ejemplos de inicialización de gráficos con datos de ejemplo
    // ---------------------------------------------------------------------

    private void initBarChartUsoBus() {
        @SuppressWarnings("unchecked")
        BarChart<String, Number> chart = (BarChart<String, Number>) barChartUsoBus;
        chart.getData().clear();

        // Series para “Línea 1” y “Línea 2”
        XYChart.Series<String, Number> linea1 = new XYChart.Series<>();
        linea1.setName("Línea 1");

        XYChart.Series<String, Number> linea2 = new XYChart.Series<>();
        linea2.setName("Línea 2");

        // Datos de ejemplo para días de la semana
        linea1.getData().add(new XYChart.Data<>("Lunes", 120));
        linea1.getData().add(new XYChart.Data<>("Martes", 140));
        linea1.getData().add(new XYChart.Data<>("Miércoles", 180));
        linea1.getData().add(new XYChart.Data<>("Jueves", 90));
        linea1.getData().add(new XYChart.Data<>("Viernes", 200));

        linea2.getData().add(new XYChart.Data<>("Lunes", 100));
        linea2.getData().add(new XYChart.Data<>("Martes", 130));
        linea2.getData().add(new XYChart.Data<>("Miércoles", 150));
        linea2.getData().add(new XYChart.Data<>("Jueves", 80));
        linea2.getData().add(new XYChart.Data<>("Viernes", 220));

        // Agregamos las series al BarChart
        chart.getData().addAll(linea1, linea2);
    }

    private void initLineChartHorasPico() {
        @SuppressWarnings("unchecked")
        LineChart<String, Number> chart = (LineChart<String, Number>) lineChartHorasPico;
        chart.getData().clear();

        // Una sola serie con distintos horarios
        XYChart.Series<String, Number> serieHoras = new XYChart.Series<>();
        serieHoras.setName("Pasajeros por hora");

        // Datos (ejemplo horario de 6 AM a 10 PM)
        serieHoras.getData().add(new XYChart.Data<>("06:00", 30));
        serieHoras.getData().add(new XYChart.Data<>("08:00", 80));
        serieHoras.getData().add(new XYChart.Data<>("10:00", 50));
        serieHoras.getData().add(new XYChart.Data<>("12:00", 90));
        serieHoras.getData().add(new XYChart.Data<>("14:00", 120));
        serieHoras.getData().add(new XYChart.Data<>("16:00", 150));
        serieHoras.getData().add(new XYChart.Data<>("18:00", 200));
        serieHoras.getData().add(new XYChart.Data<>("20:00", 70));
        serieHoras.getData().add(new XYChart.Data<>("22:00", 20));

        chart.getData().add(serieHoras);
    }

    private void initBarChartFrecuenciaUso() {
        @SuppressWarnings("unchecked")
        BarChart<String, Number> chart = (BarChart<String, Number>) barChartFrecuenciaUso;
        chart.getData().clear();

        // Serie de ejemplo: frecuencia de uso de 5 usuarios
        XYChart.Series<String, Number> serieFrecuencia = new XYChart.Series<>();
        serieFrecuencia.setName("Viajes mensuales");

        serieFrecuencia.getData().add(new XYChart.Data<>("Usuario A", 15));
        serieFrecuencia.getData().add(new XYChart.Data<>("Usuario B", 8));
        serieFrecuencia.getData().add(new XYChart.Data<>("Usuario C", 22));
        serieFrecuencia.getData().add(new XYChart.Data<>("Usuario D", 10));
        serieFrecuencia.getData().add(new XYChart.Data<>("Usuario E", 17));

        chart.getData().add(serieFrecuencia);
    }

    private void initPieChartAbonos() {
        // PieChart: distribución de usuarios por tipo de abono
        pieChartAbonos.getData().clear();

        ObservableList<PieChart.Data> abonosData = FXCollections.observableArrayList(
                new PieChart.Data("Abono Mensual", 45),
                new PieChart.Data("Abono Anual", 30),
                new PieChart.Data("Billete Sencillo", 15),
                new PieChart.Data("Otros", 10)
        );
        pieChartAbonos.setData(abonosData);
    }

    private void initBarChartLineasConcurridas() {
        @SuppressWarnings("unchecked")
        BarChart<String, Number> chart = (BarChart<String, Number>) barChartLineasConcurridas;
        chart.getData().clear();

        // Series única con 3 líneas
        XYChart.Series<String, Number> serieLineas = new XYChart.Series<>();
        serieLineas.setName("Pasajeros/día");

        serieLineas.getData().add(new XYChart.Data<>("Línea A", 220));
        serieLineas.getData().add(new XYChart.Data<>("Línea B", 170));
        serieLineas.getData().add(new XYChart.Data<>("Línea C", 300));

        chart.getData().add(serieLineas);
    }

    private void initLineChartPromedioUsuarios() {
        @SuppressWarnings("unchecked")
        LineChart<String, Number> chart = (LineChart<String, Number>) lineChartPromedioUsuarios;
        chart.getData().clear();

        XYChart.Series<String, Number> seriePromedio = new XYChart.Series<>();
        seriePromedio.setName("Promedio de pasajeros por autobús (hora punta)");

        seriePromedio.getData().add(new XYChart.Data<>("Línea A", 35));
        seriePromedio.getData().add(new XYChart.Data<>("Línea B", 28));
        seriePromedio.getData().add(new XYChart.Data<>("Línea C", 40));
        seriePromedio.getData().add(new XYChart.Data<>("Línea D", 30));

        chart.getData().add(seriePromedio);
    }

    private void initLineChartTendencias() {
        @SuppressWarnings("unchecked")
        LineChart<String, Number> chart = (LineChart<String, Number>) lineChartTendencias;
        chart.getData().clear();

        // Serie de ejemplo para tendencia mensual
        XYChart.Series<String, Number> serieMensual = new XYChart.Series<>();
        serieMensual.setName("Tendencia Mensual");

        // Meses con valores ficticios
        serieMensual.getData().add(new XYChart.Data<>("Ene", 500));
        serieMensual.getData().add(new XYChart.Data<>("Feb", 480));
        serieMensual.getData().add(new XYChart.Data<>("Mar", 520));
        serieMensual.getData().add(new XYChart.Data<>("Abr", 550));
        serieMensual.getData().add(new XYChart.Data<>("May", 600));
        serieMensual.getData().add(new XYChart.Data<>("Jun", 650));

        chart.getData().add(serieMensual);
    }

    private void initBarChartDiasActividad() {
        @SuppressWarnings("unchecked")
        BarChart<String, Number> chart = (BarChart<String, Number>) barChartDiasActividad;
        chart.getData().clear();

        XYChart.Series<String, Number> serieDias = new XYChart.Series<>();
        serieDias.setName("Pasajeros por día");

        // Días de la semana
        serieDias.getData().add(new XYChart.Data<>("Lunes", 160));
        serieDias.getData().add(new XYChart.Data<>("Martes", 140));
        serieDias.getData().add(new XYChart.Data<>("Miércoles", 200));
        serieDias.getData().add(new XYChart.Data<>("Jueves", 180));
        serieDias.getData().add(new XYChart.Data<>("Viernes", 250));
        serieDias.getData().add(new XYChart.Data<>("Sábado", 90));
        serieDias.getData().add(new XYChart.Data<>("Domingo", 70));

        chart.getData().add(serieDias);
    }

    private void initBarChartCO2() {
        @SuppressWarnings("unchecked")
        BarChart<String, Number> chart = (BarChart<String, Number>) barChartCO2;
        chart.getData().clear();

        XYChart.Series<String, Number> serieCO2 = new XYChart.Series<>();
        serieCO2.setName("Reducción de CO2 (kg/día)");

        serieCO2.getData().add(new XYChart.Data<>("Línea A", 45));
        serieCO2.getData().add(new XYChart.Data<>("Línea B", 30));
        serieCO2.getData().add(new XYChart.Data<>("Línea C", 60));

        chart.getData().add(serieCO2);
    }

    private void initLineChartCombustible() {
        @SuppressWarnings("unchecked")
        LineChart<String, Number> chart = (LineChart<String, Number>) lineChartCombustible;
        chart.getData().clear();

        XYChart.Series<String, Number> serieCombustible = new XYChart.Series<>();
        serieCombustible.setName("Consumo (L/100km)");

        // Ejemplo cada mes
        serieCombustible.getData().add(new XYChart.Data<>("Enero", 30));
        serieCombustible.getData().add(new XYChart.Data<>("Febrero", 28));
        serieCombustible.getData().add(new XYChart.Data<>("Marzo", 32));
        serieCombustible.getData().add(new XYChart.Data<>("Abril", 31));

        chart.getData().add(serieCombustible);
    }

    private void initBarChartComparativas() {
        @SuppressWarnings("unchecked")
        BarChart<String, Number> chart = (BarChart<String, Number>) barChartComparativas;
        chart.getData().clear();

        // Suponemos que comparamos ocupación y puntualidad
        XYChart.Series<String, Number> serieOcupacion = new XYChart.Series<>();
        serieOcupacion.setName("Ocupación (%)");
        serieOcupacion.getData().add(new XYChart.Data<>("Línea A", 80));
        serieOcupacion.getData().add(new XYChart.Data<>("Línea B", 65));
        serieOcupacion.getData().add(new XYChart.Data<>("Línea C", 90));

        XYChart.Series<String, Number> seriePuntualidad = new XYChart.Series<>();
        seriePuntualidad.setName("Puntualidad (%)");
        seriePuntualidad.getData().add(new XYChart.Data<>("Línea A", 90));
        seriePuntualidad.getData().add(new XYChart.Data<>("Línea B", 85));
        seriePuntualidad.getData().add(new XYChart.Data<>("Línea C", 95));

        chart.getData().addAll(serieOcupacion, seriePuntualidad);
    }

    private void initLineChartEvolucion() {
        @SuppressWarnings("unchecked")
        LineChart<String, Number> chart = (LineChart<String, Number>) lineChartEvolucion;
        chart.getData().clear();

        XYChart.Series<String, Number> serie2024 = new XYChart.Series<>();
        serie2024.setName("2024");

        XYChart.Series<String, Number> serie2025 = new XYChart.Series<>();
        serie2025.setName("2025");

        // Meses con valores ficticios
        serie2024.getData().add(new XYChart.Data<>("Ene", 400));
        serie2024.getData().add(new XYChart.Data<>("Feb", 420));
        serie2024.getData().add(new XYChart.Data<>("Mar", 450));
        serie2024.getData().add(new XYChart.Data<>("Abr", 480));

        serie2025.getData().add(new XYChart.Data<>("Ene", 450));
        serie2025.getData().add(new XYChart.Data<>("Feb", 410));
        serie2025.getData().add(new XYChart.Data<>("Mar", 480));
        serie2025.getData().add(new XYChart.Data<>("Abr", 500));

        chart.getData().addAll(serie2024, serie2025);
    }
}
