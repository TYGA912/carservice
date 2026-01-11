package com.carservicehub.model;

public class Supplier {
    private int id;
    private String nom;
    private String contact;
    private String reference;

    public Supplier() {
    }

    public Supplier(int id, String nom, String contact, String reference) {
        this.id = id;
        this.nom = nom;
        this.contact = contact;
        this.reference = reference;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }
}
