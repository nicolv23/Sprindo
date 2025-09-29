# Récits Utilisateurs

## Itération-01 : Créer la structure du projet selon le modèle MVC

### Description
Permettre à l'utilisateur de structurer le projet en suivant le modèle de conception MVC (Modèle-Vue-Contrôleur), pour séparer les préoccupations et faciliter la gestion du code.

**En tant que** développeur  
**Je veux** créer la structure du projet selon le modèle MVC  
**Afin de** mieux organiser et gérer le code, tout en permettant une maintenance plus facile et une évolution future du projet.

### Critères d'acceptation
- La structure du projet doit inclure les répertoires suivants : `Modele`, `Vue`, `Controleur`.
- Le modèle doit être bien défini pour séparer les données de l'application.
- La vue doit être responsable de l'affichage des données et de l'interface utilisateur.
- Le contrôleur doit gérer la logique métier et l'interaction entre le modèle et la vue.
- Le projet doit être documenté dans le fichier **DoR.md** pour expliquer la structure MVC.

---

## Itération-19 : Création du modèle Sprint.java

### Description
Permettre à l'utilisateur de créer un modèle Sprint en Java pour gérer les informations relatives à chaque sprint dans un projet.

**En tant que** développeur  
**Je veux** créer le modèle Sprint.java  
**Afin de** pouvoir gérer les informations du sprint (nom, date de début, date de fin, etc.) au sein de l'application.

### Critères d'acceptation
- Le modèle `Sprint.java` doit inclure les attributs nécessaires (id, nom, date de début, date de fin, etc.).
- Des méthodes doivent être présentes pour accéder aux données (getters et setters).
- Les validations des données (par exemple, les dates valides) doivent être effectuées.
- Le modèle doit être testé pour s'assurer de son bon fonctionnement.
- Le fichier **DoR.md** doit documenter les détails du modèle `Sprint.java`.

---

## Itération-15 : Implémentation de SprintImpl

### Description
Permettre à l'utilisateur de créer une implémentation de l'interface `Sprint` pour gérer les opérations liées aux sprints dans le projet.

**En tant que** développeur  
**Je veux** implémenter `SprintImpl`  
**Afin de** réaliser les opérations associées aux sprints comme la création, modification, suppression et récupération des sprints.

### Critères d'acceptation
- L'implémentation `SprintImpl` doit implémenter l'interface `Sprint`.
- Les opérations telles que `createSprint()`, `updateSprint()`, `deleteSprint()`, `getSprintById()` doivent être fonctionnelles.
- Des exceptions doivent être gérées correctement, par exemple, pour des sprints non trouvés ou des conflits de dates.
- Le code doit être testé avec des tests unitaires pour chaque méthode.
- Le fichier **DoR.md** doit documenter la classe `SprintImpl` et les opérations qu'elle effectue.

---

## Itération-29 : Documenter le fichier Équipe.md

### Description
Permettre à l'utilisateur de documenter les rôles, les membres et la charte de l'équipe dans un fichier **Équipe.md** pour clarifier les responsabilités et les objectifs de l'équipe.

**En tant que** propriétaire du produit (PO)
**Je veux** documenter les rôles, membres et la charte de l'équipe dans un fichier **Équipe.md**  
**Afin de** garantir que chaque membre de l'équipe comprend bien ses responsabilités et l'organisation du travail.

### Critères d'acceptation
- Le fichier **Équipe.md** doit inclure les informations suivantes :
    - Une description des rôles de chaque membre de l'équipe.
    - Une liste des membres de l'équipe.
    - La charte de l'équipe (objectifs, règles de fonctionnement, etc.).
- Le fichier **Équipe.md** doit être clair, précis et à jour.
- Toute modification dans le fichier doit être revue et validée par le responsable de l'équipe.

---

