package com.example.cityflow.Control;

import com.example.cityflow.Modelo.ConexionBBDD;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

/**
 * Micro-servidor HTTP que escucha <code>POST http://localhost:9090/gesto</code>
 * y registra la incidencia en la base de datos.
 */
public final class GestureEndpoint {

    private static final int PORT = 9090;      // ↔ ALERT_URL del script Python
    private static HttpServer server;

    /** Arranca el endpoint (idempotente: si ya está iniciado no hace nada). */
    public static void start(ConexionBBDD db, int idConductor) throws IOException {
        if (server != null) return;          // ya estaba activo

        server = HttpServer.create(new InetSocketAddress(PORT), 0);
        server.createContext("/gesto", exchange -> {
            if (!"POST".equalsIgnoreCase(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(405, -1);   // Method Not Allowed
                return;
            }

            // ── Registrar incidencia ───────────────────────────────────────


            db.setId(idConductor);
            db.realizarSugerencia(idConductor, "null", "Señal de emergencia (gesto)", "Conductor ha activado la señal de emergencia");


            db.setId(idConductor);
            db.agregarSugerencia("null",
                    "Señal de emergencia (gesto)",
                    "Conductor ha activado la señal de emergencia");


            // ── Responder OK ────────────────────────────────────────────────
            byte[] body = "{\"status\":\"ok\"}".getBytes();
            exchange.sendResponseHeaders(200, body.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(body);
            }
        });

        server.start();
        System.out.println("🖐  Gesture endpoint ON (" + PORT + ')');
    }

    /** Detiene el servidor (por si cierras la sesión del conductor). */
    public static void stop() {
        if (server != null) server.stop(0);
        server = null;
    }

    private GestureEndpoint() { /* utilitaria */ }
}
