package com.carservicehub.controller;

import com.carservicehub.service.*;
import com.carservicehub.model.*;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class DashboardController implements Initializable {

    @FXML
    private Label lblTotalClients;
    @FXML
    private Label lblTotalVehicules;
    @FXML
    private Label lblActiveRepairs;
    @FXML
    private Label lblTotalRevenue;
    @FXML
    private Label lblLowStockAlert;

    private ClientService clientService;
    private VehiculeService vehiculeService;
    private ServiceReparation serviceReparation;
    private ServiceFacture serviceFacture;
    private StockService stockService;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Initialiser tous les services
        clientService = new ClientService();
        vehiculeService = new VehiculeService();
        serviceReparation = new ServiceReparation();
        serviceFacture = new ServiceFacture();
        stockService = new StockService();

        chargerStatistiques();
    }

    private void chargerStatistiques() {
        // 1. Clients
        int clientsCount = clientService.getAllClients().size();
        lblTotalClients.setText(String.valueOf(clientsCount));

        // 2. Véhicules
        int vehiculesCount = vehiculeService.getAllVehicules().size();
        lblTotalVehicules.setText(String.valueOf(vehiculesCount));

        // 3. Réparations actives
        List<Reparation> repairs = serviceReparation.getAllReparations();
        long activeCount = repairs.stream()
                .filter(r -> !"Terminé".equals(r.getStatut()) && !"Annulé".equals(r.getStatut()))
                .count();
        lblActiveRepairs.setText(String.valueOf(activeCount));

        // 4. Revenu total
        List<Facture> factures = serviceFacture.getAllFactures();
        double revenue = factures.stream()
                .mapToDouble(Facture::getMontant)
                .sum();
        lblTotalRevenue.setText(String.format("%.2f €", revenue));

        // 5. Stock Bas (quantité < 5)
        List<Part> parts = stockService.getAllParts();
        long lowStockCount = parts.stream()
                .filter(p -> p.getQuantiteStock() < 5)
                .count();
        lblLowStockAlert.setText(String.valueOf(lowStockCount));
    }
}
