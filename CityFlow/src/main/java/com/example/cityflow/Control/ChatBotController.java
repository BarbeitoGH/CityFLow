package com.example.cityflow.Control;

import com.example.cityflow.Modelo.PythonIntegration;
import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Controlador para chatbot.fxml
 * Muestra cada mensaje en una “burbuja” dentro de un VBox.
 */
public class ChatBotController {

    /* ======= FXML ======= */
    @FXML private VBox       messagesBox;   // contenedor vertical de mensajes
    @FXML private ScrollPane scrollPane;    // scroll que envuelve al VBox
    @FXML private TextField  inputField;    // campo de entrada

    /* ======= Inicialización ======= */
    @FXML
    private void initialize() {
        // Auto‑scroll al fondo cada vez que crece el VBox
        messagesBox.heightProperty().addListener((obs, oldVal, newVal) ->
                scrollPane.setVvalue(1.0));
    }

    /* ======= Enviar mensaje ======= */
    @FXML
    private void handleSend() {
        String userMsg = inputField.getText().trim();
        if (userMsg.isEmpty()) return;

        addMessage(userMsg, MessageType.USER);   // burbuja del usuario
        inputField.clear();

        // Llamada asíncrona a Python
        Task<String> task = new Task<>() {
            @Override protected String call() {
                return PythonIntegration.chatWithAgent(userMsg, "http://localhost:5000/chat");
            }
        };
        task.setOnSucceeded(e -> addMessage(task.getValue(), MessageType.BOT));
        task.setOnFailed   (e -> addMessage("(error de conexión)", MessageType.BOT));

        new Thread(task, "Python‑Chat‑Thread").start();
    }

    /* ======= Construye la burbuja y la añade al VBox ======= */
    private enum MessageType { USER, BOT }

    private void addMessage(String content, MessageType type) {
        HBox row = new HBox();
        row.getStyleClass().addAll("message-row",
                type == MessageType.USER ? "user" : "bot");

        Label bubble = new Label(content);
        bubble.setWrapText(true);
        bubble.getStyleClass().addAll("bubble",
                type == MessageType.USER ? "user" : "bot");

        // Si quisieras avatares, añádelos aquí (ImageView) antes del bubble
        row.getChildren().add(bubble);

        Platform.runLater(() -> messagesBox.getChildren().add(row));
    }

    /* ======= Botones de la barra superior ======= */
    @FXML
    private void minimize(ActionEvent e) {
        Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
        stage.setIconified(true);
    }

    @FXML
    private void close(ActionEvent e) {
        Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
        stage.close();
    }
}
