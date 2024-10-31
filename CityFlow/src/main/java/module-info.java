module com.example.cityflow {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.jfoenix;
    requires com.google.gson;

    opens com.example.cityflow to javafx.fxml;
    exports com.example.cityflow;
}