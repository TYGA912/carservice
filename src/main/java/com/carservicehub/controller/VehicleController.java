package com.carservicehub.controller;

import com.carservicehub.service.VehiculeService;
import com.carservicehub.model.Vehicule;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;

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
    private TableView<Vehicule> tableVehicles;
    @FXML
    private TableColumn<Vehicule, String> colImmat;
    @FXML
    private TableColumn<Vehicule, String> colMarque;
    @FXML
    private TableColumn<Vehicule, String> colModele;
    @FXML
    private TableColumn<Vehicule, Number> colAnnee;
    @FXML
    private TableColumn<Vehicule, String> colStatut;

    private VehiculeService vehiculeService;
    private ObservableList<Vehicule> vehiculeList;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        vehiculeService = new VehiculeService();
        vehiculeList = FXCollections.observableArrayList();

        colImmat.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getImmatriculation()));
        colMarque.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getMarque()));
        colModele.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getModele()));
        colAnnee.setCellValueFactory(cellData -> new SimpleIntegerProperty(cellData.getValue().getAnnee()));
        colStatut.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getStatut()));

        chargerVehicules();
        tableVehicles.setItems(vehiculeList);
    }

    private void chargerVehicules() {
        vehiculeList.clear();
        vehiculeList.addAll(vehiculeService.getAllVehicules());
    }

    @FXML
    private void handleAjouter() {
        try {
            String immat = txtImmat.getText();
            String marque = txtMarque.getText();
            String modele = txtModele.getText();
            int annee = Integer.parseInt(txtAnnee.getText());
            int km = Integer.parseInt(txtKm.getText());

            vehiculeService.addVoiture(immat, marque, modele, annee, km);

            chargerVehicules();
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
    }
}
