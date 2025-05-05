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
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import javax.swing.*;
import java.io.IOException;

public class editarPerfilController {

    @FXML
    private TextField contrasenatext;

    @FXML
    private Label contraseñalbl;

    @FXML
    private Label correolbl;

    @FXML
    private TextField correotxt;

    @FXML
    private ImageView imagenLogo;

    @FXML
    private ComboBox<String> jcombo;

    @FXML
    private Label lblInfo;

    @FXML
    private Label lblNombreYApellidos;

    @FXML
    private TextField nombreyapetext;

    @FXML
    private Button registrarsebutton;

    @FXML
    private Label usuariolbl;

    @FXML
    private TextField usuariotext;

    @FXML
    private Label warninglbl2;
    @FXML
    private Button registrarsebutton1;

    private UsuarioGlobal a;
    private HelloApplication h;
    private ConexionBBDD c;
    public void setUsuarioGlobal(UsuarioGlobal b,ConexionBBDD base) {
        a = b;
        this.c =base;
    }
    @FXML
    void initialize() {
        jcombo.getItems().addAll("Pasajero", "Conductor", "Gestor");
    }
    @FXML
    void realizarCambios(ActionEvent event) {
        // Obtener los valores ingresados
        String usuario = this.usuariotext.getText();
        String password = this.contrasenatext.getText();
        String nombreyape = this.nombreyapetext.getText();
        String correo = this.correotxt.getText();
        String rol = this.jcombo.getValue();

        // Validar campos vacíos
        if (usuario.isEmpty() && password.isEmpty() && nombreyape.isEmpty() && correo.isEmpty() && rol == null) {
            this.warninglbl2.setText("Por favor, introduce lo que desees cambiar");
            return;
        }

        this.warninglbl2.setText(""); // Limpiar mensajes de error previos

        try {
            ConexionBBDD conexion = new ConexionBBDD();
            // Obtener el ID del usuario que está intentando modificar su perfil
            int idUsuario = conexion.obtenerIdUsuario(this.a.getUsuario());
            if (idUsuario == -1) { // Si no se encuentra el usuario
                this.warninglbl2.setText("Error: Usuario no encontrado en la base de datos");
                return;
            }

            // Verificar si el usuario o correo ya existen (excepto el propio usuario)
            boolean existeCorreo = conexion.correoExiste(correo);
            boolean existeUsuario = conexion.usuarioExiste(usuario);

            if (existeCorreo) {
                this.warninglbl2.setText("Correo ya existente");
                return;
            }

            if (existeUsuario) {
                this.warninglbl2.setText("Usuario ya existente");
                return;
            }

            // Actualizar los campos en la base de datos
            boolean cambiosRealizados = false;

            if (!password.isEmpty()) {
                conexion.actualizarContraseñaLogin(idUsuario, password);
                cambiosRealizados = true;
            }
            if (!correo.isEmpty()) {
                conexion.actualizarCampoUsuario(idUsuario, "correo", correo);
                cambiosRealizados = true;
            }
            if (!nombreyape.isEmpty()) {
                conexion.actualizarCampoUsuario(idUsuario, "nombre", nombreyape);
                cambiosRealizados = true;
            }
            if (rol != null) {
                conexion.actualizarCampoUsuario(idUsuario, "rol", rol);
                cambiosRealizados = true;
            }
            if (!usuario.isEmpty()) {
                conexion.actualizarCampoUsuario(idUsuario, "usuario", usuario);
                cambiosRealizados = true;
            }

            if (cambiosRealizados) {
                // Mostrar mensaje de confirmación
                JOptionPane.showMessageDialog(null, "Has editado el perfil correctamente.");

                // Cargar la vista de perfil
                FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Vista/ver-perfil.fxml"));
                VerPerfilController controladorLogin = new VerPerfilController();
                controladorLogin.setUsuarioGlobal(this.a, c);
                fxmlLoader.setController(controladorLogin);

                Parent root = fxmlLoader.load();
                Stage stage = new Stage();
                stage.setScene(new Scene(root));
                stage.show();

                // Cerrar la ventana actual
                Stage ventanaActual = (Stage) ((Node) event.getSource()).getScene().getWindow();
                ventanaActual.close();
            } else {
                this.warninglbl2.setText("No se realizaron cambios.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error al realizar los cambios en el perfil.", e);
        }
    }
    @FXML
    void regresarVerPerfil(ActionEvent event) {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Vista/ver-perfil.fxml"));
        VerPerfilController controladorLogin = new VerPerfilController();
        controladorLogin.setUsuarioGlobal(this.a, c);
        fxmlLoader.setController(controladorLogin);
        Parent root = null;
        try {
            root = fxmlLoader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        Stage stage = new Stage();
        stage.setScene(new Scene(root));
        stage.show();

        // Cierra la ventana actual
        Stage ventanaActual = (Stage) ((Node) event.getSource()).getScene().getWindow();
        ventanaActual.close();
    }

}
