package com.carservicehub.controller;

import com.carservicehub.service.ServiceFacture;
import com.carservicehub.model.Facture;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;

import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class FactureController implements Initializable {

    @FXML
    private TableView<Facture> tableInvoices;
    @FXML
    private TableColumn<Facture, Integer> colId;
    @FXML
    private TableColumn<Facture, LocalDate> colDate;
    @FXML
    private TableColumn<Facture, String> colVehicule;
    @FXML
    private TableColumn<Facture, Number> colMontant;
    @FXML
    private TableColumn<Facture, String> colStatut;

    @FXML
    private Label lblTotalRevenue;

    private ServiceFacture serviceFacture;
    private ObservableList<Facture> invoiceList;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        serviceFacture = new ServiceFacture();
        invoiceList = FXCollections.observableArrayList();

        colId.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getId()));
        colDate.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getDateFacture()));
        colMontant.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getMontant()));

        colVehicule.setCellValueFactory(cellData -> {
            if (cellData.getValue().getReparation() != null
                    && cellData.getValue().getReparation().getVehicule() != null) {
                return new SimpleStringProperty(cellData.getValue().getReparation().getVehicule().getImmatriculation());
            }
            return new SimpleStringProperty("N/A");
        });

        colStatut.setCellValueFactory(
                cellData -> new SimpleStringProperty(cellData.getValue().isPayee() ? "Payée" : "En attente"));

        chargerInvoices();
        tableInvoices.setItems(invoiceList);
    }

    private void chargerInvoices() {
        invoiceList.clear();
        invoiceList.addAll(serviceFacture.getAllFactures());

        double total = invoiceList.stream().mapToDouble(Facture::getMontant).sum();
        lblTotalRevenue.setText(String.format("%.2f €", total));
    }

    @FXML
    private void handleMarquerPayee() {
        Facture selected = tableInvoices.getSelectionModel().getSelectedItem();
        if (selected != null) {
            selected.setPayee(true);
            // On pourrait ajouter un update dans ServiceFacture si besoin de persister le
            // statut 'payé'
            // Pour l'instant on se contente du feedback visuel ou on implémentera le DAO
            // update plus tard.
            chargerInvoices();
        }
    }
}
