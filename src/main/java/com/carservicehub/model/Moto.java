package com.carservicehub.model;

public class Moto extends Vehicule {

    private int cylindree; // en cm3
    private boolean aSideCar; // petite cabine attachée sur le côté d’une moto

    // Constructeur vide
    public Moto() {
        super();
    }

    // Constructeur avec paramètres
    public Moto(int id, String immatriculation, String marque, String modele,
            int annee, int kilometrage, String statut, int clientId,
            int cylindree, boolean aSideCar) {

        super(id, immatriculation, marque, modele, annee, kilometrage, statut, clientId);
        this.cylindree = cylindree;
        this.aSideCar = aSideCar;
    }

    // Getters et Setters
    public int getCylindree() {
        return cylindree;
    }

    public void setCylindree(int cylindree) {
        this.cylindree = cylindree;
    }

    public boolean isaSideCar() {
        return aSideCar;
    }

    public void setaSideCar(boolean aSideCar) {
        this.aSideCar = aSideCar;
    }
}
