package com.carservicehub.controller;

import com.carservicehub.service.ServiceReparation;
import com.carservicehub.service.VehiculeService;
import com.carservicehub.model.Reparation;
import com.carservicehub.model.Vehicule;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;

import java.net.URL;
import java.util.ResourceBundle;

public class RepairController implements Initializable {

    @FXML
    private ComboBox<Vehicule> comboVehicule;
    @FXML
    private TextArea txtDescription;

    @FXML
    private TableView<Reparation> tableReparations;
    @FXML
    private TableColumn<Reparation, Integer> colId;
    @FXML
    private TableColumn<Reparation, String> colDescription;
    @FXML
    private TableColumn<Reparation, String> colStatut;
    @FXML
    private TableColumn<Reparation, String> colVehicule;

    // Elements pour le mecanicien
    @FXML
    private javafx.scene.layout.HBox paneUpdate;
    @FXML
    private ComboBox<String> comboStatut;
    @FXML
    private TextField txtPieces;
    @FXML
    private TextField txtHeures;
    @FXML
    private Button btnFacturer;

    private ServiceReparation serviceReparation;
    private VehiculeService vehiculeService;
    private com.carservicehub.service.ServiceFacture serviceFacture;

    private ObservableList<Reparation> reparationList;
    private ObservableList<Vehicule> vehiculeList;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        serviceReparation = new ServiceReparation();
        vehiculeService = new VehiculeService();
        serviceFacture = new com.carservicehub.service.ServiceFacture();

        reparationList = FXCollections.observableArrayList();
        vehiculeList = FXCollections.observableArrayList();

        colId.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getId()));
        colDescription.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getDescription()));
        colStatut.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getStatut()));

        colVehicule.setCellValueFactory(cellData -> {
            if (cellData.getValue().getVehicule() != null) {
                return new SimpleStringProperty(cellData.getValue().getVehicule().getImmatriculation());
            }
            return new SimpleStringProperty("N/A");
        });

        comboVehicule.setCellFactory(param -> new ListCell<Vehicule>() {
            @Override
            protected void updateItem(Vehicule item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null)
                    setText(null);
                else
                    setText(item.getImmatriculation() + " - " + item.getMarque());
            }
        });
        comboVehicule.setButtonCell(new ListCell<Vehicule>() {
            @Override
            protected void updateItem(Vehicule item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null)
                    setText(null);
                else
                    setText(item.getImmatriculation() + " - " + item.getMarque());
            }
        });

        comboStatut.setItems(FXCollections.observableArrayList("En attente", "En cours", "Terminé", "Annulé"));

        chargerDonnees();
        comboVehicule.setItems(vehiculeList);
        tableReparations.setItems(reparationList);
    }

    private void chargerDonnees() {
        vehiculeList.clear();
        vehiculeList.addAll(vehiculeService.getAllVehicules());
        reparationList.clear();
        reparationList.addAll(serviceReparation.getAllReparations());
    }

    @FXML
    private void handleTableClick() {
        Reparation selected = tableReparations.getSelectionModel().getSelectedItem();
        if (selected != null) {
            paneUpdate.setDisable(false);
            comboStatut.setValue(selected.getStatut());
            txtPieces.setText(String.valueOf(selected.getCoutPieces()));
            txtHeures.setText(String.valueOf(selected.getHeuresTravail()));
            btnFacturer.setVisible("Terminé".equals(selected.getStatut()));
        } else {
            paneUpdate.setDisable(true);
            btnFacturer.setVisible(false);
        }
    }

    @FXML
    private void handleUpdate() {
        Reparation selected = tableReparations.getSelectionModel().getSelectedItem();
        if (selected != null) {
            try {
                selected.setStatut(comboStatut.getValue());
                selected.setCoutPieces(Double.parseDouble(txtPieces.getText()));
                selected.setHeuresTravail(Double.parseDouble(txtHeures.getText()));
                serviceReparation.updateReparation(selected);
                chargerDonnees();
                handleTableClick();
            } catch (NumberFormatException e) {
                showError("Erreur format", "Veuillez entrer des nombres valides.");
            }
        }
    }

    @FXML
    private void handleFacturer() {
        Reparation selected = tableReparations.getSelectionModel().getSelectedItem();
        if (selected != null && "Terminé".equals(selected.getStatut())) {
            serviceFacture.creerFacture(selected);
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Facture");
            alert.setHeaderText("Facture Générée");
            alert.setContentText("La facture a été créée avec succès pour le véhicule "
                    + selected.getVehicule().getImmatriculation());
            alert.showAndWait();
        }
    }

    @FXML
    private void handleCreer() {
        Vehicule v = comboVehicule.getValue();
        String desc = txtDescription.getText();
        if (v == null || desc.isEmpty()) {
            showError("Champs manquants", "Veuillez remplir tous les champs.");
            return;
        }
        Reparation r = new Reparation();
        r.setId(serviceReparation.genererNouvelId());
        r.setDescription(desc);
        r.setStatut("En attente");
        r.setVehicule(v);
        serviceReparation.ajouterReparation(r);
        chargerDonnees();
        txtDescription.clear();
        comboVehicule.getSelectionModel().clearSelection();
    }

    private void showError(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
