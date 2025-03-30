package com.example.cityflow.Control;

import com.example.cityflow.HelloApplication;
import com.example.cityflow.Modelo.ConexionBBDD;
import com.example.cityflow.Modelo.Usuario;
import com.example.cityflow.Control.*;
import com.example.cityflow.Modelo.UsuarioGlobal;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.stage.Modality;
import javafx.stage.Stage;

import javax.swing.text.html.ImageView;
import java.io.IOException;

public class LoginController {

    @FXML
    private Label warninglbl;

    @FXML
    private Label contraseñalbl;

    @FXML
    private PasswordField contraseñatext;



    @FXML
    private Button loginbutton;

    @FXML
    private Button registrarsebutton;

    @FXML
    private Label usuariolbl;

    @FXML
    private TextField usuariotext;

    private HelloApplication h;
    @FXML
    void registrarse (ActionEvent event) {
        try {
            //en este habría que meter el fxml de la ventana de registro
            FXMLLoader fxmlLoader = new FXMLLoader(com.example.cityflow.HelloApplication.class.getResource("Vista/registro-view.fxml"));
            RegistroController controladorregistro = new RegistroController();
            fxmlLoader.setController(controladorregistro);
            Parent root = (Parent)fxmlLoader.load();
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            // opcion 1: abro nueva ventana sin cerrar la actual
            //stage.initModality(Modality.WINDOW_MODAL);
            //stage.initOwner(((Node)event.getSource()).getScene().getWindow());

            // abro la nueva ventana
            stage.show();

            Stage ventanaActual = (Stage) usuariotext.getScene().getWindow();
            ventanaActual.close();

        } catch (Exception var6) {
            System.out.print(var6);
        }

    }

@FXML
    void login(ActionEvent event) {
        try {
            String username = this.usuariotext.getText();
            String password = this.contraseñatext.getText();
            if (!username.isEmpty() && !password.isEmpty()) {
                this.warninglbl.setText("");
                ConexionBBDD b = new ConexionBBDD();

                if (b.verificarContraseña(username, password)) {
                    // 1. Obtener los datos del usuario desde la base de datos
                    UsuarioGlobal u = b.obtenerUsuario(username);

                    if (u != null) {
                        System.out.println("Usuario autenticado: " + u.getNombre());

                        FXMLLoader fxmlLoader;
                        Parent root = null;
                        Stage stage = new Stage();

                        // 2. Abrir la vista según el rol del usuario
                        switch (u.getRol()) {
                            case "Pasajero":
                                UserController userControlador = new UserController();
                                userControlador.setUsuarioGlobal(u,b);
                                fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Vista/usuario-view.fxml"));
                                fxmlLoader.setController(userControlador);
                                break;

                            case "Conductor":
                                ConductorController conductorControlador = new ConductorController();
                                conductorControlador.setUsuarioGlobal(u,b);
                                fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Vista/conductor-view.fxml"));
                                fxmlLoader.setController(conductorControlador);
                                break;

                            case "Gestor":
                                GestorController gestorControlador = new GestorController();
                                gestorControlador.setUsuarioGlobal(u,b);
                                fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Vista/gestor-view.fxml"));
                                fxmlLoader.setController(gestorControlador);
                                break;

                            default:
                                this.warninglbl.setText("Rol desconocido");
                                return;
                        }

                        try {
                            root = fxmlLoader.load();
                            stage.setScene(new Scene(root));
                            stage.show();

                            // Cierra la ventana actual
                            Stage ventanaActual = (Stage) ((Node) event.getSource()).getScene().getWindow();
                            ventanaActual.close();
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    } else {
                        this.warninglbl.setText("Error al obtener datos del usuario.");
                    }
                } else {
                    this.warninglbl.setText("Credenciales incorrectas");
                }
            } else {
                this.warninglbl.setText("Introduce tus credenciales");
            }
        } catch (Exception e) {
            System.out.print(e);
        }
    }


    @FXML
    void biografia(MouseEvent event) {
        FXMLLoader fxmlLoader3 = new FXMLLoader(HelloApplication.class.getResource("Vista/biografia.fxml"));
        BiografiaController gestorcontrolador = new BiografiaController();

        fxmlLoader3.setController(gestorcontrolador);
        Parent root3 = null;
        try {
            root3 = fxmlLoader3.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        Stage stage3 = new Stage();
        stage3.setScene(new Scene(root3));
        stage3.show();

        // Cierra la ventana actual
        Stage ventanaActual3 = (Stage) ((Node) event.getSource()).getScene().getWindow();
        ventanaActual3.close();
    }


}