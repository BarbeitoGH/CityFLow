package com.example.cityflow.Control;

import com.example.cityflow.HelloApplication;
import com.example.cityflow.Modelo.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import javafx.util.Callback;
import java.io.IOException;

public class VerSolicitudesController {

    // Tabla de Incidencias
    @FXML
    private TableView<Incidencia> tablaIncidencias;
    @FXML
    private TableColumn<Incidencia, String> colAsuntoInc;
    @FXML
    private TableColumn<Incidencia, String> colDescripcionInc;
    @FXML
    private TableColumn<Incidencia, String> colLineaInc;
    @FXML
    private TableColumn<Incidencia, Void> colEliminarInc; // Botón eliminar

    // Tabla de Sugerencias
    @FXML
    private TableView<Sugerencia> tablaSugerencias;
    @FXML
    private TableColumn<Sugerencia, String> colAsuntoSug;
    @FXML
    private TableColumn<Sugerencia, String> colDescripcionSug;
    @FXML
    private TableColumn<Sugerencia, Void> colEliminarSug; // Botón eliminar

    // Tabla de Peticiones
    @FXML
    private TableView<Peticion> tablaPeticiones;
    @FXML
    private TableColumn<Peticion, String> colLugarPet;
    @FXML
    private TableColumn<Peticion, String> colMotivoPet;
    @FXML
    private TableColumn<Peticion, Void> colEliminarPet; // Botón eliminar



    private UsuarioGlobal usuario;
    private ConexionBBDD base;

    // Método para inyectar el usuario y la conexión
    public void setUsuarioGlobal(UsuarioGlobal usuario, ConexionBBDD base) {
        this.usuario = usuario;
        this.base = base;
    }

    @FXML
    public void initialize() {
        // Configurar columnas de Incidencias
        colAsuntoInc.setCellValueFactory(new PropertyValueFactory<>("asunto"));
        colDescripcionInc.setCellValueFactory(new PropertyValueFactory<>("descripcion"));
        colLineaInc.setCellValueFactory(new PropertyValueFactory<>("linea"));

        // Configurar columnas de Sugerencias
        colAsuntoSug.setCellValueFactory(new PropertyValueFactory<>("asunto"));
        colDescripcionSug.setCellValueFactory(new PropertyValueFactory<>("descripcion"));

        // Configurar columnas de Peticiones
        colLugarPet.setCellValueFactory(new PropertyValueFactory<>("lugar"));
        colMotivoPet.setCellValueFactory(new PropertyValueFactory<>("motivo"));

        // Configurar cell factories para los botones de eliminación
        configurarBotonEliminarIncidencias();
        configurarBotonEliminarSugerencias();
        configurarBotonEliminarPeticiones();
    }

    // Método para cargar las tablas con datos de la BBDD
    public void cargarTablas() {
        tablaIncidencias.setItems(base.listarIncidencias());
        tablaSugerencias.setItems(base.listarSugerencias());
        tablaPeticiones.setItems(base.listarPeticiones());
    }

    // Configurar botón "Eliminar" para Incidencias
    private void configurarBotonEliminarIncidencias() {
        Callback<TableColumn<Incidencia, Void>, TableCell<Incidencia, Void>> cellFactory = new Callback<>() {
            @Override
            public TableCell<Incidencia, Void> call(final TableColumn<Incidencia, Void> param) {
                final TableCell<Incidencia, Void> cell = new TableCell<>() {
                    private final Button btn = new Button("Eliminar");
                    {
                        btn.setOnAction((ActionEvent event) -> {
                            Incidencia incidencia = getTableView().getItems().get(getIndex());
                            boolean eliminado = base.eliminarIncidencia(incidencia.getIdSugerencia());
                            if (eliminado) {
                                cargarTablas();
                            }
                        });
                        btn.setStyle("-fx-background-color: #FF512F; -fx-text-fill: white;");
                    }
                    @Override
                    public void updateItem(Void item, boolean empty) {
                        super.updateItem(item, empty);
                        setGraphic(empty ? null : btn);
                    }
                };
                return cell;
            }
        };
        colEliminarInc.setCellFactory(cellFactory);
    }

    // Configurar botón "Eliminar" para Sugerencias
    private void configurarBotonEliminarSugerencias() {
        Callback<TableColumn<Sugerencia, Void>, TableCell<Sugerencia, Void>> cellFactory = new Callback<>() {
            @Override
            public TableCell<Sugerencia, Void> call(final TableColumn<Sugerencia, Void> param) {
                final TableCell<Sugerencia, Void> cell = new TableCell<>() {
                    private final Button btn = new Button("Eliminar");
                    {
                        btn.setOnAction((ActionEvent event) -> {
                            Sugerencia sugerencia = getTableView().getItems().get(getIndex());
                            boolean eliminado = base.eliminarSugerencia(sugerencia.getIdSugerencia());
                            if (eliminado) {
                                cargarTablas();
                            }
                        });
                        btn.setStyle("-fx-background-color: #FF512F; -fx-text-fill: white;");
                    }
                    @Override
                    public void updateItem(Void item, boolean empty) {
                        super.updateItem(item, empty);
                        setGraphic(empty ? null : btn);
                    }
                };
                return cell;
            }
        };
        colEliminarSug.setCellFactory(cellFactory);
    }

    // Configurar botón "Eliminar" para Peticiones
    private void configurarBotonEliminarPeticiones() {
        Callback<TableColumn<Peticion, Void>, TableCell<Peticion, Void>> cellFactory = new Callback<>() {
            @Override
            public TableCell<Peticion, Void> call(final TableColumn<Peticion, Void> param) {
                final TableCell<Peticion, Void> cell = new TableCell<>() {
                    private final Button btn = new Button("Eliminar");
                    {
                        btn.setOnAction((ActionEvent event) -> {
                            Peticion peticion = getTableView().getItems().get(getIndex());
                            boolean eliminado = base.eliminarPeticion(peticion.getIdPeticion());
                            if (eliminado) {
                                cargarTablas();
                            }
                        });
                        btn.setStyle("-fx-background-color: #FF512F; -fx-text-fill: white;");
                    }
                    @Override
                    public void updateItem(Void item, boolean empty) {
                        super.updateItem(item, empty);
                        setGraphic(empty ? null : btn);
                    }
                };
                return cell;
            }
        };
        colEliminarPet.setCellFactory(cellFactory);
    }


}
