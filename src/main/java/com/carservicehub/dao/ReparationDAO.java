package com.carservicehub.dao;

import com.carservicehub.model.Reparation;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ReparationDAO {

    private static final String FICHIER = "src/main/resources/data/reparations.csv";

    // Sauvegarder une réparation dans le fichier CSV
    public void sauvegarder(Reparation reparation) {
        try (FileWriter writer = new FileWriter(FICHIER, true)) {
            // id;desc;statut;vehiculeId;coutPieces;heures;coutTotal
            String ligne = reparation.getId() + ";" +
                    reparation.getDescription() + ";" +
                    reparation.getStatut() + ";" +
                    (reparation.getVehicule() != null ? reparation.getVehicule().getId() : -1) + ";" +
                    reparation.getCoutPieces() + ";" +
                    reparation.getHeuresTravail() + ";" +
                    reparation.getCoutTotal();

            writer.write(ligne + "\n");
        } catch (IOException e) {
            System.err.println("Erreur sauvegarde réparation: " + e.getMessage());
        }
    }

    // Lire toutes les réparations
    public List<Reparation> lireToutes() {
        List<Reparation> reparations = new ArrayList<>();
        File file = new File(FICHIER);
        if (!file.exists())
            return reparations;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String ligne;
            while ((ligne = reader.readLine()) != null) {
                if (ligne.trim().isEmpty())
                    continue;
                String[] p = ligne.split(";");
                if (p.length >= 7) {
                    Reparation r = new Reparation();
                    r.setId(Integer.parseInt(p[0]));
                    r.setDescription(p[1]);
                    r.setStatut(p[2]);

                    // Proxy vehicle to hold the ID for the Service to link later
                    com.carservicehub.model.Voiture v = new com.carservicehub.model.Voiture();
                    v.setId(Integer.parseInt(p[3]));
                    r.setVehicule(v);

                    r.setCoutPieces(Double.parseDouble(p[4]));
                    r.setHeuresTravail(Double.parseDouble(p[5]));
                    reparations.add(r);
                }
            }
        } catch (IOException e) {
            System.err.println("Erreur lecture réparations: " + e.getMessage());
        }
        return reparations;
    }
}
