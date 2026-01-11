package com.carservicehub.model;

public class Reparation {

    private int id;
    private String description;
    private String statut;


    // Une réparation :
    //concerne 1 véhicule
   //est faite par 1 mécanicien

    private Vehicule vehicule;
    private Mecanicien mecanicien;

    
    private double coutPieces;
    private double heuresTravail;
    private double coutTotal;

    // Constructeur vide
    public Reparation() {
    }

    // Constructeur avec paramètres
    public Reparation(int id, String description, String statut,
                      Vehicule vehicule, Mecanicien mecanicien,
                      double coutPieces, double heuresTravail) {

        this.id = id;
        this.description = description;
        this.statut = statut;
        this.vehicule = vehicule;
        this.mecanicien = mecanicien;
        this.coutPieces = coutPieces;
        this.heuresTravail = heuresTravail;

        calculerCoutTotal();
    }

    // Méthode simple de calcul
    public void calculerCoutTotal() {
        if (mecanicien != null) {
            this.coutTotal = coutPieces + (heuresTravail * mecanicien.getTauxHoraire());
        }
    }

    // Getters et Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Vehicule getVehicule() {
        return vehicule;
    }

    public void setVehicule(Vehicule vehicule) {
        this.vehicule = vehicule;
    }

    public Mecanicien getMecanicien() {
        return mecanicien;
    }

    public void setMecanicien(Mecanicien mecanicien) {
        this.mecanicien = mecanicien;
        calculerCoutTotal();
    }

    public double getCoutPieces() {
        return coutPieces;
    }

    public void setCoutPieces(double coutPieces) {
        this.coutPieces = coutPieces;
        calculerCoutTotal();
    }

    public double getHeuresTravail() {
        return heuresTravail;
    }

    public void setHeuresTravail(double heuresTravail) {
        this.heuresTravail = heuresTravail;
        calculerCoutTotal();
    }

    public double getCoutTotal() {
        return coutTotal;
    }
}
