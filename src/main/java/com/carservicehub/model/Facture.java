package com.carservicehub.model;
import java.time.LocalDate;

public class Facture {

    private int id;
    private LocalDate dateFacture;
    private double montant;
    private boolean payee;

    //Lien avec la réparation , car une facture correspond a une reparation //specifique 

    private Reparation reparation;

    // Constructeur vide
    public Facture() {
    }

    // Constructeur avec paramètres
    public Facture(int id, LocalDate dateFacture, Reparation reparation) {
        this.id = id;
        this.dateFacture = dateFacture;
        this.reparation = reparation;
        this.montant = reparation.getCoutTotal();
        this.payee = false;
    }

    // Getters et Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getDateFacture() {
        return dateFacture;
    }

    public void setDateFacture(LocalDate dateFacture) {
        this.dateFacture = dateFacture;
    }

    public double getMontant() {
        return montant;
    }

    public boolean isPayee() {
        return payee;
    }

    public void setPayee(boolean payee) {
        this.payee = payee;
    }

    public Reparation getReparation() {
        return reparation;
    }

    public void setReparation(Reparation reparation) {
        this.reparation = reparation;
        this.montant = reparation.getCoutTotal();
    }
}
