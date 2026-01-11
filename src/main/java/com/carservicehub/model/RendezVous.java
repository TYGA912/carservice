package com.carservicehub.model;

//Représente date + heure
import java.time.LocalDateTime;

public class RendezVous {

    private int id;
    private LocalDateTime dateHeure;
    private String statut;

    //liaison avec un vehicule precis 
    private Vehicule vehicule;

    // Constructeur vide
    public RendezVous() {
    }

    // Constructeur avec paramètres
    public RendezVous(int id, LocalDateTime dateHeure, String statut, Vehicule vehicule) {
        this.id = id;
        this.dateHeure = dateHeure;
        this.statut = statut;
        this.vehicule = vehicule;
    }

    // Getters et Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDateTime getDateHeure() {
        return dateHeure;
    }

    public void setDateHeure(LocalDateTime dateHeure) {
        this.dateHeure = dateHeure;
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
}
