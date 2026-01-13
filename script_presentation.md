# Script de Soutenance - Projet "CarService Hub"

Ce document sert de guide pour votre présentation orale. Il ne faut pas lire le texte mot à mot, mais s'en servir comme fil conducteur.

---

## 1. Slide de Titre (30 secondes)
**Action :** Afficher la slide de titre.
**Discours :**
"Bonjour à tous, Messieurs les membres du jury.
Je suis ravi de vous présenter aujourd'hui mon projet de fin d'année intitulé **CarService Hub**.
Il s'agit d'une application de gestion de garage automobile que j'ai conçue et développée dans le cadre du module Java Avancé, sous l'encadrement de Monsieur Hirchoua."

---

## 2. Plan (30 secondes)
**Action :** Passer à la slide sommaire.
**Discours :**
"Pour cette présentation, nous suivrons le plan suivant :
Nous débuterons par le **contexte et la problématique** qui ont motivé ce projet.
Nous enchaînerons sur **l'analyse et la conception** architecturale.
Ensuite, nous ferons un point sur les **choix techniques** et l'implémentation.
Nous passerons à une **démonstration** des interfaces principales.
Et nous terminerons par une **conclusion** et quelques perspectives d'évolution."

---

## 3. Contexte et Problématique (1 minute)
**Action :** Slide "Introduction et Contexte".
**Discours :**
"Commençons par le contexte. Un garage automobile gère au quotidien une multitude d'informations : des fiches clients, un stock de pièces détachées et le planning des réparations.
Souvent, cette gestion se fait encore manuellement ou sur des fichiers Excel éparpillés, ce qui mène inévitablement à des erreurs de facturation ou des oublis.

La problématique était donc la suivante : **Comment concevoir une application centralisée et robuste permettant de fluidifier tout ce flux de travail, de l'accueil du client jusqu'à la facturation ?**"

---

## 4. Objectifs (1 minute)
**Action :** Slide "Objectifs".
**Discours :**
"Pour répondre à ce besoin, j'ai fixé quatre objectifs majeurs pour CarService Hub :
1.  **Centraliser** toutes les données (Clients et Véhicules) en un seul endroit.
2.  **Automatiser** la gestion des stocks : chaque pièce utilisée dans une réparation doit être automatiquement déduite du stock.
3.  **Sécuriser** l'accès : un mécanicien ne doit pas voir les données financières réservées au responsable.
4.  Et enfin, offrir un outil de **pilotage** via un Tableau de Bord interactif."

---

## 5. Architecture n-tiers & MVC (1 minute 30)
**Action :** Slide "Analyse et Conception".
**Discours :**
"Passons à la conception. J'ai structuré l'application selon le patron de conception **MVC (Modèle-Vue-Contrôleur)**.
*   **Le Modèle** contient nos objets métier commes les Clients ou les Réparations (nos POJO).
*   **La Vue** est gérée en FXML avec JavaFX, ce qui sépare totalement le design du code.
*   **Le Contrôleur** fait le lien entre les deux.

Cette architecture garantit que le code est maintenable et évolutif."

---

## 6. Diagrammes UML (1 minute)
**Action :** Slide "Diagrammes" (Cas d'utilisation / Séquence).
**Discours :**
"En termes de modélisation UML, on distingue clairement deux acteurs :
*   Le **Responsable**, qui a une vue globale administrative.
*   Le **Mécanicien**, qui a une vue opérationnelle.
Le diagramme de séquence ici présent illustre le flux typique : Le responsable crée une réparation, et le mécanicien la récupère pour la traiter."

---

## 7. Choix Techniques (1 minute)
**Action :** Slide "Étude Technique".
**Discours :**
"Côté technique, j'ai choisi une stack moderne de l'écosystème Java :
*   **Java 21** pour le backend, profitant des dernières nouveautés comme les `Records` ou les `Streams`.
*   **JavaFX 17** pour une interface utilisateur riche et réactive.
*   Et un point important : la persistance se fait via des **fichiers CSV**.
Ce choix permet une portabilité totale : l'application n'a pas besoin d'installation complexe de serveur SQL pour fonctionner, il suffit de copier le dossier."

---

## 8. Démonstration (2 à 3 minutes)
**Action :** Faites défiler les slides de captures d'écran.
**Discours :**
*   *(Slide Login)* : "L'application s'ouvre sur une authentification sécurisée qui redirige l'utilisateur selon son rôle."
*   *(Slide Dashboard)* : "Voici le tableau de bord de l'administrateur. On y voit immédiatement les alertes de stock critique en rouge, ce qui permet de réagir vite."
*   *(Slide Atelier)* : "Ici, on gère les fiches de réparation. On assigne un véhicule et on décrit la panne."
*   *(Slide Mécanicien)* : "Et voici l'interface du mécanicien. C'est sa 'To-Do List'. Quand il ajoute une pièce pour réparer, le stock diminue automatiquement en arrière-plan."

---

## 9. Conclusion (1 minute)
**Action :** Slide de fin.
**Discours :**
"Pour conclure, ce projet m'a permis de mettre en pratique l'ensemble des concepts vus en cours, de l'UML jusqu'au déploiement.
L'application est aujourd'hui fonctionnelle et répond au cahier des charges.

Pour aller plus loin, j'envisagerais deux évolutions :
1.  Le passage à une vraie base de données SQL pour gérer de très gros volumes.
2.  Et pourquoi pas une version mobile pour les mécaniciens dans l'atelier.

Merci de votre attention, je suis à votre disposition pour vos questions."

---

## Conseils pour les Questions/Réponses (Q&A)

**Q: Pourquoi pas une base de données MySQL ?**
R: "Pour ce projet, la contrainte était la portabilité et la légèreté. Le CSV permet de lancer l'app partout sans installer WAMP/XAMPP. Mais mon architecture DAO est prête pour basculer vers SQL facilement."

**Q: Comment gérez-vous la sécurité des mots de passe ?**
R: "Actuellement ils sont stockés en clair ou hashés simplement (selon votre code), c'est un point d'amélioration pour une V2."

**Q: Qu'est-ce qui a été le plus difficile ?**
R: "La synchronisation entre les vues (par exemple mettre à jour le dashboard quand on modifie un stock ailleurs) a demandé une bonne gestion des Contrôleurs JavaFX."
