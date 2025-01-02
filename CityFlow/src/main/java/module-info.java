module com.example.cityflow {
    requires javafx.controls;
    requires javafx.fxml;

    requires com.jfoenix;
    requires com.google.gson;
    requires java.desktop;
    requires jdk.nio.mapmode;
    requires org.slf4j;
    requires com.sothawo.mapjfx;

    opens com.example.cityflow to javafx.fxml, com.google.gson;
    exports com.example.cityflow;
    exports com.example.cityflow.Control;
    opens com.example.cityflow.Control to javafx.fxml, com.google.gson;
    exports com.example.cityflow.Modelo;
    opens com.example.cityflow.Modelo to javafx.fxml, com.google.gson;
}
