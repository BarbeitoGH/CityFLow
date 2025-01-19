package com.example.cityflow.Control;
import com.example.cityflow.*;
import com.example.cityflow.Modelo.Bus;
import com.sothawo.mapjfx.Coordinate;
import com.sothawo.mapjfx.MapType;
import com.sothawo.mapjfx.MapView;
import com.sothawo.mapjfx.Marker;
import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class UserAforoUbi {

    @FXML
    private Label lbl;

    // Cambiado de ChoiceBox<?> a ChoiceBox<Bus>
    @FXML
    private ChoiceBox<Bus> lineChoiceBox;

    @FXML
    private MapView mapa;

    @FXML
    private ProgressBar progressBar;

    // Aquí guardas marcadores actuales, si tu MapView no soporta getMarkers()
    private final List<Marker> markersActivos = new ArrayList<>();

    private List<Bus> listaBuses = new ArrayList<>();
    private static final Random RANDOM = new Random();
    private boolean marcadoresAgregados = false;

    // Ejemplo de método para generar random 0..maxValue-1
    private static int getRandomInt(int maxValue) {
        return RANDOM.nextInt(maxValue);
    }

    @FXML
    void initialize() {

        // Inicializa el MapView
        mapa.initialize(com.sothawo.mapjfx.Configuration.builder().showZoomControls(true).build());
        mapa.setMapType(MapType.OSM);
        mapa.setCenter(new Coordinate(40.4168, -3.7038)); // Madrid
        mapa.setZoom(12);

        mapa.initializedProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal && !marcadoresAgregados) {
                // Podrías cargar marcadores globales aquí...
                marcadoresAgregados = true;
            }
        });

        // 1) Crea lista de autobuses
        // NOTA: Necesitas un objeto Coordenadas c = new Coordenadas();
        // o la clase con tus métodos de lat/lon. Ejemplo:
        Coordenadas c = new Coordenadas();
        listaBuses.add(new Bus("Seleccione un Bus", c.getLatitudMadrid(), c.getLongitudMadrid(), getRandomInt(50), 50));
        listaBuses.add(new Bus("Bus 518 - Línea 1", c.getLatitudMadrid(), c.getLongitudMadrid(), getRandomInt(50), 50));
        listaBuses.add(new Bus("Bus 519 - Línea 2", c.getLatitudMadrid(), c.getLongitudMadrid(), getRandomInt(30), 30));
        listaBuses.add(new Bus("Bus 510A - Línea 3", c.getLatitudMadrid(), c.getLongitudMadrid(), getRandomInt(40), 40));
        listaBuses.add(new Bus("Bus 510 - Línea 4", c.getLatitudMadrid(), c.getLongitudMadrid(), getRandomInt(50), 50));
        listaBuses.add(new Bus("Bus 569 - Línea 5", c.getLatitudMadrid(), c.getLongitudMadrid(), getRandomInt(30), 30));
        // 2) Agregar los buses al ChoiceBox
        lineChoiceBox.getItems().addAll(listaBuses);
        lineChoiceBox.getSelectionModel().selectFirst(); // seleccionar el 1º
        // 3) Listener al seleccionar un bus
        lineChoiceBox.getSelectionModel().selectedItemProperty().addListener((observable, oldBus, newBus) -> {
            if (newBus != null) {
                // Llamar a método que centra el mapa, pone marcador, etc.
                mostrarBusSeleccionado(newBus);
            }
        });

        // lineChoiceBox.getSelectionModel().selectFirst(); // si quieres preseleccionar el 1º
    }

    private void mostrarBusSeleccionado(Bus bus) {
        // Centrar el mapa en la posición del bus
        mapa.setCenter(new Coordinate(bus.getLatitude(), bus.getLongitude()));
        mapa.setZoom(14);

        // Quitar marcadores viejos y poner el nuevo
        colocarMarcadorBus(bus);

        // Mostrar aforo en la label
        String textoAforo = bus.getCurrentPassengers() + "/" + bus.getMaxCapacity();
        lbl.setText("Aforo: " + textoAforo);

        // Actualizar la barra de progreso
        double porcentaje = (double) bus.getCurrentPassengers() / bus.getMaxCapacity();
        progressBar.setProgress(porcentaje);
    }

    private void colocarMarcadorBus(Bus bus) {
        // Eliminar marcadores antiguos de la vista
        for (Marker m : markersActivos) {
            mapa.removeMarker(m);
        }
        markersActivos.clear();

        // Crear y añadir el nuevo marcador
        URL iconUrl = getClass().getResource("/Images/marker.png");
        if (iconUrl != null) {
            Marker customMarker = new Marker(iconUrl);
            customMarker.setPosition(new Coordinate(bus.getLatitude(), bus.getLongitude()));
            customMarker.setVisible(true);
            mapa.addMarker(customMarker);

            // Guardar en la lista de marcadores activos
            markersActivos.add(customMarker);
        }
    }



}
