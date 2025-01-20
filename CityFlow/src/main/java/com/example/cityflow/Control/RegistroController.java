package com.example.cityflow.Control;

import com.example.cityflow.HelloApplication;

import com.example.cityflow.Modelo.Conductor;
import com.example.cityflow.Modelo.Gestor;
import com.example.cityflow.Modelo.Usuario;
import com.example.cityflow.Modelo.UsuarioGlobal;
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

        if (!usuario.isEmpty() && !password.isEmpty() && !nombreyape.isEmpty() && !correo.isEmpty()) {
            this.warninglbl2.setText("");

            boolean usuarioExiste = false;
            boolean correoExiste = false;

            // Validar si ya existe el correo o usuario
            for (UsuarioGlobal u : h.getListaUsuariosGlobales()) {
                if (correo.equals(u.getCorreo())) {
                    correoExiste = true;
                    break;
                }
                if (usuario.equals(u.getUsuario())) {
                    usuarioExiste = true;
                    break;
                }
            }

            if (correoExiste) {
                this.warninglbl2.setText("Correo ya existente");
            } else if (usuarioExiste) {
                this.warninglbl2.setText("Usuario ya existente");
            } else {
                // Crear un nuevo UsuarioGlobal
                UsuarioGlobal a = new UsuarioGlobal(nombreyape, usuario, password, correo, rol);
                h.getListaUsuariosGlobales().add(a);
                g.serializarArrayAJson(h.getListaUsuariosGlobales(), "FicherosDatos/UsuariosGlobales.json");

                // Crear y guardar según el rol
                switch (rol) {
                    case "Pasajero":
                        Usuario nuevo = new Usuario(nombreyape, usuario, password, correo);
                        h.getListaUsuarios().add(nuevo);
                        g.serializarArrayAJson(h.getListaUsuarios(), "FicherosDatos/Usuarios.json");
                        break;

                    case "Conductor":
                        Conductor nuevo2 = new Conductor(nombreyape, usuario, password, correo);
                        h.getListaConductores().add(nuevo2);
                        g.serializarArrayAJson(h.getListaConductores(), "FicherosDatos/Conductores.json");
                        break;

                    case "Gestor":
                        Gestor nuevo3 = new Gestor(nombreyape, usuario, password, correo);
                        h.getListaGestores().add(nuevo3);
                        g.serializarArrayAJson(h.getListaGestores(), "FicherosDatos/Gestores.json");
                        break;

                    default:
                        break;
                }

                JOptionPane.showMessageDialog(null, "Te has registrado correctamente.");

                // Abrir la ventana de inicio de sesión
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

                // Cerrar la ventana actual
                Stage ventanaActual = (Stage) usuariotext.getScene().getWindow();
                ventanaActual.close();
            }
        } else {
            this.warninglbl2.setText("Por favor, introduce credenciales válidas");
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