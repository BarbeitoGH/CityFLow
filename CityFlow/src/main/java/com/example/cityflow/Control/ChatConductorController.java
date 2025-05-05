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
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ChatConductorController {

    @FXML private ImageView  avatarImage;
    @FXML private HBox       titleBar;
    @FXML private VBox       messagesBox;
    @FXML private ScrollPane scrollPane;
    @FXML private TextField  inputField;
    @FXML private HBox       inputBar;

    @FXML
    private void initialize() {
        // Auto‑scroll al fondo
        messagesBox.heightProperty().addListener((obs, o, n) ->
                scrollPane.setVvalue(1.0)
        );
    }

    @FXML
    void handleSend(ActionEvent event) {
        String msg = inputField.getText().trim();
        if (msg.isEmpty()) return;

        addMessage(msg, MessageType.USER);
        inputField.clear();

        Task<String> task = new Task<>() {
            @Override
            protected String call() {
                // Llamada al backend de conductores
                return PythonIntegration.chatWithAgent(msg, "http://localhost:5002/trafficdb");
            }
        };
        task.setOnSucceeded(e -> addMessage(task.getValue(), MessageType.BOT));
        task.setOnFailed   (e -> addMessage("(error de conexión)", MessageType.BOT));

        new Thread(task, "Driver-Chat-Thread").start();
    }

    private enum MessageType { USER, BOT }

    private void addMessage(String content, MessageType type) {
        HBox row = new HBox();
        row.getStyleClass().addAll("message-row",
                type == MessageType.USER ? "user" : "bot"
        );

        Label bubble = new Label(content);
        bubble.setWrapText(true);
        bubble.getStyleClass().addAll("bubble",
                type == MessageType.USER ? "user" : "bot"
        );
        row.getChildren().add(bubble);

        Platform.runLater(() -> messagesBox.getChildren().add(row));
    }

    @FXML
    private void minimize(ActionEvent e) {
        Stage stage = (Stage)((Node)e.getSource()).getScene().getWindow();
        stage.setIconified(true);
    }

    @FXML
    private void close(ActionEvent e) {
        Stage stage = (Stage)((Node)e.getSource()).getScene().getWindow();
        stage.close();
    }
}
