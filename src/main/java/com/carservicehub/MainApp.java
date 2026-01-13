package com.carservicehub;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

/** extends Application :Ceci est une application JavaFX */
public class MainApp extends Application {

    @Override
    /* méthode appelée automatiquement pour creer une fenetre */
    public void start(Stage stage) throws Exception {
        System.out.println("Lancement de CarService Hub...");

        /*
         * FXMLLoader charge le fichier .fxml
         * donc charge l’interface
         */
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/view/LoginView.fxml"));

        Scene scene = new Scene(loader.load(), 400, 500); // Login window size
        stage.setTitle("CarService Hub - Connexion");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        /* démarre l’application */
        launch(args);
    }
}
