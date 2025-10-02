package Vue;

import Modele.Projet;
import Modele.Sprint;
import Modele.Tache;
import Modele.Utilisateur;

import java.util.List;

public class SprindoVueImpl implements SprindoVue {

    // ====== MENU ======
    @Override
    public void afficherMenu() {
        System.out.println("===== SPRINDO - GESTION DE PROJETS AGILES =====");
        System.out.println("1. Ajouter un projet");
        System.out.println("2. Afficher la liste des projets");
        System.out.println("3. Ajouter un sprint à un projet");
        System.out.println("4. Afficher les sprints d’un projet");
        System.out.println("5. Ajouter une tâche à un sprint");
        System.out.println("6. Afficher les tâches d’un sprint");
        System.out.println("7. Assigner une tâche à un utilisateur");
        System.out.println("8. Modifier le statut d’une tâche");
        System.out.println("9. Supprimer une tâche");
        System.out.println("0. Quitter l’application");
        System.out.println("===============================================");
    }

    // ====== PROJETS ======
    @Override
    public void afficherProjet(Projet projet) {
        if (projet == null) {
            System.out.println("Aucun projet à afficher.");
            return;
        }
        System.out.println("---- Projet ----");
        System.out.println("ID          : " + projet.getId());
        System.out.println("Nom         : " + projet.getNom());
        System.out.println("Description : " + projet.getDescription());
        System.out.println("----------------");
    }

    @Override
    public void afficherProjets(List<Projet> projets) {
        System.out.println("=== Liste des projets ===");
        if (projets == null || projets.isEmpty()) {
            System.out.println("Aucun projet trouvé.");
            System.out.println("=========================");
            return;
        }
        for (Projet p : projets) {
            afficherProjet(p);
        }
        System.out.println("=========================");
    }

    // ====== SPRINTS ======
    /**
     * Affiche les détails d'un sprint donné dans la console.
     *
     * @param sprint le sprint à afficher. Si null, un message est affiché
     */
    @Override
    public void afficherSprint(Sprint sprint) {
        if (sprint == null) {
            System.out.println("Aucun sprint à afficher.");
            return;
        }
        System.out.println("---- Sprint ----");
        System.out.println("ID        : " + sprint.getId());
        System.out.println("Numéro    : " + sprint.getNumero());
        System.out.println("Objectif  : " + sprint.getObjectif());
        System.out.println("Début     : " + sprint.getDateDebut());
        System.out.println("Fin       : " + sprint.getDateFin());
        System.out.println("----------------");
    }

    /**
     * Affiche une liste de sprints dans la console.
     *
     * @param sprints la liste des sprints à afficher. Si vide ou null, un message est affiché
     */
    @Override
    public void afficherSprints(List<Sprint> sprints) {
        System.out.println("=== Liste des sprints ===");
        if (sprints == null || sprints.isEmpty()) {
            System.out.println("Aucun sprint trouvé.");
            System.out.println("=========================");
            return;
        }
        for (Sprint s : sprints) {
            afficherSprint(s);
        }
        System.out.println("=========================");
    }

    // ====== TÂCHES ======
    @Override
    public void afficherTache(Tache tache) {
        if (tache == null) {
            System.out.println("Aucune tâche à afficher.");
            return;
        }
        System.out.println("---- Tâche ----");
        System.out.println("ID         : " + tache.getId());
        System.out.println("Titre      : " + tache.getTitre());
        System.out.println("Description: " + tache.getDescription());
        System.out.println("Statut     : " + tache.getStatut());
        System.out.println("Assignée à : " + tache.getAssigneA());
        System.out.println("--------------");
    }

    @Override
    public void afficherTaches(List<Tache> taches) {
        System.out.println("=== Liste des tâches ===");
        if (taches == null || taches.isEmpty()) {
            System.out.println("Aucune tâche trouvée.");
            System.out.println("=======================");
            return;
        }
        for (Tache t : taches) {
            afficherTache(t);
        }
        System.out.println("=======================");
    }

    // ====== UTILISATEURS ======
    @Override
    public void afficherUtilisateur(Utilisateur utilisateur) {
        if (utilisateur == null) {
            System.out.println("Aucun utilisateur à afficher.");
            return;
        }
        System.out.println("=== Utilisateur ===");
        System.out.println("Nom  : " + utilisateur.getNom());
        System.out.println("Rôle : " + utilisateur.getRole());
        System.out.println("===================");
    }
}
