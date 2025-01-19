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
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import javax.swing.*;
import java.awt.event.MouseEvent;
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
    private GsonController g;
    public void setUsuarioGlobal(UsuarioGlobal b) {
        a = b;
    }
    @FXML
    void initialize() {
        g = new GsonController();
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

        // Verificar si el usuario o correo ya existen
        boolean existeCorreo = false;
        boolean existeUsuario = false;

        for (UsuarioGlobal u : h.getListaUsuariosGlobales()) {
            if (correo.equals(u.getCorreo())) {
                existeCorreo = true;
                break;
            }
            if (usuario.equals(u.getUsuario())) {
                existeUsuario = true;
                break;
            }
        }

        if (existeCorreo) {
            this.warninglbl2.setText("Correo ya existente");
            return;
        }

        if (existeUsuario) {
            this.warninglbl2.setText("Usuario ya existente");
            return;
        }

        if(contrasenatext.getText()!=""){
            this.a.setContraseña(password);
        } else if (correotxt.getText()!="") {
            this.a.setCorreo(correo);
        } else if (nombreyapetext.getText()!=""){
            this.a.setNombre(nombreyape);
        } else if (rol!=null){
            this.a.setRol(rol);
        } else if (usuariotext.getText()!=""){
            this.a.setUsuario(usuario);
        }

        // Mostrar mensaje de confirmación
        JOptionPane.showMessageDialog(null, "Has editado el perfil correctamente.");
        g.serializarArrayAJson(h.getListaUsuariosGlobales(),"UsuariosGlobales.json");
        // Cargar la vista de perfil
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Vista/ver-perfil.fxml"));
            VerPerfilController controladorLogin = new VerPerfilController();
            controladorLogin.setUsuarioGlobal(this.a);
            fxmlLoader.setController(controladorLogin);

            Parent root = fxmlLoader.load();
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.show();

            // Cerrar la ventana actual
            Stage ventanaActual = (Stage) ((Node) event.getSource()).getScene().getWindow();
            ventanaActual.close();
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Error al cargar la vista de perfil.", e);
        }


    }
    @FXML
    void regresarVerPerfil(ActionEvent event) {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Vista/ver-perfil.fxml"));
        VerPerfilController controladorLogin = new VerPerfilController();
        controladorLogin.setUsuarioGlobal(this.a);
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
