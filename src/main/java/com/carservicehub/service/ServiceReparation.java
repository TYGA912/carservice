package com.carservicehub.service;

import com.carservicehub.model.Reparation;
import com.carservicehub.dao.ReparationDAO;

import java.util.List;

public class ServiceReparation {

    private ReparationDAO reparationDAO;

    public ServiceReparation() {
        this.reparationDAO = new ReparationDAO();
    }

    public List<Reparation> getAllReparations() {
        List<Reparation> list = reparationDAO.lireToutes();
        VehiculeService vehiculeService = new VehiculeService();
        List<com.carservicehub.model.Vehicule> vehicules = vehiculeService.getAllVehicules();

        // Créer un ouvrier par défaut pour les calculs (mocké)
        com.carservicehub.model.Mecanicien m = new com.carservicehub.model.Mecanicien(1, "Jean", "Garage", "Général",
                50.0);

        for (Reparation r : list) {
            if (r.getVehicule() != null) {
                int vid = r.getVehicule().getId();
                vehicules.stream()
                        .filter(v -> v.getId() == vid)
                        .findFirst()
                        .ifPresent(r::setVehicule);
            }
            r.setMecanicien(m); // Attribuer un mécanicien pour que le coût total se calcule
        }
        return list;
    }

    public void updateReparation(Reparation r) {
        // Pour un CSV, on doit souvent tout réécrire car on ne peut pas modifier une
        // ligne au milieu facilement
        // Mais ici, on va juste append la nouvelle version... NON, ça créerait des
        // doublons.
        // On va réécrire le fichier complet.
        List<Reparation> all = getAllReparations();
        for (int i = 0; i < all.size(); i++) {
            if (all.get(i).getId() == r.getId()) {
                all.set(i, r);
                break;
            }
        }
        reinitialiserFichier(all);
    }

    private void reinitialiserFichier(List<Reparation> list) {
        // Supprimer le fichier et réenregistrer tout
        java.io.File file = new java.io.File("src/main/resources/data/reparations.csv");
        file.delete();
        for (Reparation r : list) {
            reparationDAO.sauvegarder(r);
        }
    }

    public void ajouterReparation(Reparation reparation) {
        if (reparation != null) {
            reparationDAO.sauvegarder(reparation);
        }
    }

    public int genererNouvelId() {
        List<Reparation> list = getAllReparations();
        return list.stream().mapToInt(Reparation::getId).max().orElse(0) + 1;
    }
}
