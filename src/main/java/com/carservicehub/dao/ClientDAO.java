package com.carservicehub.dao;

import com.carservicehub.model.Client;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ClientDAO {

    private static final String FICHIER = "src/main/resources/data/clients.csv";

    // Sauvegarder (Ajouter) un client
    public void sauvegarder(Client client) {
        // En mode 'append' (true)
        try (FileWriter writer = new FileWriter(FICHIER, true)) {
            // Format: id;prenom;nom;telephone;email
            String ligne = client.getId() + ";" +
                    client.getPrenom() + ";" +
                    client.getNom() + ";" +
                    client.getTelephone() + ";" +
                    client.getEmail();

            writer.write(ligne + "\n");
        } catch (IOException e) {
            System.err.println("Erreur sauvegarde client: " + e.getMessage());
        }
    }

    // Lire tous les clients
    public List<Client> lireTous() {
        List<Client> clients = new ArrayList<>();
        File file = new File(FICHIER);

        // Créer le fichier s'il n'existe pas
        if (!file.exists()) {
            try {
                file.getParentFile().mkdirs();
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
            return clients;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String ligne;
            while ((ligne = reader.readLine()) != null) {
                if (ligne.trim().isEmpty())
                    continue;

                String[] p = ligne.split(";");
                if (p.length >= 5) {
                    Client c = new Client(
                            Integer.parseInt(p[0]), // ID
                            p[1], // Prenom
                            p[2], // Nom
                            p[3], // Tel
                            p[4] // Email
                    );
                    clients.add(c);
                }
            }
        } catch (IOException e) {
            System.err.println("Erreur lecture clients: " + e.getMessage());
        }
        return clients;
    }

    // Générer un nouvel ID simple (Max ID + 1)
    public int genererNouvelId() {
        List<Client> clients = lireTous();
        int maxId = 0;
        for (Client c : clients) {
            if (c.getId() > maxId)
                maxId = c.getId();
        }
        return maxId + 1;
    }
}
