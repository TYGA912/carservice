package com.carservicehub.controller;

import com.carservicehub.service.ClientService;
import com.carservicehub.model.Client;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;

import java.net.URL;
import java.util.ResourceBundle;

public class ClientController implements Initializable {

    @FXML
    private TextField txtNom;
    @FXML
    private TextField txtPrenom;
    @FXML
    private TextField txtTel;
    @FXML
    private TextField txtEmail;

    @FXML
    private TableView<Client> tableClients;
    @FXML
    private TableColumn<Client, String> colNom;
    @FXML
    private TableColumn<Client, String> colPrenom;
    @FXML
    private TableColumn<Client, String> colTel;
    @FXML
    private TableColumn<Client, String> colEmail;

    private ClientService clientService;
    private ObservableList<Client> clientList;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        clientService = new ClientService();
        clientList = FXCollections.observableArrayList();

        // Configurer les colonnes
        colNom.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getNom()));
        colPrenom.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getPrenom()));
        colTel.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getTelephone()));
        colEmail.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getEmail()));

        // Charger les données
        chargerClients();
        tableClients.setItems(clientList);
    }

    private void chargerClients() {
        clientList.clear();
        clientList.addAll(clientService.getAllClients());
    }

    @FXML
    private void handleAjouter() {
        String nom = txtNom.getText();
        String prenom = txtPrenom.getText();
        String tel = txtTel.getText();
        String email = txtEmail.getText();

        if (nom.isEmpty() || prenom.isEmpty()) {
            afficherAlerte("Erreur", "Le nom et le prénom sont obligatoires.");
            return;
        }

        clientService.addClient(prenom, nom, tel, email);

        chargerClients();
        viderChamps();
    }

    private void viderChamps() {
        txtNom.clear();
        txtPrenom.clear();
        txtTel.clear();
        txtEmail.clear();
    }

    private void afficherAlerte(String titre, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(titre);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
