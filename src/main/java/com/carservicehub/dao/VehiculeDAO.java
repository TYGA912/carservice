package com.carservicehub.dao;

import com.carservicehub.model.Vehicule;
import com.carservicehub.model.Voiture;
// Note: For simplicity in this phase, we instantiate 'Voiture' for all vehicles 
// or we could add a type field. keeping it simple.

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class VehiculeDAO {

    private static final String FICHIER = "src/main/resources/data/vehicles.csv";

    public void sauvegarder(Vehicule vehicule) {
        try (FileWriter writer = new FileWriter(FICHIER, true)) {
            // id;immat;marque;modele;annee;kilometrage;statut;clientId
            String ligne = vehicule.getId() + ";" +
                    vehicule.getImmatriculation() + ";" +
                    vehicule.getMarque() + ";" +
                    vehicule.getModele() + ";" +
                    vehicule.getAnnee() + ";" +
                    vehicule.getKilometrage() + ";" +
                    vehicule.getStatut() + ";" +
                    vehicule.getClientId();

            writer.write(ligne + "\n");
        } catch (IOException e) {
            System.err.println("Erreur sauvegarde vehicule: " + e.getMessage());
        }
    }

    public List<Vehicule> lireTous() {
        List<Vehicule> vehicules = new ArrayList<>();
        File file = new File(FICHIER);

        if (!file.exists()) {
            try {
                file.getParentFile().mkdirs();
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
            return vehicules;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String ligne;
            while ((ligne = reader.readLine()) != null) {
                if (ligne.trim().isEmpty())
                    continue;
                String[] p = ligne.split(";");
                if (p.length >= 7) {
                    // Defaulting to Voiture for now as generic concrete implementation
                    Voiture v = new Voiture();
                    v.setId(Integer.parseInt(p[0]));
                    v.setImmatriculation(p[1]);
                    v.setMarque(p[2]);
                    v.setModele(p[3]);
                    v.setAnnee(Integer.parseInt(p[4]));
                    v.setKilometrage(Integer.parseInt(p[5]));
                    v.setStatut(p[6]);

                    if (p.length >= 8) {
                        v.setClientId(Integer.parseInt(p[7]));
                    }

                    vehicules.add(v);
                }
            }
        } catch (IOException e) {
            System.err.println("Erreur lecture vehicules: " + e.getMessage());
        }
        return vehicules;
    }

    public int genererNouvelId() {
        List<Vehicule> list = lireTous();
        return list.stream().mapToInt(Vehicule::getId).max().orElse(0) + 1;
    }
}
