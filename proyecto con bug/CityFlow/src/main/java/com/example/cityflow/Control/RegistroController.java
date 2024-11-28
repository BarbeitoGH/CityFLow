package com.example.cityflow.Control;

import com.example.cityflow.HelloApplication;

import com.example.cityflow.Control.GsonController;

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

import javafx.stage.Modality;
import javafx.stage.Stage;

import javax.swing.*;

import java.io.IOException;
import java.util.Vector;

import static javax.swing.JOptionPane.showInputDialog;


public class RegistroController {

    private GsonController gsonController;

    private HelloApplication h;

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
    private TextField correotxt;

    @FXML
    void registrarse(ActionEvent event) {
        String usuario = this.usuariotext.getText();
        String password = this.contrasenatext.getText();
        String nombreyape = this.nombreyapetext.getText();
        String correo=this.correotxt.getText();
        gsonController = new GsonController();
        Vector<UsuarioGlobal> lista= gsonController.desserializarJsonAArrayUsuarioGlobales();


        if(!usuario.isEmpty() && !password.isEmpty() && !nombreyape.isEmpty()&& !correo.isEmpty()){
            this.warninglbl2.setText(" ");
            for (int i = 0; i >= lista.size(); i++){
                if (correo.equals(lista.get(i).getCorreo())){
                    this.warninglbl2.setText(" Este correo ya está en uso ");
                }else if(usuario.equals(lista.get(i).getNombre())){
                    this.warninglbl2.setText(" Este nombre de usuario ya está en uso ");
                }else{
                    UsuarioGlobal u = new UsuarioGlobal(usuario,password,correo,"rol");
                    gsonController.serializarArrayAJson(h.getListaUsuariosGlobales(),"FicherosDatos/UsuariosGlobales.json");
                    // ponemos ifs que dependiendo del rol, hagan news de el tipo de usuario concreto además del global
                }
            }
            JOptionPane.showMessageDialog(null,"Te has registrado correctamente.");
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Vista/hello-view.fxml"));
            LoginController controladorLogin = new LoginController();
            fxmlLoader.setController(controladorLogin);
            Parent root = null;
            try {
                root = (Parent)fxmlLoader.load();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            // opcion 1: abro nueva ventana sin cerrar la actual
            //stage.initModality(Modality.WINDOW_MODAL);
            //stage.initOwner(((Node)event.getSource()).getScene().getWindow());

            // abro la nueva ventana
            stage.show();

            Stage ventanaActual = (Stage) usuariotext.getScene().getWindow();
            ventanaActual.close();

        }else {
            this.warninglbl2.setText("Por favor, introduce credenciales válidas");
        }

    }

}