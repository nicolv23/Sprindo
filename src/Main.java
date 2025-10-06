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

                    controller.ajouterTache(projetId, sprintId, tacheId, titre, descriptionTache, statut, null);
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

                    // VÉRIFICATION PRÉALABLE de l'existence du projet, sprint et tâche
                    try {
                        // Vérifier l'existence du projet, sprint et tâche
                        controller.afficherProjet(projetId); // Vérifie si le projet existe
                        controller.afficherSprint(projetId, sprintId); // Vérifie si le sprint existe
                        controller.afficherTache(projetId, sprintId, tacheIdAssign); // Vérifie si la tâche existe

                        // Si on arrive ici, c'est que le projet, sprint et tâche existent
                        // Maintenant on peut demander les informations sur l'utilisateur

                        System.out.print("Nom de l'utilisateur : ");
                        String utilisateurNom = sc.nextLine();

                        // Demander si on veut créer un nouvel utilisateur ou utiliser un existant
                        System.out.print("Voulez-vous créer un nouvel utilisateur? (o/n) : ");
                        String choixNouvelUtilisateur = sc.nextLine();

                        if (choixNouvelUtilisateur.equalsIgnoreCase("o")) {
                            System.out.print("Rôle de l'utilisateur : ");
                            String roleUtilisateur = sc.nextLine();
                            try {
                                // Créer d'abord l'utilisateur
                                controller.ajouterUtilisateur(utilisateurNom, roleUtilisateur);
                                System.out.println("Utilisateur créé avec succès.");
                            } catch (IllegalArgumentException e) {
                                System.out.println("Erreur lors de la création de l'utilisateur : " + e.getMessage());
                                break;
                            }
                        } else {
                            // Vérifier si l'utilisateur existe
                            try {
                                controller.afficherUtilisateur(utilisateurNom);
                            } catch (Exception e) {
                                System.out.println("Utilisateur introuvable. Veuillez d'abord créer l'utilisateur.");
                                break;
                            }
                        }

                        // Assigner la tâche
                        try {
                            controller.assignerTache(projetId, sprintId, tacheIdAssign, utilisateurNom);
                            System.out.println("Tâche assignée avec succès !");
                        } catch (IllegalArgumentException e) {
                            System.out.println("Erreur lors de l'assignation : " + e.getMessage());
                        }

                    } catch (Exception e) {
                        System.out.println("Impossible d'assigner la tâche : " + e.getMessage());
                        System.out.println("Veuillez vérifier que le projet, le sprint et la tâche existent.");
                    }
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
