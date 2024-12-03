module com.example.cityflow {
    requires javafx.controls;
    requires javafx.graphics;
    requires javafx.fxml;
    requires com.jfoenix;
    requires com.google.gson;
    requires java.desktop;

    opens com.example.cityflow to javafx.fxml,javafx.graphics,com.google.gson;
    exports com.example.cityflow;
    exports com.example.cityflow.Control;
    opens com.example.cityflow.Control to javafx.fxml,javafx.graphics,java.desktop, com.google.gson;
    exports com.example.cityflow.Modelo;
    opens com.example.cityflow.Modelo to javafx.fxml,javafx.graphics,com.google.gson;
}