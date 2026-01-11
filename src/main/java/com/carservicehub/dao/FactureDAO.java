package com.carservicehub.dao;

import com.carservicehub.model.Facture;
import com.carservicehub.model.Reparation;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

public class FactureDAO {

    private static final String FICHIER = "src/main/resources/data/factures.csv";

    // Sauvegarder une facture dans le fichier CSV
    public void sauvegarder(Facture facture) {
        try (FileWriter writer = new FileWriter(FICHIER, true)) {
            // id;date;montant;payee;reparationId
            String ligne = facture.getId() + ";" +
                    facture.getDateFacture() + ";" +
                    facture.getMontant() + ";" +
                    facture.isPayee() + ";" +
                    (facture.getReparation() != null ? facture.getReparation().getId() : -1);

            writer.write(ligne + "\n");
        } catch (IOException e) {
            System.err.println("Erreur sauvegarde facture: " + e.getMessage());
        }
    }

    // Lire toutes les factures
    public List<Facture> lireToutes() {
        List<Facture> factures = new ArrayList<>();
        File file = new File(FICHIER);
        if (!file.exists())
            return factures;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String ligne;
            while ((ligne = reader.readLine()) != null) {
                if (ligne.trim().isEmpty())
                    continue;
                String[] p = ligne.split(";");
                if (p.length >= 5) {
                    Facture f = new Facture();
                    f.setId(Integer.parseInt(p[0]));
                    f.setDateFacture(LocalDate.parse(p[1]));
                    f.setPayee(Boolean.parseBoolean(p[3]));

                    // Proxy reparation to hold ID
                    Reparation r = new Reparation();
                    r.setId(Integer.parseInt(p[4]));
                    f.setReparation(r);

                    factures.add(f);
                }
            }
        } catch (IOException e) {
            System.err.println("Erreur lecture factures: " + e.getMessage());
        }
        return factures;
    }
}
