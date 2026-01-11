package com.carservicehub.dao;

import com.carservicehub.model.RendezVous;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;

public class RendezVousDAO {

    private static final String FICHIER = "src/main/resources/data/rendezvous.csv";

    // Sauvegarder un rendez-vous
    public void sauvegarder(RendezVous rendezVous) {
        try (FileWriter writer = new FileWriter(FICHIER, true)) {

            String ligne = rendezVous.getId() + ";" +
                    rendezVous.getDateHeure() + ";" +
                    rendezVous.getStatut();

            writer.write(ligne + "\n");

        } catch (IOException e) {
            System.out.println("Erreur lors de la sauvegarde du rendez-vous");
        }
    }

    // Lire tous les rendez-vous
    public List<RendezVous> lireTous() {
        List<RendezVous> rendezVousList = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(FICHIER))) {

            String ligne;
            while ((ligne = reader.readLine()) != null) {

                String[] parties = ligne.split(";");

                RendezVous r = new RendezVous();
                r.setId(Integer.parseInt(parties[0]));
                r.setDateHeure(LocalDateTime.parse(parties[1]));
                r.setStatut(parties[2]);

                rendezVousList.add(r);
            }

        } catch (IOException e) {
            System.out.println("Erreur lors de la lecture du fichier CSV des rendez-vous");
        }

        return rendezVousList;
    }
}
