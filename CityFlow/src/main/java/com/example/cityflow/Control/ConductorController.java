package com.example.cityflow.Control;

<<<<<<< HEAD
import com.example.cityflow.Modelo.UsuarioGlobal;
=======
import javafx.event.ActionEvent;
>>>>>>> c0c92b6da6994afa145023130abc6e518c237a9b
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class ConductorController {

    @FXML
    private Button incidenciaBtn;

    @FXML
    private Label lbl1;

    @FXML
    private Label lbl2;

    @FXML
    private Button pedirAutobusBtn;

    @FXML
    private Button verLineaBtn;


    @FXML
    void generarIncidencia(ActionEvent event) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(com.example.cityflow.HelloApplication.class.getResource("Vista/pantallaIncidencia-view.fxml"));
            IncidenciaController controladorIncidencia = new IncidenciaController();
            fxmlLoader.setController(controladorIncidencia);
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
<<<<<<< HEAD
    private Button verubibtn;
    private UsuarioGlobal a;

    public void setUsuarioGlobal(UsuarioGlobal b) {
        a = b;
    }
    @FXML
    void initialize(){

        if (a != null) {
            lbl1.setText("Bienvenido " + a.getUsuario());
        }
    }
=======
    void pedirBus(ActionEvent event) {
>>>>>>> c0c92b6da6994afa145023130abc6e518c237a9b

        try {
            FXMLLoader fxmlLoader = new FXMLLoader(com.example.cityflow.HelloApplication.class.getResource("Vista/pantallaPedirBus-view.fxml"));
            PedirBusController controladorPedirBus = new PedirBusController();
            fxmlLoader.setController(controladorPedirBus);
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
    void verUbi(ActionEvent event) {

    }

}