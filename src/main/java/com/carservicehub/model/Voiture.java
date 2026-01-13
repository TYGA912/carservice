package com.carservicehub.model;

public class Voiture extends Vehicule {

    private int nombrePortes;
    private String typeCarburant;

    // Constructeur vide
    public Voiture() {
        super();
    }

    // Constructeur avec paramètres
    public Voiture(int id, String immatriculation, String marque, String modele,
            int annee, int kilometrage, String statut, int clientId,
            int nombrePortes, String typeCarburant) {

        super(id, immatriculation, marque, modele, annee, kilometrage, statut, clientId);
        this.nombrePortes = nombrePortes;
        this.typeCarburant = typeCarburant;
    }

    // Getters et Setters
    public int getNombrePortes() {
        return nombrePortes;
    }

    public void setNombrePortes(int nombrePortes) {
        this.nombrePortes = nombrePortes;
    }

    public String getTypeCarburant() {
        return typeCarburant;
    }

    public void setTypeCarburant(String typeCarburant) {
        this.typeCarburant = typeCarburant;
    }
}
