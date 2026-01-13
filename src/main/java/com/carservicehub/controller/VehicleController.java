package com.carservicehub.controller;

import com.carservicehub.service.VehiculeService;
import com.carservicehub.service.ClientService;
import com.carservicehub.model.Vehicule;
import com.carservicehub.model.Client;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.util.StringConverter;

import java.net.URL;
import java.util.ResourceBundle;

public class VehicleController implements Initializable {

    @FXML
    private TextField txtImmat;
    @FXML
    private TextField txtMarque;
    @FXML
    private TextField txtModele;
    @FXML
    private TextField txtAnnee;
    @FXML
    private TextField txtKm;

    @FXML
    private ComboBox<Client> comboClients;

    @FXML
    private TableView<Vehicule> tableVehicles;
    @FXML
    private TableColumn<Vehicule, String> colImmat;
    @FXML
    private TableColumn<Vehicule, String> colMarque;
    @FXML
    private TableColumn<Vehicule, String> colModele;
    @FXML
    private TableColumn<Vehicule, String> colProprio; // Column for Owner
    @FXML
    private TableColumn<Vehicule, Number> colAnnee;
    @FXML
    private TableColumn<Vehicule, String> colStatut;

    private VehiculeService vehiculeService;
    private ClientService clientService;
    private ObservableList<Vehicule> vehiculeList;
    private ObservableList<Client> clientList;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        vehiculeService = new VehiculeService();
        clientService = new ClientService();

        vehiculeList = FXCollections.observableArrayList();
        clientList = FXCollections.observableArrayList();

        colImmat.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getImmatriculation()));
        colMarque.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getMarque()));
        colModele.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getModele()));
        colAnnee.setCellValueFactory(cellData -> new SimpleIntegerProperty(cellData.getValue().getAnnee()));
        colStatut.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getStatut()));

        // Custom cell value factory for Owner
        colProprio.setCellValueFactory(cellData -> {
            int clientId = cellData.getValue().getClientId();
            if (clientId > 0) {
                // Potentially inefficient to find client every time, but okay for small list
                Client c = clientList.stream()
                        .filter(cl -> cl.getId() == clientId)
                        .findFirst()
                        .orElse(null);
                if (c != null) {
                    return new SimpleStringProperty(c.getNom() + " " + c.getPrenom());
                }
            }
            return new SimpleStringProperty("Inconnu");
        });

        setupClientComboBox();
        chargerDonnees();
    }

    private void setupClientComboBox() {
        comboClients.setConverter(new StringConverter<Client>() {
            @Override
            public String toString(Client client) {
                if (client == null)
                    return null;
                return client.getNom() + " " + client.getPrenom();
            }

            @Override
            public Client fromString(String string) {
                return null; // Not needed
            }
        });
    }

    private void chargerDonnees() {
        // Load clients first so we can resolve names
        clientList.clear();
        clientList.addAll(clientService.getAllClients());
        comboClients.setItems(clientList);

        vehiculeList.clear();
        vehiculeList.addAll(vehiculeService.getAllVehicules());
        tableVehicles.setItems(vehiculeList);
    }

    @FXML
    private void handleAjouter() {
        try {
            String immat = txtImmat.getText();
            String marque = txtMarque.getText();
            String modele = txtModele.getText();
            int annee = Integer.parseInt(txtAnnee.getText());
            int km = Integer.parseInt(txtKm.getText());
            Client owner = comboClients.getValue();

            if (owner == null) {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setContentText("Veuillez sélectionner un propriétaire.");
                alert.showAndWait();
                return;
            }

            vehiculeService.addVoiture(immat, marque, modele, annee, km, owner.getId());

            chargerDonnees();
            viderChamps();

        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setContentText("Année et Kilométrage doivent être des nombres.");
            alert.showAndWait();
        }
    }

    private void viderChamps() {
        txtImmat.clear();
        txtMarque.clear();
        txtModele.clear();
        txtAnnee.clear();
        txtKm.clear();
        comboClients.getSelectionModel().clearSelection();
    }
}
