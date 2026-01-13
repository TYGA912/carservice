package com.carservicehub.controller;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import java.net.URL;
import java.util.ResourceBundle;

public class MainController implements Initializable {

    @FXML
    private StackPane contentArea;

    @FXML
    private Button btnDashboard;
    @FXML
    private Button btnClients;
    @FXML
    private Button btnVehicles;
    @FXML
    private Button btnRepairs;
    @FXML
    private Button btnStock;
    @FXML
    private Button btnInvoices;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Initial load is now handled by initSession
    }

    @FXML
    private void handleShowDashboard() {
        try {
            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(
                    getClass().getResource("/view/DashboardView.fxml"));
            javafx.scene.Parent view = loader.load();
            contentArea.getChildren().clear();
            contentArea.getChildren().add(view);
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleShowClients() {
        try {
            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(getClass().getResource("/view/ClientView.fxml"));
            javafx.scene.Parent view = loader.load();
            contentArea.getChildren().clear();
            contentArea.getChildren().add(view);
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleShowVehicles() {
        try {
            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(
                    getClass().getResource("/view/VehicleView.fxml"));
            javafx.scene.Parent view = loader.load();
            contentArea.getChildren().clear();
            contentArea.getChildren().add(view);
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleShowRepairs() {
        try {
            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(getClass().getResource("/view/RepairView.fxml"));
            javafx.scene.Parent view = loader.load();
            contentArea.getChildren().clear();
            contentArea.getChildren().add(view);
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleShowStock() {
        try {
            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(getClass().getResource("/view/StockView.fxml"));
            javafx.scene.Parent view = loader.load();
            contentArea.getChildren().clear();
            contentArea.getChildren().add(view);
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Configure l'interface selon le rôle de l'utilisateur connecté.
     * 
     * @param role "ADMIN" ou "MECA"
     */
    public void initSession(String role) {
        if ("MECA".equals(role)) {
            // Le mécancien ne voit que ses tâches et le stock
            btnDashboard.setDisable(true); // Ou caché
            btnDashboard.setVisible(false);

            btnClients.setDisable(true);
            btnClients.setVisible(false);

            btnVehicles.setDisable(true);
            btnVehicles.setVisible(false);

            btnInvoices.setDisable(true);
            btnInvoices.setVisible(false);

            // On affiche directement les réparations car le dashboard est masqué
            handleShowRepairs();
        } else {
            // ADMIN : Tout est visible
            handleShowDashboard();
        }
    }

    @FXML
    private void handleShowInvoices() {
        try {
            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(
                    getClass().getResource("/view/InvoiceView.fxml"));
            javafx.scene.Parent view = loader.load();
            contentArea.getChildren().clear();
            contentArea.getChildren().add(view);
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleLogout() {
        try {
            // Get current stage
            javafx.stage.Stage stage = (javafx.stage.Stage) contentArea.getScene().getWindow();

            // Load Login View
            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(
                    getClass().getResource("/view/LoginView.fxml"));
            javafx.scene.Scene scene = new javafx.scene.Scene(loader.load(), 400, 500);

            stage.setTitle("CarService Hub - Connexion");
            stage.setScene(scene);
            stage.centerOnScreen();

        } catch (java.io.IOException e) {
            e.printStackTrace();
        }
    }
}
