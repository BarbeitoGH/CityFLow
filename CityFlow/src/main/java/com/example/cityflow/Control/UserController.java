package com.example.cityflow.Control;
import com.example.cityflow.Control.UsuarioVerRutaController;
import com.example.cityflow.HelloApplication;
import com.example.cityflow.Modelo.ConexionBBDD;
import com.example.cityflow.Modelo.UsuarioGlobal;
import com.jfoenix.controls.JFXDrawer;
import com.jfoenix.controls.JFXHamburger;
import com.jfoenix.transitions.hamburger.HamburgerBackArrowBasicTransition;
import com.jfoenix.transitions.hamburger.HamburgerBasicCloseTransition;
import javafx.animation.TranslateTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;

public class UserController {


    @FXML
    private JFXHamburger hamburguesa;
    @FXML
    private Button cerrarSesionBtn;

    @FXML
    private Label lbl1;

    @FXML
    private Label lbl2;

    @FXML
    private VBox vbox;

    @FXML
    private Button verPerfilBtn;

    @FXML
    private Button verestadobutt;

    @FXML
    private Button soportebtn;

    @FXML
    private Button verlinbtn;

    @FXML
    private Button verrutabtn;

    @FXML
    private Button verubibtn;

    private UsuarioGlobal a;

    private ConexionBBDD base;

    public void setUsuarioGlobal(UsuarioGlobal b, ConexionBBDD base) {
        a = b;
        this.base = base;
    }
    @FXML
    void initialize(){
        System.out.println(a.getNombre());
        if (a != null) {
            lbl1.setText("Bienvenido " + a.getUsuario());
        }


    }


    @FXML
    void verRuta(ActionEvent event) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(com.example.cityflow.HelloApplication.class.getResource("Vista/usuario-verruta-view.fxml"));
            UsuarioVerRutaController usuarioVerRutaControlador = new UsuarioVerRutaController();
            fxmlLoader.setController(usuarioVerRutaControlador);
            Parent root = (Parent)fxmlLoader.load();
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            // opcion 1: abro nueva ventana sin cerrar la actual
            stage.initModality(Modality.WINDOW_MODAL);
            stage.initOwner(((Node)event.getSource()).getScene().getWindow());

            stage.show();

        } catch (Exception var6) {
            System.out.print(var6);
        }
    }

    @FXML

    void sugerir(ActionEvent event) {
        try{

        FXMLLoader fxmlLoader = new FXMLLoader(com.example.cityflow.HelloApplication.class.getResource("Vista/pantallaSugerencia-view.fxml"));
        SugerenciaController controlador = new SugerenciaController();
        controlador.setConexionBBDD(base);
        fxmlLoader.setController(controlador);
        Parent root = (Parent)fxmlLoader.load();
        Stage stage = new Stage();
        stage.setScene(new Scene(root));
        // opcion 1: abro nueva ventana sin cerrar la actual
        stage.initModality(Modality.WINDOW_MODAL);
        stage.initOwner(((Node)event.getSource()).getScene().getWindow());

        stage.show();

    }catch (Exception var6) {
        System.out.print(var6);
    }
}

    void mostrarBarra(MouseEvent event) {
        vbox.setVisible(true);
        System.out.println("hola");
    }
    @FXML
    void verPerfil(MouseEvent event) {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Vista/ver-perfil.fxml"));
        VerPerfilController controladorLogin = new VerPerfilController();
        controladorLogin.setUsuarioGlobal(this.a,base);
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

    @FXML
    void aforoUbi(ActionEvent event) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(com.example.cityflow.HelloApplication.class.getResource("Vista/usuario-verUbi.fxml"));
            UserAforoUbi usuarioVerUbi = new UserAforoUbi();
            fxmlLoader.setController(usuarioVerUbi);
            Parent root = (Parent)fxmlLoader.load();
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            // opcion 1: abro nueva ventana sin cerrar la actual
            stage.initModality(Modality.WINDOW_MODAL);
            stage.initOwner(((Node)event.getSource()).getScene().getWindow());

            stage.show();

        } catch (Exception var6) {
            System.out.print(var6);
        }
    }

    @FXML
    private void abrirChatBot(ActionEvent event) {

        try {
            FXMLLoader fxmlLoader = new FXMLLoader(com.example.cityflow.HelloApplication.class.getResource("Vista/chatbot.fxml"));
            ChatBotController usuarioVerUbi = new ChatBotController();
            fxmlLoader.setController(usuarioVerUbi);
            Parent root = (Parent)fxmlLoader.load();
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            // opcion 1: abro nueva ventana sin cerrar la actual
            stage.initModality(Modality.WINDOW_MODAL);
            stage.initOwner(((Node)event.getSource()).getScene().getWindow());

            stage.show();

        } catch (Exception var6) {
            System.out.print(var6);
        }
    }

    @FXML
    private void abrirVentanaPrediccion(ActionEvent event) {

        try {
            FXMLLoader fxmlLoader = new FXMLLoader(com.example.cityflow.HelloApplication.class.getResource("Vista/prediccion.fxml"));
            PrediccionController usuarioVerUbi = new PrediccionController();
            fxmlLoader.setController(usuarioVerUbi);
            Parent root = (Parent)fxmlLoader.load();
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            // opcion 1: abro nueva ventana sin cerrar la actual
            stage.initModality(Modality.WINDOW_MODAL);
            stage.initOwner(((Node)event.getSource()).getScene().getWindow());

            stage.show();

        } catch (Exception var6) {
            System.out.print(var6);
        }
    }


    @FXML
    private void contactar(ActionEvent event) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/cityflow/Vista/vistaChatSoporte.fxml"));
            Parent root = fxmlLoader.load();

            ChatSoporteController controladorChat = fxmlLoader.getController();
            controladorChat.setUsuarioGlobal(a, base);

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    }



}