package com.example.cityflow.Modelo;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

/**
 * Clase genérica para enviar consultas a diferentes servicios Python (Flask).
 */
public class PythonIntegration {

    private static final HttpClient CLIENT = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(5))
            .build();

    private PythonIntegration() { /* utility class */ }

    public static String chatWithAgent(String query, String endpointUrl) {
        try {
            String payload = "{\"query\":\"" + escape(query) + "\"}";
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(endpointUrl))
                    .header("Content-Type", "application/json")
                    .timeout(Duration.ofSeconds(15))
                    .POST(HttpRequest.BodyPublishers.ofString(payload))
                    .build();

            HttpResponse<String> resp = CLIENT.send(request, HttpResponse.BodyHandlers.ofString());

            return resp.statusCode() == 200
                    ? resp.body()
                    : "(error " + resp.statusCode() + ")";
        } catch (Exception ex) {
            ex.printStackTrace();
            return "(error de conexión)";
        }
    }

    private static String escape(String s) {
        return s.replace("\\", "\\\\")
                .replace("\"", "\\\"");
    }
}
