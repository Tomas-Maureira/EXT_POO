package org.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/principal.fxml"));
        stage.setTitle("MotorSur - Sistema de Gestión de Taller");
        stage.setScene(new Scene(root, 680, 480));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
