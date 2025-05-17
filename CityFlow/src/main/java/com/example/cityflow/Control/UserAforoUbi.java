package com.example.cityflow.Control;
import com.example.cityflow.Modelo.Bus;
import com.example.cityflow.Modelo.Coordenadas;
import com.sothawo.mapjfx.Coordinate;
import com.sothawo.mapjfx.MapType;
import com.sothawo.mapjfx.MapView;
import com.sothawo.mapjfx.Marker;
import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.sql.*;
import java.util.Timer;
import java.util.TimerTask;
import javafx.application.Platform;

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

    private final Timer timer = new Timer(true); // Daemon


    private static final String DB_URL = "jdbc:mariadb://195.235.211.197/pii2_Cityflow";
    private static final String DB_USER = "pii2_Cityflow";
    private static final String DB_PASS = "secure_password";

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
        Coordenadas coordBus1 = obtenerUltimaCoordenadaDe("BUS-1");
        Coordenadas coordBus2 = obtenerUltimaCoordenadaDe("BUS-2");

        listaBuses.add(new Bus("BUS-1", coordBus1.getLatitud(), coordBus1.getLongitud(), 0, 50));
        listaBuses.add(new Bus("BUS-2", coordBus2.getLatitud(), coordBus2.getLongitud(), 0, 50));
        listaBuses.add(new Bus("BUS-3", coordBus2.getLatitud(), coordBus2.getLongitud(), 0, 50));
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

        lineChoiceBox.getItems().addAll(listaBuses);
        lineChoiceBox.getSelectionModel().select(busConNombre("BUS-1"));
        // seleccionar el 1º
        // 3) Listener al seleccionar un bus
        lineChoiceBox.getSelectionModel().selectedItemProperty().addListener((observable, oldBus, newBus) -> {
            if (newBus != null) {
                // Llamar a método que centra el mapa, pone marcador, etc.
                mostrarBusSeleccionado(newBus);
            }
        });
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                Platform.runLater(() -> actualizarAforosDesdeBD());
            }
        }, 0, 3000); // cada 3 segundos

        // lineChoiceBox.getSelectionModel().selectFirst(); // si quieres preseleccionar el 1º

        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                Platform.runLater(() -> {
                    actualizarCoordenadasDesdeBD();
                    actualizarAforosDesdeBD();
                });
            }
        }, 0, 3000);

    }

    private Bus busConNombre(String nombre) {
        for (Bus b : listaBuses) {
            if (b.getNombre().equalsIgnoreCase(nombre)) return b;
        }
        return null;
    }
    private void actualizarAforosDesdeBD() {
        String sql = "SELECT s.matricula AS busNombre, SUM(h.dato) AS totalPersonas " +
                "FROM historicodatosnum h " +
                "JOIN sensor s ON h.id_sensor = s.id_sensor " +
                "WHERE s.tipo = 'ultrasonico' " +
                "AND h.latitud IS NULL AND h.longitud IS NULL " +
                "AND h.timestamp >= NOW() - INTERVAL 30 MINUTE " +
                "GROUP BY s.matricula";

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String busNombre = rs.getString("busNombre");
                int totalPersonas = rs.getInt("totalPersonas");

                for (Bus bus : listaBuses) {
                    if (bus.getNombre().equalsIgnoreCase(busNombre)) {
                        bus.setCurrentPassengers(totalPersonas);
                    }
                }
            }

            Bus seleccionado = lineChoiceBox.getValue();
            if (seleccionado != null) {
                mostrarBusSeleccionado(seleccionado);
            }

        } catch (SQLException e) {
            System.err.println("Error accediendo a la base de datos: " + e.getMessage());
        }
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

    private Coordenadas obtenerUltimaCoordenadaDe(String nombreBus) {
        String sql = """
        SELECT h.latitud, h.longitud
        FROM historicodatosnum h
        JOIN sensor s ON h.id_sensor = s.id_sensor
        WHERE s.matricula = ? AND h.latitud IS NOT NULL AND h.longitud IS NOT NULL
        ORDER BY h.timestamp DESC
        LIMIT 1
    """;

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nombreBus);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    double lat = rs.getDouble("latitud");
                    double lon = rs.getDouble("longitud");
                    return new Coordenadas(lat, lon);
                }
            }

        } catch (SQLException e) {
            System.err.println("Error obteniendo última coordenada de " + nombreBus + ": " + e.getMessage());
        }

        // Si no encuentra, devuelve coordenada por defecto (Madrid)
        return new Coordenadas(40.4168, -3.7038);
    }

    private void actualizarCoordenadasDesdeBD() {
        String sql = """
        SELECT s.matricula, h.latitud, h.longitud
        FROM historicodatosnum h
        JOIN sensor s ON h.id_sensor = s.id_sensor
        JOIN (
            SELECT s2.matricula, MAX(h2.timestamp) AS ultima_fecha
            FROM historicodatosnum h2
            JOIN sensor s2 ON h2.id_sensor = s2.id_sensor
            WHERE s2.matricula IN ('BUS-1', 'BUS-2')
              AND h2.latitud IS NOT NULL AND h2.longitud IS NOT NULL
            GROUP BY s2.matricula
        ) ultimos
        ON s.matricula = ultimos.matricula AND h.timestamp = ultimos.ultima_fecha
    """;

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String nombre = rs.getString("matricula");
                double lat = rs.getDouble("latitud");
                double lon = rs.getDouble("longitud");

                for (Bus bus : listaBuses) {
                    if (bus.getNombre().equalsIgnoreCase(nombre)) {
                        bus.setLatitude(lat);
                        bus.setLongitude(lon);

                        if (bus.equals(lineChoiceBox.getValue())) {
                            mostrarBusSeleccionado(bus);
                        }
                    }
                }
            }

        } catch (SQLException e) {
            System.err.println("Error actualizando coordenadas: " + e.getMessage());
        }
    }






}
