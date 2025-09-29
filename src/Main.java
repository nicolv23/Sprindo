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
                    // Ajouter un sprint à un projet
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
                    // Afficher les sprints d’un projet
                    System.out.print("ID du projet : ");
                    projetId = sc.nextLine();
                    controller.afficherSprints(projetId);
                    break;

                case 5:
                    // Ajouter une tâche à un sprint (Test)
                    System.out.println("ID du projet : ");
                    projetId = sc.nextLine();
                    System.out.println("ID du sprint : ");
                    sprintId = sc.nextLine();
                    System.out.println("ID de la tâche : ");
                    String tacheId = sc.nextLine();
                    System.out.println("Titre : ");
                    String titre = sc.nextLine();
                    System.out.println("Description : ");
                    String descriptionTache = sc.nextLine();
                    System.out.println("Statut : ");
                    String statut = sc.nextLine();
                    System.out.println("Assigné à (utilisateur) : ");
                    String assignee = sc.nextLine();

                    controller.ajouterTache(projetId, sprintId, tacheId, titre, descriptionTache, statut, assignee);
                    break;

                case 6:
                    System.out.println("ID du projet : ");
                    projetId = sc.nextLine();
                    System.out.println("ID du sprint : ");
                    sprintId = sc.nextLine();
                    controller.afficherTaches(projetId, sprintId);
                    break;

                case 0:
                    // Quitter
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