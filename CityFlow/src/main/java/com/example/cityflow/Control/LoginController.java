package com.example.cityflow.Control;

import com.example.cityflow.HelloApplication;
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
    void login (ActionEvent event){
        try{
            String username = this.usuariotext.getText();
            String password = this.contraseñatext.getText();
            if (!username.isEmpty() && !password.isEmpty()) {
                this.warninglbl.setText("");
                //GsonController gsonController = new GsonController();
                for (UsuarioGlobal u : h.getListaUsuariosGlobales()){
                    if (username.equals(u.getUsuario()) && password.equals(u.getContraseña())){
                        String opcion = u.getRol();


                        switch (opcion) {

                            case "Pasajero":
                                UserController usercontrolador = new UserController();
                                usercontrolador.setUsuarioGlobal(u);
                                System.out.println(u.getNombre());

                                FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Vista/usuario-view.fxml"));

                                fxmlLoader.setController(usercontrolador);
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

                                break;

                            case "Conductor":
                                FXMLLoader fxmlLoader2 = new FXMLLoader(HelloApplication.class.getResource("Vista/conductor-view.fxml"));
                                ConductorController ConductorControlador = new ConductorController();
                                ConductorControlador.setUsuarioGlobal(u);
                                fxmlLoader2.setController(ConductorControlador);
                                Parent root2 = null;
                                try {
                                    root2 = fxmlLoader2.load();
                                } catch (IOException e) {
                                    throw new RuntimeException(e);
                                }
                                Stage stage2 = new Stage();
                                stage2.setScene(new Scene(root2));
                                stage2.show();

                                // Cierra la ventana actual
                                Stage ventanaActual2 = (Stage) ((Node) event.getSource()).getScene().getWindow();
                                ventanaActual2.close();

                                break;

                            case "Gestor":
                                FXMLLoader fxmlLoader3 = new FXMLLoader(HelloApplication.class.getResource("Vista/gestor-view.fxml"));
                                GestorController gestorcontrolador = new GestorController();
                                gestorcontrolador.setUsuarioGlobal(u);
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

                                break;

                            default:
                                this.warninglbl.setText("Credenciales incorrectas");
                                break;
                        }


                    }
                    else{
                        this.warninglbl.setText("Credenciales incorrectas");
                    }
                }



            } else{
                this.warninglbl.setText("Introduce tus credenciales");
            }
        }catch (Exception var6) {
            System.out.print(var6);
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