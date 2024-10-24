module com.example.cityflow {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.cityflow to javafx.fxml;
    exports com.example.cityflow;
}