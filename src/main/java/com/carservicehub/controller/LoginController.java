package com.carservicehub.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginController {

    @FXML
    private TextField txtUsername;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private Label lblError;

    @FXML
    private Button btnLogin;

    @FXML
    public void handleLogin() {
        String username = txtUsername.getText().trim();
        String password = txtPassword.getText().trim();

        // Check credentials
        if ("admin".equals(username) && "admin".equals(password)) {
            loadDashboard("ADMIN");
        } else if ("meca".equals(username) && "meca".equals(password)) {
            loadDashboard("MECA");
        } else {
            lblError.setText("Identifiants incorrects !");
            lblError.setVisible(true);
        }
    }

    private void loadDashboard(String role) {
        try {
            // Get the current stage
            Stage stage = (Stage) btnLogin.getScene().getWindow();

            // Load Main View
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/MainView.fxml"));
            Parent root = loader.load();

            // Pass role to MainController
            MainController mainController = loader.getController();
            mainController.initSession(role);

            Scene scene = new Scene(root, 1000, 600);
            stage.setScene(scene);
            stage.centerOnScreen();

        } catch (IOException e) {
            e.printStackTrace();
            lblError.setText("Erreur de chargement du Dashboard.");
            lblError.setVisible(true);
        }
    }
}
