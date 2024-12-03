package com.example.cityflow.Control;

import com.example.cityflow.HelloApplication;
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
            if (!username.isEmpty() && !password.isEmpty()){
                this.warninglbl.setText("");


                GsonController gsonController = new GsonController();


            }else{
                this.warninglbl.setText("Introduce tus credenciales");
            }
        }catch (Exception var6) {
            System.out.print(var6);
        }
    }


}