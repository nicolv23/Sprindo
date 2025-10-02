

## Iteration-20 : Création du modèle Tache.java
Le récit utilisateur est considéré comme terminé lorsque :
- Le code de la classe Tache a été écrit avec les attributs id, titre, description, statut, assigneA.
- Tous les getters, setters et le constructeur complet sont implémentés.
- La méthode toString() affiche toutes les informations de la tâche.
- Le code compile sans erreur et passe les tests unitaires (constructeur, getters/setters, toString).
- La fonctionnalité a été intégrée à la branche principale de l’application.
- La fonctionnalité a été testée manuellement et répond à tous les critères d’acceptation.
- Le code a été évalué par les pairs et approuvé.
- La documentation et les commentaires nécessaires ont été ajoutés au code.

---

## Iteration-16 : Implémentation de TacheImpl
Le récit utilisateur est considéré comme terminé lorsque :
- Le code de la classe TacheImpl a été écrit avec les méthodes ajouterTache, getTache, getTachesParSprint, assignerTache, changerStatut, supprimerTache.
- Chaque méthode a été testée avec un cas normal et un cas d’erreur.
- Les tests unitaires couvrent les cas d’ajout, de suppression, de modification et d’assignation.
- La fonctionnalité a été intégrée à la branche principale de l’application.
- La fonctionnalité a été testée manuellement et répond à tous les critères d’acceptation.
- Le code a été évalué par les pairs et approuvé.
- La documentation et les commentaires nécessaires ont été ajoutés au code.

---

## Iteration-8 : Ajouter une tâche à un sprint
Le récit utilisateur est considéré comme terminé lorsque :
- Le code permettant d’ajouter une tâche à un sprint a été écrit.
- Les champs obligatoires (id, titre, description, statut initial) sont validés.
- Si l’id existe déjà dans le sprint, un message d’erreur est affiché.
- La tâche est correctement enregistrée et rattachée au sprint choisi.
- Après ajout, la tâche apparaît dans la liste des tâches du sprint.
- La fonctionnalité a été intégrée à la branche principale de l’application.
- Tous les tests unitaires (cas normal, id existant, champs manquants) ont été créés et réussis.
- Le code a été évalué par les pairs et approuvé.
- La documentation et les commentaires nécessaires ont été ajoutés au code.

---

## Iteration-9 : Afficher les tâches d’un sprint
Le récit utilisateur est considéré comme terminé lorsque :
- Le code permettant d’afficher la liste des tâches d’un sprint a été écrit.
- Les informations affichées pour chaque tâche sont : id, titre, description, statut, assigné.
- Si le sprint n’a aucune tâche, le message « Aucune tâche trouvée » est affiché.
- Si l’ID du projet ou du sprint est invalide, un message d’erreur s’affiche.
- Tous les tests unitaires (sprint avec tâches, sprint vide, id invalide) ont été créés et réussis.
- La fonctionnalité a été intégrée à la branche principale de l’application.
- Le code a été évalué par les pairs et approuvé.
- La documentation et les commentaires nécessaires ont été ajoutés au code.

---

## Iteration-12 Modifier le statut d’une tâche
Le récit utilisateur est considéré comme terminé lorsque :
- Le code permettant de modifier le statut d’une tâche a été écrit.
- Le statut ne peut prendre que les valeurs TODO, EN_COURS, TERMINE.
- Si l’ID de la tâche n’existe pas, un message d’erreur s’affiche.
- Si une valeur vide ou invalide est fournie, un message d’erreur s’affiche.
- Le changement de statut est immédiatement visible dans l’affichage de la liste des tâches.
- Tous les tests unitaires (changement valide, tâche inexistante, statut invalide) ont été créés et réussis.
- La fonctionnalité a été intégrée à la branche principale de l’application.
- Le code a été évalué par les pairs et approuvé.
- La documentation et les commentaires nécessaires ont été ajoutés au code.