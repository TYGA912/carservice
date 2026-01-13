# Questions/Réponses Techniques - Logique du Projet

Ce document recense les questions "pièges" ou techniques que vos camarades ou le professeur pourraient poser sur la logique interne de votre code.

---

## 1. Architecture & MVC

**Q : Comment communiquent ta Vue (FXML) et ton Contrôleur (Java) ?**
**R :** "La liaison se fait via l'annotation `@FXML`. Dans le fichier FXML, chaque champ a un `fx:id` (ex: `txtNom`), et dans le contrôleur, j'ai une variable du même nom annotée `@FXML`. Pour les actions (boutons), j'utilise l'attribut `onAction` dans le FXML qui pointe vers une méthode publique du contrôleur (ex: `handleSave()`)."

**Q : Pourquoi avoir créé des fichiers DAO (Data Access Object) séparés ?**
**R :** "Pour respecter le principe de séparation des responsabilités. Le Contrôleur gère l'interface, le Modèle (POJO) gère les données, et le DAO gère uniquement la lecture/écriture dans les fichiers CSV. Si demain je veux passer sur une base SQL, je modifie juste le DAO, pas le reste de l'application."

---

## 2. Gestion des Fichiers CSV (Persistance)

**Q : Comment fais-tu pour modifier une seule ligne dans un fichier CSV (ex: changer le stock) ?**
**R :** "On ne peut pas modifier directement une ligne dans un fichier texte. Ma logique (dans `PartDAO.mettreAJour`) est la suivante :
1.  Je lis **tout** le fichier et je charge toutes les pièces dans une liste en mémoire (`List<Part>`).
2.  Je trouve la pièce à modifier dans cette liste et je change sa valeur.
3.  J'écrase (réécris) entièrement le fichier CSV avec la nouvelle liste mise à jour."

**Q : Que se passe-t-il si deux personnes modifient le fichier en même temps ?**
**R :** "C'est une des limites de mon système actuel. Avec des fichiers CSV simples, il n'y a pas de gestion de la concurrence (Locking). Si deux admins enregistrent en même temps, le dernier écrase le travail du premier. C'est pour ça qu'une base de données SGBD serait une évolution nécessaire."

**Q : Comment gères-tu les ID uniques sans base de données ?**
**R :** "J'ai créé une méthode `genererNouvelId()` dans mes DAO. Elle lit tous les éléments existants, trouve l'ID maximum actuel avec un Stream Java (`.mapToInt(Part::getId).max()`), et ajoute +1."

---

## 3. Logique Métier & Algorithmes

**Q : Dans le contrôleur Réparation, comment le stock diminue-t-il ?**
**R :** "Dans la méthode `handleAjoutPiece` :
1.  Je récupère la pièce sélectionnée et la quantité demandée.
2.  Je vérifie si `stockDisponible >= quantitéDemandée`.
3.  Si oui, je décrémente la quantité en mémoire.
4.  J'appelle `partService.update(part)` qui va déclencher la réécriture du fichier CSV des pièces.
5.  Ensuite, j'ajoute le coût de la pièce au total de la réparation."

**Q : Comment fonctionne la recherche/filtrage dans les tableaux ?**
**R :** "J'utilise les `FilteredList` de JavaFX. J'enveloppe ma liste de données (ObservableList) dans une FilteredList. J'ajoute un `Listener` sur la barre de recherche : à chaque caractère tapé, le prédicat (la règle de filtrage) se met à jour pour ne garder que les objets dont le nom ou l'ID contient le texte saisi."

---

## 4. JavaFX & Interface

**Q : À quoi sert la méthode `initialize()` dans tes contrôleurs ?**
**R :** "C'est une méthode de l'interface `Initializable`. Elle est appelée automatiquement par JavaFX juste après le chargement du fichier FXML. C'est là que je configure mes colonnes de tableaux (`cellValueFactory`) et que je charge les données initiales (via mes Services/DAO)."

**Q : Comment gères-tu la navigation entre les pages (ex: Login -> Admin) ?**
**R :** "J'utilise le `FXMLLoader`. Je charge le nouveau fichier FXML, je crée une nouvelle `Scene`, et je l'affecte au `Stage` (la fenêtre) principal. Pour passer des données (ex: l'utilisateur connecté), je peux récupérer le contrôleur de la nouvelle vue via `loader.getController()` et appeler une méthode d'initialisation avant d'afficher la scène."

---

## 5. Programmation Orientée Objet (POO)

**Q : Où utilises-tu le polymorphisme ou l'héritage ?**
**R :** "J'ai une classe mère `Vehicule` et des classes filles `Voiture`, `Moto`, `Camion` (si implémenté). Cela me permet de manipuler une liste générique `List<Vehicule>` dans mon contrôleur, tout en ayant des comportements spécifiques si nécessaire (bien que pour ce projet simple, les différences soient minimes dans le CSV)."
