package com.example.cityflow.Control;

import com.example.cityflow.HelloApplication;

import com.example.cityflow.Modelo.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;

import javafx.stage.Modality;
import javafx.stage.Stage;

import javax.swing.*;

import javafx.scene.input.MouseEvent;
import java.io.IOException;

import static javax.swing.JOptionPane.showInputDialog;


public class RegistroController {

    @FXML
    private Label warninglbl2;

    @FXML
    private Label contraseñalbl;

    @FXML
    private TextField contrasenatext;

    @FXML
    private Label lblCredenciales;

    @FXML
    private Label lblNombreApellidos;

    @FXML
    private TextField nombreyapetext;

    @FXML
    private Button registrarsebutton;

    @FXML
    private Label usuariolbl;

    @FXML
    private TextField usuariotext;
    @FXML
    private Label correolbl;

    @FXML
    private ComboBox<String> jcombo;
    @FXML
    private TextField correotxt;
    @FXML
    private Label regreso;

    private ConexionBBDD c = new ConexionBBDD();

    private HelloApplication h;
    private UsuarioGlobal u;
    GsonController g = new GsonController();

    @FXML
    void registrarse(ActionEvent event) {
        String usuario = this.usuariotext.getText().trim();
        String password = this.contrasenatext.getText().trim();
        String nombreyape = this.nombreyapetext.getText().trim();
        String correo = this.correotxt.getText().trim();
        String rol = this.jcombo.getValue();

        // Validar campos vacíos
        if (usuario.isEmpty() || password.isEmpty() || nombreyape.isEmpty() || correo.isEmpty() || rol == null) {
            this.warninglbl2.setText("Por favor, completa todos los campos.");
            return;
        }

        // Verificar si el usuario o correo ya existen
        if (c.usuarioExiste(usuario)) {
            this.warninglbl2.setText("El nombre de usuario ya está en uso.");
            return;
        }

        if (c.correoExiste(correo)) {
            this.warninglbl2.setText("El correo ya está en uso.");
            return;
        }

        // Intentar agregar el usuario
        boolean registrado = c.agregarUsuario(usuario, nombreyape, correo, rol, password);

        if (registrado) {
            JOptionPane.showMessageDialog(null, "Te has registrado correctamente.");
            this.warninglbl2.setText("");
            // Cambiar a la vista de inicio de sesión
            try {
                FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Vista/hello-view.fxml"));
                Parent root = fxmlLoader.load();
                Stage stage = new Stage();
                stage.setScene(new Scene(root));
                stage.show();

                // Cerrar ventana actual
                Stage ventanaActual = (Stage) usuariotext.getScene().getWindow();
                ventanaActual.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            this.warninglbl2.setText("Hubo un problema al registrarte. Inténtalo de nuevo.");
        }
    }

    @FXML
    void initialize() {
        jcombo.getItems().addAll("Pasajero", "Conductor", "Gestor");
    }



    @FXML
    void regresar(MouseEvent event) {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Vista/hello-view.fxml"));
        LoginController controladorLogin = new LoginController();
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