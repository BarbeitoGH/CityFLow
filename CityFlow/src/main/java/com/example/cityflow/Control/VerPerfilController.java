package com.example.cityflow.Control;

import com.example.cityflow.HelloApplication;
import com.example.cityflow.Modelo.ConexionBBDD;
import com.example.cityflow.Modelo.UsuarioGlobal;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

import java.io.IOException;

public class VerPerfilController {

    @FXML
    private Button btnBack;

    @FXML
    private Button btnEditProfile;

    @FXML
    private Button btnLogout;

    @FXML
    private ImageView imgLogo;

    @FXML
    private Label lblEmail;

    @FXML
    private Label lblLocation;

    @FXML
    private Label lblName;

    @FXML
    private Label lblTitle;
    @FXML
    private Label lblpass;

    @FXML
    private Label lblrol;

    private UsuarioGlobal a;
    private ConexionBBDD base;

    public void setUsuarioGlobal(UsuarioGlobal b, ConexionBBDD base) {
        a = b;
        this.base = base;
    }
    @FXML
    void initialize(){
        int i = base.obtenerIdUsuario(a.getUsuario());
        if (a != null) {
            lblName.setText("Nombre: " + base.obtenerNombrePorId(i));
            lblEmail.setText("Email: " + base.obtenerCorreoPorId(i));
            lblLocation.setText("Usuario: " + base.obtenerUsuarioPorId(i));
            lblrol.setText("Rol: " + base.obtenerRolPorId(i));
            lblpass.setText("Password: " + base.obtenerContraseñaPorIdUsuario(i));

        }
    }

    @FXML
    void editarPerfil(ActionEvent event) {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Vista/editar-perfil.fxml"));
        editarPerfilController b = new editarPerfilController();
        b.setUsuarioGlobal(this.a,base);
        fxmlLoader.setController(b);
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
        initialize();
    }

    @FXML
    void regresarUsuario(ActionEvent event) {
        String ruta = "";
        FXMLLoader fxmlLoader;

        // Determinar la vista según el rol del usuario
        if (a.getRol().equals("Pasajero")) {
            ruta = "Vista/usuario-view.fxml";
            fxmlLoader = new FXMLLoader(HelloApplication.class.getResource(ruta));
            UserController controladorUsuario = new UserController(); // Cambiar al controlador correcto
            controladorUsuario.setUsuarioGlobal(this.a,base);
            fxmlLoader.setController(controladorUsuario);
        } else if (a.getRol().equals("Conductor")) {
            ruta = "Vista/conductor-view.fxml";
            fxmlLoader = new FXMLLoader(HelloApplication.class.getResource(ruta));
            ConductorController controladorConductor = new ConductorController(); // Cambiar al controlador correcto
            controladorConductor.setUsuarioGlobal(this.a,base);
            fxmlLoader.setController(controladorConductor);
        } else {
            ruta = "Vista/gestor-view.fxml";
            fxmlLoader = new FXMLLoader(HelloApplication.class.getResource(ruta));
            GestorController controladorGestor = new GestorController(); // Cambiar al controlador correcto
            controladorGestor.setUsuarioGlobal(this.a,base);
            fxmlLoader.setController(controladorGestor);
        }

        // Cargar la vista correspondiente
        Parent root;
        try {
            root = fxmlLoader.load();
        } catch (IOException e) {
            throw new RuntimeException("Error al cargar la vista: " + ruta, e);
        }

        // Mostrar la nueva ventana
        Stage stage = new Stage();
        stage.setScene(new Scene(root));
        stage.show();

        // Cierra la ventana actual
        Stage ventanaActual = (Stage) ((Node) event.getSource()).getScene().getWindow();
        ventanaActual.close();
    }





    @FXML
    void regresar(ActionEvent event) {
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
