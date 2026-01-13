package com.carservicehub.dao;

import com.carservicehub.model.Part;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class PartDAO {
    private static final String FICHIER = "src/main/resources/data/parts.csv";

    public void sauvegarder(Part part) {
        try (FileWriter writer = new FileWriter(FICHIER, true)) {
            // id;nom;prix;quantite
            String ligne = part.getId() + ";" +
                    part.getNom() + ";" +
                    part.getPrixUnitaire() + ";" +
                    part.getQuantiteStock();
            writer.write(ligne + "\n");
        } catch (IOException e) {
            System.err.println("Erreur sauvegarde piece: " + e.getMessage());
        }
    }

    public List<Part> lireTous() {
        List<Part> pieces = new ArrayList<>();
        File file = new File(FICHIER);
        if (!file.exists()) {
            try {
                file.getParentFile().mkdirs();
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
            return pieces;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String ligne;
            while ((ligne = reader.readLine()) != null) {
                if (ligne.trim().isEmpty())
                    continue;
                String[] p = ligne.split(";");
                if (p.length >= 4) {
                    pieces.add(new Part(
                            Integer.parseInt(p[0]),
                            p[1],
                            Double.parseDouble(p[2]),
                            Integer.parseInt(p[3])));
                }
            }
        } catch (IOException e) {
            System.err.println("Erreur lecture pieces: " + e.getMessage());
        }
        return pieces;
    }

    public int genererNouvelId() {
        return lireTous().stream().mapToInt(Part::getId).max().orElse(0) + 1;
    }

    public void mettreAJour(Part partModifie) {
        List<Part> allParts = lireTous();
        try (FileWriter writer = new FileWriter(FICHIER)) { // Overwrite mode
            for (Part p : allParts) {
                if (p.getId() == partModifie.getId()) {
                    p = partModifie;
                }
                // id;nom;prix;quantite
                String ligne = p.getId() + ";" +
                        p.getNom() + ";" +
                        p.getPrixUnitaire() + ";" +
                        p.getQuantiteStock();
                writer.write(ligne + "\n");
            }
        } catch (IOException e) {
            System.err.println("Erreur mise à jour piece: " + e.getMessage());
        }
    }
}
