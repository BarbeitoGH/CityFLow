package com.example.cityflow;

import com.example.cityflow.Control.*;
import com.example.cityflow.Modelo.*;
import javafx.application.Application;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import static com.example.cityflow.Modelo.PythonIntegration.chatWithAgent;

public class HelloApplication extends Application {




    @Override
    public void start(Stage stage) throws IOException {




        FXMLLoader   fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Vista/hello-view.fxml"));
        LoginController controladorLogin = new LoginController();
        fxmlLoader.setController(controladorLogin);
        Parent root = (Parent)fxmlLoader.load();
        stage.setScene(new Scene(root));
        stage.setResizable(true);
        stage.show();

    }

    public static void main(String[] args) {


        launch();
    }

}