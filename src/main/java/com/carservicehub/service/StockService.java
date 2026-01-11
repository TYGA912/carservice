package com.carservicehub.service;

import com.carservicehub.dao.PartDAO;
import com.carservicehub.dao.SupplierDAO;
import com.carservicehub.model.Part;
import com.carservicehub.model.Supplier;
import java.util.List;

public class StockService {
    private PartDAO partDAO;
    private SupplierDAO supplierDAO;

    public StockService() {
        this.partDAO = new PartDAO();
        this.supplierDAO = new SupplierDAO();
    }

    // Pièces
    public List<Part> getAllParts() {
        return partDAO.lireTous();
    }

    public void addPart(String nom, double prix, int quantite) {
        Part p = new Part(partDAO.genererNouvelId(), nom, prix, quantite);
        partDAO.sauvegarder(p);
    }

    // Fournisseurs
    public List<Supplier> getAllSuppliers() {
        return supplierDAO.lireTous();
    }

    public void addSupplier(String nom, String contact, String reference) {
        Supplier s = new Supplier(supplierDAO.genererNouvelId(), nom, contact, reference);
        supplierDAO.sauvegarder(s);
    }
}
