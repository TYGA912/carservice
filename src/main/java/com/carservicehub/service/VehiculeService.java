package com.carservicehub.service;

import com.carservicehub.dao.VehiculeDAO;
import com.carservicehub.model.Vehicule;
import com.carservicehub.model.Voiture;
import java.util.List;

public class VehiculeService {

    private VehiculeDAO vehiculeDAO;

    public VehiculeService() {
        this.vehiculeDAO = new VehiculeDAO();
    }

    public List<Vehicule> getAllVehicules() {
        return vehiculeDAO.lireTous();
    }

    public void addVoiture(String immat, String marque, String modele, int annee, int km, int clientId) {
        Voiture v = new Voiture();
        v.setId(vehiculeDAO.genererNouvelId());
        v.setImmatriculation(immat);
        v.setMarque(marque);
        v.setModele(modele);
        v.setAnnee(annee);
        v.setKilometrage(km);
        v.setStatut("En attente");
        v.setClientId(clientId);

        vehiculeDAO.sauvegarder(v);
    }
}
