module com.example.cityflow {
    requires javafx.fxml;
    requires com.jfoenix;
    requires com.google.gson;
    requires com.sothawo.mapjfx;
    requires javafx.controls;
    requires java.desktop;
    requires java.net.http;
    requires jdk.httpserver;

    opens com.example.cityflow to javafx.fxml, com.google.gson;
    exports com.example.cityflow;
    exports com.example.cityflow.Control;
    opens com.example.cityflow.Control to javafx.fxml, com.google.gson, com.sothawo.mapjfx;
    exports com.example.cityflow.Modelo;
    opens com.example.cityflow.Modelo to com.google.gson, com.sothawo.mapjfx, javafx.fxml;
}