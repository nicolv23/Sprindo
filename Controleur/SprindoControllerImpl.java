package controleur;

import modele.Sprint.*;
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

    public void ajouterSprint(String projetId, String sprintId, int numero, String objectif,
                              LocalDate dateDebut, LocalDate dateFin) {
        try {
            Sprint sprint = new Sprint(sprintId, numero, objectif, dateDebut, dateFin);
            sprintImpl.ajouterSprint(projetId, sprint);

            System.out.println("Sprint '" + sprintId + "' ajouté avec succès au projet " + projetId);
        } catch (Exception e) {
            System.out.println("Erreur lors de l'ajout du sprint : " + e.getMessage());
        }
    }

    public void afficherSprint(String projetId, String sprintId) {
        try {
            Sprint sprintTrouve = sprintImpl.getSprint(projetId, sprintId);

            if (sprintTrouve != null) {
                vue.afficherSprint(sprintTrouve);
            } else {
                System.out.println("Aucun sprint trouvé pour le projet " + projetId + " avec l'ID " + sprintId);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur dans les paramètres : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Erreur inattendue lors de l'affichage du sprint : " + e.getMessage());
        }
    }


    public void afficherSprints(String projetId) {
        try {
            List<Sprint> sprints = sprintImpl.getSprintsParProjet(projetId);

            if (sprints.isEmpty()) {
                System.out.println("Aucun sprint trouvé pour ce projet.");
            } else {
                System.out.println("==== Liste des sprints pour le projet " + projetId + " ====");
                for (Sprint sprint : sprints) {
                    vue.afficherSprint(sprint);
                }
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur dans les paramètres : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Erreur lors de l'affichage des sprints : " + e.getMessage());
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