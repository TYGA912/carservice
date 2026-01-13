package com.carservicehub.model;

public class Camion extends Vehicule {

    private double capaciteChargement; // en tonnes
    private int nombreEssieux;

    // Constructeur vide
    public Camion() {
        super();
    }

    // Constructeur avec paramètres
    public Camion(int id, String immatriculation, String marque, String modele,
            int annee, int kilometrage, String statut, int clientId,
            double capaciteChargement, int nombreEssieux) {

        super(id, immatriculation, marque, modele, annee, kilometrage, statut, clientId);
        this.capaciteChargement = capaciteChargement;
        this.nombreEssieux = nombreEssieux;
    }

    // Getters et Setters
    public double getCapaciteChargement() {
        return capaciteChargement;
    }

    public void setCapaciteChargement(double capaciteChargement) {
        this.capaciteChargement = capaciteChargement;
    }

    public int getNombreEssieux() {
        return nombreEssieux;
    }

    public void setNombreEssieux(int nombreEssieux) {
        this.nombreEssieux = nombreEssieux;
    }
}
