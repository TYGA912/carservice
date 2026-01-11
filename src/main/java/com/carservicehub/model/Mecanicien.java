package com.carservicehub.model;

public class Mecanicien {

    private int id;
    private String prenom;
    private String nom;
    private String specialite;
    private double tauxHoraire;

    // Constructeur vide
    public Mecanicien() {
    }

    // Constructeur avec paramètres
    public Mecanicien(int id, String prenom, String nom, String specialite, double tauxHoraire) {
        this.id = id;
        this.prenom = prenom;
        this.nom = nom;
        this.specialite = specialite;
        this.tauxHoraire = tauxHoraire;
    }

    // Getters et Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getSpecialite() {
        return specialite;
    }

    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }

    public double getTauxHoraire() {
        return tauxHoraire;
    }

    public void setTauxHoraire(double tauxHoraire) {
        this.tauxHoraire = tauxHoraire;
    }
}
