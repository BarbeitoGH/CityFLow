package com.example.cityflow.Control;

import com.example.cityflow.Modelo.ConexionBBDD;
import com.example.cityflow.Modelo.UsuarioGlobal;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

public class ChatSoporteControllerDividida {

    @FXML
    private ListView<String> listViewMensajes; // ListView para mostrar los mensajes

    @FXML
    private TextField textFieldMensaje; // Campo de texto para escribir mensajes

    @FXML
    private Button btnEnviar; // Botón para enviar mensajes

    private UsuarioGlobal usuarioActual; // Usuario que está usando la aplicación
    private ConexionBBDD baseDeDatos; // Conexión a la base de datos
    private int usuarioIdSeleccionado; // ID del destinatario del chat

    /**
     * Configura el usuario actual y la conexión a la base de datos.
     *
     * @param usuario El usuario que está usando la aplicación.
     * @param base    La conexión a la base de datos.
     */
    public void setUsuarioGlobal(UsuarioGlobal usuario, ConexionBBDD base) {
        this.usuarioActual = usuario;
        this.baseDeDatos = base;
        cargarMensajes();
    }

    /**
     * Configura el ID del usuario con el que se va a chatear.
     *
     * @param usuarioId El ID del destinatario.
     */
    public void setUsuarioIdSeleccionado(int usuarioId) {
        this.usuarioIdSeleccionado = usuarioId;
    }

    /**
     * Carga los mensajes entre el usuario actual y el destinatario.
     */
    @FXML
    public void initialize() {
        // Cargar todos los mensajes al iniciar la ventana
        cargarMensajes();
    }

    private void cargarMensajes() {
        try {
            // Obtener el ID del usuario actual
            int usuarioGestorId = baseDeDatos.obtenerIdUsuario(usuarioActual.getUsuario());
            System.out.println("Cargando mensajes para el usuario ID: " + usuarioGestorId); // Depuración

            // Obtener todos los mensajes relevantes
            ObservableList<String> mensajes = baseDeDatos.obtenerMensajes(usuarioGestorId);

            // Imprimir los mensajes recuperados
            for (String mensaje : mensajes) {
                System.out.println("Mensaje: " + mensaje); // Depuración
            }

            // Cargar los mensajes en la lista
            listViewMensajes.getItems().setAll(mensajes);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Enviar un mensaje al destinatario.
     *
     * @param event El evento de clic en el botón "Enviar".
     */
    @FXML
    private void enviar(ActionEvent event) {
        try {
            // Obtener el ID del usuario actual
            int usuarioGestorId = baseDeDatos.obtenerIdUsuario(usuarioActual.getUsuario());

            // Obtener el mensaje del TextField
            String mensaje = textFieldMensaje.getText().trim();

            if (!mensaje.isEmpty()) {
                // Enviar mensaje al gestor asignado
                boolean enviado = baseDeDatos.enviarMensajeAUsuario(usuarioGestorId,this.usuarioIdSeleccionado,mensaje);
                if (enviado) {
                    // Mostrar el mensaje enviado en la lista
                    listViewMensajes.getItems().add("Yo: " + mensaje);

                    // Limpiar el campo de texto
                    textFieldMensaje.clear();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}