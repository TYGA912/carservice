package com.carservicehub.dao;

import com.carservicehub.model.Supplier;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class SupplierDAO {
    private static final String FICHIER = "src/main/resources/data/suppliers.csv";

    public void sauvegarder(Supplier supplier) {
        try (FileWriter writer = new FileWriter(FICHIER, true)) {
            // id;nom;contact;reference
            String ligne = supplier.getId() + ";" +
                    supplier.getNom() + ";" +
                    supplier.getContact() + ";" +
                    supplier.getReference();
            writer.write(ligne + "\n");
        } catch (IOException e) {
            System.err.println("Erreur sauvegarde fournisseur: " + e.getMessage());
        }
    }

    public List<Supplier> lireTous() {
        List<Supplier> suppliers = new ArrayList<>();
        File file = new File(FICHIER);
        if (!file.exists()) {
            try {
                file.getParentFile().mkdirs();
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
            return suppliers;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String ligne;
            while ((ligne = reader.readLine()) != null) {
                if (ligne.trim().isEmpty())
                    continue;
                String[] p = ligne.split(";");
                if (p.length >= 4) {
                    suppliers.add(new Supplier(
                            Integer.parseInt(p[0]),
                            p[1],
                            p[2],
                            p[3]));
                }
            }
        } catch (IOException e) {
            System.err.println("Erreur lecture fournisseurs: " + e.getMessage());
        }
        return suppliers;
    }

    public int genererNouvelId() {
        return lireTous().stream().mapToInt(Supplier::getId).max().orElse(0) + 1;
    }
}
