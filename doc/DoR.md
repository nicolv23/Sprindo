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

## Iteration-20 : Création du modèle Tache.java

### Description
En tant que développeur,
je veux modéliser une tâche avec ses attributs (id, titre, description, statut, assigné) afin de pouvoir la gérer dans les sprints.

### Critères d'acceptation
- La classe contient uniquement les attributs spécifiés dans l’énoncé (id, titre, description, statut, assigneA).
- Getters et setters générés pour chaque attribut.
- Constructeur complet disponible.
- La méthode toString affiche toutes les informations d’une tâche.
  Priorité : Medium
  Story Points : 3

---

## Iteration-16 : Implémentation de TacheImpl

### Description
En tant que développeur,
je veux pouvoir ajouter afficher, assigner, modifier et supprimer des tâches dans un sprint afin de suivre l’avancement du projet.

### Critères d'acceptation
- ajouterTache ajoute une tâche si l’ID est unique.
- getTache retourne une tâche précise ou null.
- getTachesParSprint retourne toutes les tâches d’un sprint.
- assignerTache associe un utilisateur à la tâche (erreur si utilisateur inexistant).
- changerStatut modifie le statut de la tâche.
- supprimerTache retire une tâche définitivement.
- Chaque action est testée avec cas normal + cas d’erreur.
  Priorité : High
  Story Points : 4

---

## Iteration-8 : Ajouter une tâche à un sprint

### Description
En tant que développeur,
je veux ajouter une tâche dans un sprint existant,
afin de détailler le travail à accomplir et de suivre son avancement.

### Critères d'acceptation
- Lors de la création, il est obligatoire de saisir : ID de la tâche, titre, description, et statut initial.
- La tâche est correctement enregistrée et rattachée au sprint choisi.
- Si l’ID de la tâche existe déjà dans ce sprint, un message d’erreur s’affiche et la tâche n’est pas ajoutée.
- Une fois ajoutée, la tâche apparaît dans la liste des tâches du sprint.
- La tâche peut être créée avec ou sans utilisateur assigné (optionnel).
  Priorité : Hight
  Story Points : 4

---

## Iteration-9 : Afficher les tâches d’un sprint

### Description
En tant que développeur,
je veux consulter la liste des tâches d’un sprint,
afin de suivre l’avancement du travail et visualiser les responsabilités.

### Critères d'acceptation
- Lorsque je saisis l’ID du projet et de son sprint, la liste des tâches de ce sprint est affichée en console.
- Pour chaque tâche, les informations suivantes sont visibles : ID, titre, description, statut, et utilisateur assigné(s’il y en a un).
- Si le sprint n’a aucune tâche, un message « Aucune tâche trouvée » s’affiche.
- Si l’ID du projet ou du sprint est invalide, un message d’erreur s’affiche.
  Priorité : Hight
  Story Points : 4

---

## Iteration-12 Modifier le statut d’une tâche

### Description
En tant que développeur,
je veux modifier le statut d’une tâche (par ex. TODO, EN_COURS, TERMINE),
afin de mettre à jour son avancement dans le sprint.

### Critères d'acceptation
- Lorsqu’on choisit une tâche et qu’on modifie son statut, le nouveau statut est enregistré et affiché.
- Si l’ID de la tâche n’existe pas, un message d’erreur s’affiche.
- Le statut n’accepte pas une valeur vide ou invalide.
- Le changement est immédiatement visible lors de l’affichage de la liste des tâches.
  Priorité : Hight
  Story Points : 4

---