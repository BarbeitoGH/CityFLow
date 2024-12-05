package com.example.cityflow.Control;
import com.example.cityflow.Modelo.LineaAutobus;
import com.jfoenix.controls.JFXHamburger;
import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.ArrayList;

public class UsuarioVerRutaController{
@FXML
private ChoiceBox<String> lineChoiceBox;

@FXML
private JFXHamburger hamburger;

@FXML
private ImageView imagenes;
    @FXML
    private ImageView imagenes2;


private ArrayList<LineaAutobus> lineas;
    private ArrayList<LineaAutobus> lineas2;
    @FXML
    void initialize() {
        lineChoiceBox.getItems().add("Seleccione una línea...");
        // Inicializa las listas de líneas
        lineas = new ArrayList<>();
        lineas.add(new LineaAutobus("Linea 1", "/Images/AM-PM.jpeg"));
        lineas.add(new LineaAutobus("Linea 2", "/Images/B-P.jpeg"));
        lineas.add(new LineaAutobus("Linea 3", "/Images/CC-PE.jpeg"));
        lineas.add(new LineaAutobus("Linea 4", "/Images/SF-E.jpeg"));
        lineas.add(new LineaAutobus("Linea 5", "/Images/T-A.jpeg"));



        lineas2 = new ArrayList<>();
        lineas2.add(new LineaAutobus("Linea 1", "/Images/AM-PM-L.jpeg"));
        lineas2.add(new LineaAutobus("Linea 2", "/Images/B-P-L.jpeg"));
        lineas2.add(new LineaAutobus("Linea 3", "/Images/CC-PE-L.jpeg"));
        lineas2.add(new LineaAutobus("Linea 4", "/Images/SF-E-L.jpeg"));
        lineas2.add(new LineaAutobus("Linea 5", "/Images/T-A-L.jpeg"));
        lineChoiceBox.getSelectionModel().selectFirst();
        // Agrega los nombres de las líneas al ChoiceBox
        for (LineaAutobus linea : lineas) {
            lineChoiceBox.getItems().add(linea.getNombre());
        }

        // Configura el listener para detectar cambios en la selección
        lineChoiceBox.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null && !newValue.equals("Seleccione una línea...")) {
                // Actualiza las imágenes según la selección
                actualizarImagenes(newValue);
            }
        });
    }
    private void actualizarImagenes(String nuevaLinea) {
        // Busca en la primera lista y actualiza la primera imagen
        for (LineaAutobus linea : lineas) {
            if (linea.getNombre().equals(nuevaLinea)) {
                imagenes.setImage(new Image(getClass().getResource(linea.getRutaImagen()).toExternalForm()));
                break;
            }
        }

        // Busca en la segunda lista y actualiza la segunda imagen
        for (LineaAutobus linea : lineas2) {
            if (linea.getNombre().equals(nuevaLinea)) {
                imagenes2.setImage(new Image(getClass().getResource(linea.getRutaImagen()).toExternalForm()));
                break;
            }
        }
    }
}