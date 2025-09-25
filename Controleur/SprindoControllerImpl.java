package controleur;

import modele.Sprint;
import vue.SprindoVue;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SprindoControllerImpl {

    private SprindoVue vue;
    private List<Sprint> sprints;

    public SprindoController(SprindoVue vue, List<Sprint> sprints) {
        this.vue = vue;
        this.sprints = new ArrayList<>();
    }

    private void ajouterSprint(Scanner scanner) {
        System.out.println("ID du sprint : ");
        String id = scanner.nextLine();

        System.out.println("Numéro du sprint : ");
        int numero = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Objectif : ");
        String objectif = scanner.nextLine();

        System.out.println("Date de début (AAAA-MM-JJ) : ");
        LocalDate dateDebut = LocalDate.parse(scanner.nextLine());

        System.out.println("Date de fin (AAAA-MM-JJ) : ");
        LocalDate dateFin = LocalDate.parse(scanner.nextLine());

        Sprint sprint = new Sprint(id, numero, objectif, dateDebut, dateFin);
        sprints.add(sprint);
        System.out.println("Sprint ajouté avec succès !");
    }

    public void afficherSprint(String projetId, String sprintId) {
        Sprint sprintTrouve = sprintImpl.getSprint(projetId, sprintId);

        if (sprintTrouve != null) {
            vue.afficherSprint(sprintTrouve);
        } else {
            System.out.println("Aucun sprint trouvé pour le projet " + projetId + " avec l'ID " + sprintId);
        }
    }

    public void afficherSprints(String projetId) {
        List<Sprint> sprints = sprintImpl.getSprintsParProjet(projetId);

        if (sprints.isEmpty()) {
            System.out.println("Aucun sprint trouvé pour ce projet.");
        } else {
            System.out.println("==== Liste des sprints pour le projet " + projetId + " ====");
            for (Sprint sprint : sprints) {
                vue.afficherSprint(sprint);
            }
        }
    }

    public void ajouterTache(String projetId, String sprintId,
                             String tacheId, String titre, String description,
                             String statut, String assigneA) {
        try {
            Tache t = new Tache(tacheId, titre, description, statut, assigneA);
            tacheImpl.ajouterTache(projetId, sprintId, t);
            System.out.print(" Tâche '" + titre + "' créée avec succès !\n");
        } catch (Exception e) {
            System.out.print(" Erreur lors de la création de la tâche : " + e.getMessage() + "\n");
        }
    }

    public void afficherTache(String projetId, String sprintId, String tacheId) {
        try {
            Tache t = tacheImpl.getTache(projetId, sprintId, tacheId);
            if (t != null) {
                vue.afficherTache(t);
            } else {
                System.out.print(" Tâche introuvable : " + tacheId + "\n");
            }
        } catch (Exception e) {
            System.out.print(" Erreur lors de l'affichage de la tâche : " + e.getMessage() + "\n");
        }
    }

    public void afficherTaches(String projetId, String sprintId) {
        try {
            List<Tache> taches = tacheImpl.getTachesParSprint(projetId, sprintId);
            System.out.print("=== Tâches du sprint " + sprintId + " (projet " + projetId + ") ===\n");
            vue.afficherTaches(taches);
        } catch (Exception e) {
            System.out.print(" Erreur lors de l'affichage des tâches : " + e.getMessage() + "\n");
        }
    }

    public void assignerTache(String projetId, String sprintId, String tacheId, String utilisateurNom) {
        try {
            tacheImpl.assignerTache(projetId, sprintId, tacheId, utilisateurNom);
            System.out.print(" Tâche " + tacheId + " assignée à " + utilisateurNom + " avec succès !\n");
        } catch (Exception e) {
            System.out.print(" Erreur lors de l'assignation : " + e.getMessage() + "\n");
        }
    }

    public void modifierStatutTache(String projetId, String sprintId, String tacheId, String nouveauStatut) {
        try {
            tacheImpl.changerStatut(projetId, sprintId, tacheId, nouveauStatut);
            System.out.print(" Statut de la tâche " + tacheId + " modifié vers '" + nouveauStatut + "' !\n");
        } catch (Exception e) {
            System.out.print(" Erreur lors de la modification du statut : " + e.getMessage() + "\n");
        }
    }

    public void supprimerTache(String projetId, String sprintId, String tacheId) {
        try {
            // Vérifier que la tâche existe avant de la supprimer
            Tache t = tacheImpl.getTache(projetId, sprintId, tacheId);
            if (t == null) {
                System.out.print(" Tâche introuvable : " + tacheId + "\n");
                return;
            }

            tacheImpl.supprimerTache(projetId, sprintId, tacheId);
            System.out.print(" Tâche " + tacheId + " supprimée avec succès !\n");
        } catch (Exception e) {
            System.out.print(" Erreur lors de la suppression : " + e.getMessage() + "\n");
        }
    }

}