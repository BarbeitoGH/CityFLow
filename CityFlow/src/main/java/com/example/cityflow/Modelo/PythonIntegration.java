package com.example.cityflow.Modelo;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

/**
 * Utilidad para integrar servicios Python (Flask/FastAPI).
 */
public final class PythonIntegration {

    private static final HttpClient CLIENT = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(5))
            .build();

    private PythonIntegration() { /* clase utilitaria: no instanciable */ }

    /* =========================================================
     *  1) Método original: envuelve la petición en {"query": "..."}
     *     (sigue disponible por compatibilidad).
     * ========================================================= */
    public static String chatWithAgent(String query, String endpointUrl) {
        try {
            String payload = "{\"query\":\"" + escape(query) + "\"}";
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(endpointUrl))
                    .header("Content-Type", "application/json")
                    .timeout(Duration.ofSeconds(15))
                    .POST(HttpRequest.BodyPublishers.ofString(payload))
                    .build();

            HttpResponse<String> resp =
                    CLIENT.send(request, HttpResponse.BodyHandlers.ofString());

            return resp.statusCode() == 200
                    ? resp.body()
                    : "(error " + resp.statusCode() + ")";
        } catch (Exception ex) {
            ex.printStackTrace();
            return "(error de conexión)";
        }
    }

    /* =========================================================
     *  2) Nuevo método: envía el JSON tal cual sin envoltorios.
     *     Lo usa PrediccionController para /predecir.
     * ========================================================= */
    public static String postJson(String json, String endpointUrl) {
        try {
            HttpRequest req = HttpRequest.newBuilder()
                    .uri(URI.create(endpointUrl))
                    .header("Content-Type", "application/json")
                    .timeout(Duration.ofSeconds(15))
                    .POST(HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpResponse<String> resp =
                    CLIENT.send(req, HttpResponse.BodyHandlers.ofString());

            return resp.body();          // devolvemos siempre el cuerpo; el controlador decide qué hacer
        } catch (Exception ex) {
            ex.printStackTrace();
            return "";
        }
    }

    /* ---------------------------------------------------------
     * Helper para escapar comillas y barras invertidas.
     * --------------------------------------------------------- */
    private static String escape(String s) {
        return s.replace("\\", "\\\\")
                .replace("\"", "\\\"");
    }
}
