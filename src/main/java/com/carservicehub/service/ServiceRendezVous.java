package com.carservicehub.service;

import com.carservicehub.model.RendezVous;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
/**lier le dao(l'assistant) avec le serviceRendezVous (chef) */
import com.carservicehub.dao.RendezVousDAO;

public class ServiceRendezVous {

    /*chaque service rendez vous est liée a un rendez vous exact */
    private RendezVousDAO rendezVousDAO;


    private List<RendezVous> rendezVousList;

    public ServiceRendezVous() {
        rendezVousList = new ArrayList<>();
        rendezVousDAO = new RendezVousDAO();
    }

    // Ajouter un rendez-vous
    public void ajouterRendezVous(RendezVous rendezVous) {
        if (rendezVous != null) {
            rendezVousList.add(rendezVous);
            rendezVousDAO.sauvegarder(rendezVous);
        }
    }

    // Retourner tous les rendez-vous
    public List<RendezVous> getTousLesRendezVous() {
        return rendezVousList;
    }

    // Rechercher un rendez-vous par id
    public RendezVous trouverParId(int id) {
        for (RendezVous rdv : rendezVousList) {
            if (rdv.getId() == id) {
                return rdv;
            }
        }
        return null;
    }

    // Retourner les rendez-vous à venir
    public List<RendezVous> getRendezVousAVenir() {
        List<RendezVous> resultats = new ArrayList<>();
        LocalDateTime maintenant = LocalDateTime.now();

        for (RendezVous rdv : rendezVousList) {
            if (rdv.getDateHeure().isAfter(maintenant)) {
                resultats.add(rdv);
            }
        }
        return resultats;
    }
}
