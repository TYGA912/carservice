package com.carservicehub.controller;

import com.carservicehub.service.StockService;
import com.carservicehub.model.Part;
import com.carservicehub.model.Supplier;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;

import java.net.URL;
import java.util.ResourceBundle;

public class StockController implements Initializable {

    // Pièces
    @FXML
    private TextField txtPartNom;
    @FXML
    private TextField txtPartPrix;
    @FXML
    private TextField txtPartQt;
    @FXML
    private TableView<Part> tableParts;
    @FXML
    private TableColumn<Part, String> colPartNom;
    @FXML
    private TableColumn<Part, Number> colPartPrix;
    @FXML
    private TableColumn<Part, Number> colPartQt;

    // Fournisseurs
    @FXML
    private TextField txtSupNom;
    @FXML
    private TextField txtSupContact;
    @FXML
    private TextField txtSupRef;
    @FXML
    private TableView<Supplier> tableSuppliers;
    @FXML
    private TableColumn<Supplier, String> colSupNom;
    @FXML
    private TableColumn<Supplier, String> colSupContact;
    @FXML
    private TableColumn<Supplier, String> colSupRef;

    private StockService stockService;
    private ObservableList<Part> partList;
    private ObservableList<Supplier> supplierList;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        stockService = new StockService();
        partList = FXCollections.observableArrayList();
        supplierList = FXCollections.observableArrayList();

        // Config Parts
        colPartNom.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getNom()));
        colPartPrix.setCellValueFactory(cellData -> new SimpleDoubleProperty(cellData.getValue().getPrixUnitaire()));
        colPartQt.setCellValueFactory(cellData -> new SimpleIntegerProperty(cellData.getValue().getQuantiteStock()));

        // Config Suppliers
        colSupNom.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getNom()));
        colSupContact.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getContact()));
        colSupRef.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getReference()));

        chargerDonnees();
        tableParts.setItems(partList);
        tableSuppliers.setItems(supplierList);
    }

    private void chargerDonnees() {
        partList.clear();
        partList.addAll(stockService.getAllParts());
        supplierList.clear();
        supplierList.addAll(stockService.getAllSuppliers());
    }

    @FXML
    private void handleAddPart() {
        try {
            stockService.addPart(txtPartNom.getText(),
                    Double.parseDouble(txtPartPrix.getText()),
                    Integer.parseInt(txtPartQt.getText()));
            chargerDonnees();
            txtPartNom.clear();
            txtPartPrix.clear();
            txtPartQt.clear();
        } catch (NumberFormatException e) {
            showAlert("Erreur", "Le prix et la quantité doivent être des nombres.");
        }
    }

    @FXML
    private void handleAddSupplier() {
        stockService.addSupplier(txtSupNom.getText(), txtSupContact.getText(), txtSupRef.getText());
        chargerDonnees();
        txtSupNom.clear();
        txtSupContact.clear();
        txtSupRef.clear();
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
