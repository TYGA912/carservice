package com.carservicehub.controller;

import com.carservicehub.model.RendezVous;
import com.carservicehub.service.ServiceRendezVous;

import java.util.List;

public class RendezVousController {

    private ServiceRendezVous serviceRendezVous;

    public RendezVousController(ServiceRendezVous serviceRendezVous) {
        this.serviceRendezVous = serviceRendezVous;
    }

    // Créer un rendez-vous
    public void creerRendezVous(RendezVous rendezVous) {
        serviceRendezVous.ajouterRendezVous(rendezVous);
    }

    // Afficher tous les rendez-vous
    public List<RendezVous> afficherTousLesRendezVous() {
        return serviceRendezVous.getTousLesRendezVous();
    }

    // Rechercher un rendez-vous par id
    public RendezVous rechercherRendezVous(int id) {
        return serviceRendezVous.trouverParId(id);
    }

    // Afficher les rendez-vous à venir
    public List<RendezVous> afficherRendezVousAVenir() {
        return serviceRendezVous.getRendezVousAVenir();
    }
}
