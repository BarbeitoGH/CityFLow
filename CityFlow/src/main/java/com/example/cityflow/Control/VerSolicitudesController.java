package com.example.cityflow.Control;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.awt.*;

public class VerSolicitudesController {

    @FXML
    private TableColumn<?, ?> colAsuntoInc;

    @FXML
    private TableColumn<?, ?> colAsuntoSug;

    @FXML
    private TableColumn<?, ?> colDescripcionInc;

    @FXML
    private TableColumn<?, ?> colDescripcionSug;

    @FXML
    private TableColumn<?, ?> colLineaInc;

    @FXML
    private TableColumn<?, ?> colLugarPet;

    @FXML
    private TableColumn<?, ?> colMotivoPet;

    @FXML
    private TableView<?> tablaIncidencias;

    @FXML
    private TableView<?> tablaPeticiones;

    @FXML
    private TableView<?> tablaSugerencias;
    @FXML
    private Button hh;
    @FXML
    void onCerrarVentana(ActionEvent event) {
        System.out.println("hola");
    }

}
