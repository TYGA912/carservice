# CarService Hub - Système de Gestion de Garage 🚗🛠️

Bienvenue dans **CarService Hub**, une application JavaFX complète pour la gestion d'un atelier de réparation automobile.

## Architecture du Projet

Le projet suit une architecture stricte en **4 couches** pour assurer une séparation nette des responsabilités :
1.  **Modèle** : Représentation des données (`Client`, `Vehicule`, `Reparation`, etc.).
2.  **DAO (Data Access Object)** : Persistance des données via fichiers CSV.
3.  **Service** : Logique métier (calculs, relations entre objets).
4.  **Contrôleur** : Interface utilisateur (JavaFX / FXML).

## Fonctionnalités Principales

-   📊 **Dashboard Global** : Vue d'ensemble des revenus, clients et alertes de stock.
-   👥 **Gestion Clients** : Base de données des clients du garage.
-   🚗 **Gestion Véhicules** : Suivi des véhicules par client (Plaque, Marque, Modèle).
-   🛠️ **Module Réparations** : Création de diagnostics et suivi des travaux (Pièces + Main d'œuvre).
-   📦 **Gestion du Stock** : Inventaire des pièces et liste des fournisseurs.
-   🧾 **Facturation** : Génération automatique de factures à partir des réparations terminées.

## Installation et Exécution

1.  Assurez-vous d'avoir **JDK 17** ou supérieur installé.
2.  Importez le projet en tant que projet **Maven**.
3.  Lancez l'application via la classe : `com.carservicehub.Launcher`

---
*Projet réalisé dans le cadre du module Java Avancé.*
