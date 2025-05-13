package com.example.cityflow.Control;

import com.example.cityflow.HelloApplication;
import com.example.cityflow.Modelo.ConexionBBDD;
import com.example.cityflow.Modelo.UsuarioGlobal;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.Stage;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.fxml.FXMLLoader;

import java.util.List;

public class ChatSoporteGestorController {

    @FXML
    private ListView<String> listViewUsuarios; // Lista de usuarios asignados al gestor

    private ConexionBBDD baseDeDatos; // Conexión a la base de datos
    private UsuarioGlobal gestorActual; // Información del gestor actual

    /**
     * Configura los datos del gestor actual y la conexión a la base de datos.
     *
     * @param gestor El gestor actual.
     * @param base   La conexión a la base de datos.
     */
    public void setDatos(UsuarioGlobal gestor, ConexionBBDD base) {
        this.gestorActual = gestor;
        this.baseDeDatos = base;
        cargarUsuariosAsignados();
    }


    /**
     * Carga la lista de usuarios asignados al gestor actual.
     */
    private void cargarUsuariosAsignados() {
        try {
            // Obtener el ID del gestor actual
            int gestorId = baseDeDatos.obtenerIdUsuario(gestorActual.getUsuario());
            System.out.println("Gestor ID: " + gestorId); // Depuración

            // Obtener los usuarios asignados al gestor desde la base de datos
            List<Integer> usuariosAsignados = baseDeDatos.obtenerUsuariosAsignados(gestorId);

            // Verificar si hay usuarios asignados
            if (usuariosAsignados.isEmpty()) {
                System.out.println("No hay usuarios asignados a este gestor.");
                return;
            }

            // Agregar los usuarios a la lista
            for (int usuarioId : usuariosAsignados) {
                String usuarioNombre = baseDeDatos.obtenerNombreUsuario(usuarioId);
                listViewUsuarios.getItems().add(usuarioNombre + " (ID: " + usuarioId + ")");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void abrirChat(ActionEvent event) {
        // Verificar si hay un usuario seleccionado
        String seleccion = listViewUsuarios.getSelectionModel().getSelectedItem();
        if (seleccion == null) {
            Alert alerta = new Alert(Alert.AlertType.WARNING);
            alerta.setTitle("Advertencia");
            alerta.setHeaderText(null);
            alerta.setContentText("Por favor, selecciona un usuario.");
            alerta.showAndWait();
            return;
        }

        // Extraer el ID del usuario seleccionado
        int usuarioId = Integer.parseInt(seleccion.split("\\(ID: ")[1].replace(")", ""));

        // Abrir la ventana de chat con el usuario seleccionado
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/cityflow/Vista/vistaChatSoporteDividida.fxml"));
            Parent root = loader.load();
            ChatSoporteControllerDividida controladorChat = loader.getController();
            controladorChat.setUsuarioIdSeleccionado(usuarioId); // Establecer el ID del usuario seleccionado
            controladorChat.setUsuarioGlobal(gestorActual, baseDeDatos); // Pasar datos del gestor y base de datos

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setTitle("Chat con Usuario");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}