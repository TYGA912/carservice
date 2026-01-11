/*service facture= respo des factures */
package com.carservicehub.service;

import com.carservicehub.model.Facture;

import java.util.ArrayList;
import java.util.List;
/**pour lier servicefacture (le chef) avec FactureDAO.java
(assistant) */
import com.carservicehub.dao.FactureDAO;

public class ServiceFacture {

    /* chaque service facture est liée a une facture exacte */
    private FactureDAO factureDAO;

    private List<Facture> factures;

    public ServiceFacture() {
        factures = new ArrayList<>();
        factureDAO = new FactureDAO();
    }

    // Ajouter une facture
    public void ajouterFacture(Facture facture) {
        if (facture != null) {
            factures.add(facture);
            factureDAO.sauvegarder(facture);
        }
    }

    public List<Facture> getAllFactures() {
        List<Facture> list = factureDAO.lireToutes();
        ServiceReparation serviceReparation = new ServiceReparation();
        List<com.carservicehub.model.Reparation> reps = serviceReparation.getAllReparations();

        for (Facture f : list) {
            if (f.getReparation() != null) {
                int rid = f.getReparation().getId();
                reps.stream()
                        .filter(r -> r.getId() == rid)
                        .findFirst()
                        .ifPresent(f::setReparation);
            }
        }
        return list;
    }

    public int genererNouvelId() {
        return getAllFactures().stream().mapToInt(Facture::getId).max().orElse(0) + 1;
    }

    public void creerFacture(com.carservicehub.model.Reparation r) {
        Facture f = new Facture(genererNouvelId(), java.time.LocalDate.now(), r);
        factureDAO.sauvegarder(f);
    }
}
