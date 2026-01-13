package com.carservicehub.controller;

import com.carservicehub.service.ServiceReparation;
import com.carservicehub.service.VehiculeService;
import com.carservicehub.model.Reparation;
import com.carservicehub.model.Vehicule;
import com.carservicehub.model.Part;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.util.StringConverter;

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
    private ComboBox<Part> comboPieces;
    @FXML
    private TextField txtQtePart;
    @FXML
    private Label lblCoutTotal;

    @FXML
    private TextField txtHeures;
    @FXML
    private Button btnFacturer;

    private ServiceReparation serviceReparation;
    private VehiculeService vehiculeService;
    private com.carservicehub.service.StockService stockService;
    private com.carservicehub.service.ServiceFacture serviceFacture;

    private ObservableList<Reparation> reparationList;
    private ObservableList<Vehicule> vehiculeList;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        serviceReparation = new ServiceReparation();
        vehiculeService = new VehiculeService();
        serviceFacture = new com.carservicehub.service.ServiceFacture();
        stockService = new com.carservicehub.service.StockService();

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

        // Setup Combo Parts
        comboPieces.setConverter(new StringConverter<Part>() {
            @Override
            public String toString(Part p) {
                return (p == null) ? null
                        : p.getNom() + " (Stock: " + p.getQuantiteStock() + ") - " + p.getPrixUnitaire() + "€";
            }

            @Override
            public Part fromString(String string) {
                return null;
            }
        });
        refreshParts();
    }

    private void refreshParts() {
        comboPieces.setItems(FXCollections.observableArrayList(stockService.getAllParts()));
    }

    private void chargerDonnees() {
        vehiculeList.clear();
        vehiculeList.addAll(vehiculeService.getAllVehicules());
        reparationList.clear();
        reparationList.addAll(serviceReparation.getAllReparations());
    }

    @FXML
    public void handleTableClick() {
        Reparation selected = tableReparations.getSelectionModel().getSelectedItem();
        if (selected != null) {
            paneUpdate.setDisable(false);
            comboStatut.setValue(selected.getStatut());
            txtHeures.setText(String.valueOf(selected.getHeuresTravail()));
            updateCoutLabel(selected);
            btnFacturer.setVisible("Terminé".equals(selected.getStatut()));
        } else {
            paneUpdate.setDisable(true);
            btnFacturer.setVisible(false);
        }
    }

    private void updateCoutLabel(Reparation r) {
        lblCoutTotal.setText("Coût Pièces: " + r.getCoutPieces() + " €");
    }

    @FXML
    public void handleAjoutPiece() {
        Reparation selected = tableReparations.getSelectionModel().getSelectedItem();
        Part part = comboPieces.getValue();

        if (selected == null || part == null)
            return;

        try {
            int qte = Integer.parseInt(txtQtePart.getText());
            if (qte <= 0)
                throw new NumberFormatException();

            boolean success = stockService.utiliserPiece(part, qte);
            if (success) {
                // Update Reparation Cost
                double addedCost = part.getPrixUnitaire() * qte;
                selected.setCoutPieces(selected.getCoutPieces() + addedCost);

                // Track usage in description (Simulated log)
                String newLog = "\n[Pièce] " + part.getNom() + " x" + qte;
                selected.setDescription(selected.getDescription() + newLog);

                serviceReparation.updateReparation(selected);

                Alert info = new Alert(Alert.AlertType.INFORMATION);
                info.setContentText("Pièce ajoutée et Stock décrémenté !");
                info.show();

                updateCoutLabel(selected);
                refreshParts(); // Update stock display in combo
                txtQtePart.clear();
            } else {
                showError("Stock Insuffisant", "Quantité disponible: " + part.getQuantiteStock());
            }
        } catch (NumberFormatException e) {
            showError("Erreur Quantité", "Entrez un nombre entier valide.");
        }
    }

    @FXML
    public void handleUpdate() {
        Reparation selected = tableReparations.getSelectionModel().getSelectedItem();
        if (selected != null) {
            try {
                selected.setStatut(comboStatut.getValue());
                // Costs are updated via 'Add Part', working hours here
                selected.setHeuresTravail(Double.parseDouble(txtHeures.getText()));

                serviceReparation.updateReparation(selected);
                chargerDonnees();
                handleTableClick();

                Alert info = new Alert(Alert.AlertType.INFORMATION);
                info.setContentText("Réparation mise à jour !");
                info.show();
            } catch (NumberFormatException e) {
                showError("Erreur format", "Veuillez entrer des nombres valides pour les heures.");
            }
        }
    }

    @FXML
    public void handleFacturer() {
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
    public void handleCreer() {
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
