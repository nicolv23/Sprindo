import Controleur.SprindoController;
import Controleur.SprindoControllerImpl;
import Vue.SprindoVue;
import Vue.SprindoVueImpl;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Création de la vue et du contrôleur
        SprindoVue vue = new SprindoVueImpl();
        SprindoController controller = new SprindoControllerImpl(vue);

        boolean quitter = false;

        while (!quitter) {
            // Affiche le menu principal
            vue.afficherMenu();
            System.out.print("Votre choix : ");
            int choix;
            try {
                choix = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Veuillez entrer un nombre valide !");
                continue;
            }

            switch (choix) {
                case 1:
                    // Ajouter un projet
                    System.out.print("ID du projet : ");
                    String projetId = sc.nextLine();
                    System.out.print("Nom du projet : ");
                    String nom = sc.nextLine();
                    System.out.print("Description : ");
                    String description = sc.nextLine();
                    controller.ajouterProjet(projetId, nom, description);
                    break;

                case 2:
                    // Afficher la liste des projets
                    controller.afficherProjets();
                    break;

                case 3:
                    // Ajouter un sprint
                    System.out.print("ID du projet : ");
                    projetId = sc.nextLine();
                    System.out.print("ID du sprint : ");
                    String sprintId = sc.nextLine();
                    System.out.print("Numéro du sprint : ");
                    int numero = Integer.parseInt(sc.nextLine());
                    System.out.print("Objectif du sprint : ");
                    String objectif = sc.nextLine();
                    System.out.print("Date de début (YYYY-MM-DD) : ");
                    LocalDate debut = LocalDate.parse(sc.nextLine());
                    System.out.print("Date de fin (YYYY-MM-DD) : ");
                    LocalDate fin = LocalDate.parse(sc.nextLine());
                    controller.ajouterSprint(projetId, sprintId, numero, objectif, debut, fin);
                    break;

                case 4:
                    // Afficher les sprints
                    System.out.print("ID du projet : ");
                    projetId = sc.nextLine();
                    controller.afficherSprints(projetId);
                    break;

                case 5:
                    // Ajouter une tâche
                    System.out.print("ID du projet : ");
                    projetId = sc.nextLine();
                    System.out.print("ID du sprint : ");
                    sprintId = sc.nextLine();
                    System.out.print("ID de la tâche : ");
                    String tacheId = sc.nextLine();
                    System.out.print("Titre : ");
                    String titre = sc.nextLine();
                    System.out.print("Description : ");
                    String descriptionTache = sc.nextLine();
                    System.out.print("Statut : ");
                    String statut = sc.nextLine();
                    System.out.print("Assigné à (utilisateur) : ");
                    String assignee = sc.nextLine();
                    controller.ajouterTache(projetId, sprintId, tacheId, titre, descriptionTache, statut, assignee);
                    break;

                case 6:
                    // Afficher les tâches
                    System.out.print("ID du projet : ");
                    projetId = sc.nextLine();
                    System.out.print("ID du sprint : ");
                    sprintId = sc.nextLine();
                    controller.afficherTaches(projetId, sprintId);
                    break;

                case 7:
                    // Assigner une tâche à un utilisateur
                    System.out.print("ID du projet : ");
                    projetId = sc.nextLine();
                    System.out.print("ID du sprint : ");
                    sprintId = sc.nextLine();
                    System.out.print("ID de la tâche : ");
                    String tacheIdAssign = sc.nextLine();
                    System.out.print("Nom de l'utilisateur : ");
                    String utilisateurNom = sc.nextLine();
                    controller.assignerTache(projetId, sprintId, tacheIdAssign, utilisateurNom);
                    break;

                case 8:
                    // Modifier statut tâche
                    System.out.print("ID du projet : ");
                    projetId = sc.nextLine();
                    System.out.print("ID du sprint : ");
                    sprintId = sc.nextLine();
                    System.out.print("ID de la tâche : ");
                    String tacheIdStatut = sc.nextLine();
                    System.out.print("Nouveau statut : ");
                    String nouveauStatut = sc.nextLine();
                    controller.modifierStatutTache(projetId, sprintId, tacheIdStatut, nouveauStatut);
                    break;

                case 9:
                    // Supprimer une tâche
                    System.out.print("ID du projet : ");
                    projetId = sc.nextLine();
                    System.out.print("ID du sprint : ");
                    sprintId = sc.nextLine();
                    System.out.print("ID de la tâche : ");
                    String tacheIdSuppr = sc.nextLine();
                    controller.supprimerTache(projetId, sprintId, tacheIdSuppr);
                    break;

                case 10:
                    quitter = true;
                    System.out.println("Fermeture de l'application...");
                    break;

                default:
                    System.out.println("Choix invalide. Veuillez réessayer !");
            }
            System.out.println();
        }
        sc.close();
    }
}
