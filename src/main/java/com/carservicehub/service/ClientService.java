package com.carservicehub.service;

import com.carservicehub.dao.ClientDAO;
import com.carservicehub.model.Client;
import java.util.List;

public class ClientService {

    private ClientDAO clientDAO;

    public ClientService() {
        this.clientDAO = new ClientDAO();
    }

    public List<Client> getAllClients() {
        return clientDAO.lireTous();
    }

    public void addClient(String prenom, String nom, String telephone, String email) {
        Client client = new Client();
        client.setId(clientDAO.genererNouvelId());
        client.setPrenom(prenom);
        client.setNom(nom);
        client.setTelephone(telephone);
        client.setEmail(email);

        clientDAO.sauvegarder(client);
    }
}
