package ca.uqam.sprindo;

import ca.uqam.sprindo.controleur.SprindoController;
import ca.uqam.sprindo.controleur.SprindoControllerImpl;
import ca.uqam.sprindo.vue.SprindoVue;
import ca.uqam.sprindo.vue.SprindoVueImpl;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.Scanner;

/**
 * Classe principale de l'application Sprindo.
 * Elle lance l'application et gère le menu interactif.
 */
public final class Main {

    // Constructeur privé pour empêcher l'instanciation
    private Main() {
        throw new UnsupportedOperationException(
            "Classe utilitaire - ne doit pas être instanciée");
    }

  /**
   * Initialise l'application Sprindo en créant
   * une instance de la vue et du contrôleur.
   *
   * @return une instance de SprindoController
   * initialisée avec la vue par défaut.
   */
  public static SprindoController initialiserApplication() {
    SprindoVue vue = new SprindoVueImpl();
    return new SprindoControllerImpl(vue);
  }

  /**
   * Point d'entrée principal du programme.
   *
   * @param args arguments passés à la ligne de commande.
   */
  public static void main(final String[] args) {
      final int ajouterSprint = 3;
      final int afficherSprints = 4;
      final int ajouterTache = 5;
      final int afficherTaches = 6;
      final int assignerTache = 7;
      final int modifierStatutTache = 8;
      final int supprimerTache = 9;
      final int quitterSprindo = 10;
      final int afficherStatsGlobales = 11;
      final int afficherStatsSprint = 12;
      Scanner sc = new Scanner(System.in, StandardCharsets.UTF_8);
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
      String projetId;
      String sprintId;
      String tacheId;
      int numero;
      switch (choix) {
        case 1:
          System.out.print("ID du projet : ");
          projetId = sc.nextLine();
          System.out.print("Nom du projet : ");
          String nom = sc.nextLine();
          System.out.print("Description : ");
          String description = sc.nextLine();
          controller.ajouterProjet(projetId, nom, description);
          break;
        case 2:
          controller.afficherProjets();
          break;
        case ajouterSprint:
          System.out.print("ID du projet : ");
          projetId = sc.nextLine();
          System.out.print("ID du sprint : ");
          sprintId = sc.nextLine();
          System.out.print("Numéro du sprint : ");
          numero = Integer.parseInt(sc.nextLine());
          System.out.print("Objectif du sprint : ");
          String objectif = sc.nextLine();
          System.out.print("Date de début (YYYY-MM-DD) : ");
          LocalDate debut = LocalDate.parse(sc.nextLine());
          System.out.print("Date de fin (YYYY-MM-DD) : ");
          LocalDate fin = LocalDate.parse(sc.nextLine());
          controller.ajouterSprint(projetId, sprintId, numero,
              objectif, debut, fin);
          break;
        case afficherSprints:
          System.out.print("ID du projet : ");
          projetId = sc.nextLine();
          controller.afficherSprints(projetId);
          break;
        case ajouterTache:
          System.out.print("ID du projet : ");
          projetId = sc.nextLine();
          System.out.print("ID du sprint : ");
          sprintId = sc.nextLine();
          System.out.print("ID de la tâche : ");
          tacheId = sc.nextLine();
          System.out.print("Titre : ");
          String titre = sc.nextLine();
          System.out.print("Description : ");
          String descriptionTache = sc.nextLine();
          System.out.print("Statut : ");
          String statut = sc.nextLine();
          controller.ajouterTache(projetId, sprintId, tacheId,
              titre, descriptionTache, statut, null);
          break;
        case afficherTaches:
          System.out.print("ID du projet : ");
          projetId = sc.nextLine();
          System.out.print("ID du sprint : ");
          sprintId = sc.nextLine();
          controller.afficherTaches(projetId, sprintId);
          break;
        case assignerTache:
          System.out.print("ID du projet : ");
          projetId = sc.nextLine();
          System.out.print("ID du sprint : ");
          sprintId = sc.nextLine();
          System.out.print("ID de la tâche : ");
          String tacheIdAssign = sc.nextLine();
          System.out.print("Nom de l'utilisateur : ");
          String utilisateurNom = sc.nextLine();
          controller.assignerTache(projetId, sprintId,
              tacheIdAssign, utilisateurNom);
          break;
        case modifierStatutTache:
          System.out.print("ID du projet : ");
          projetId = sc.nextLine();
          System.out.print("ID du sprint : ");
          sprintId = sc.nextLine();
          System.out.print("ID de la tâche : ");
          String tacheIdStatut = sc.nextLine();
          System.out.print("Nouveau statut : ");
          String nouveauStatut = sc.nextLine();
          controller.modifierStatutTache(projetId, sprintId,
              tacheIdStatut, nouveauStatut);
          break;
        case supprimerTache:
          System.out.print("ID du projet : ");
          projetId = sc.nextLine();
          System.out.print("ID du sprint : ");
          sprintId = sc.nextLine();
          System.out.print("ID de la tâche : ");
          String tacheIdSuppr = sc.nextLine();
          controller.supprimerTache(projetId, sprintId, tacheIdSuppr);
          break;
        case quitterSprindo:
          quitter = true;
          System.out.println("Fermeture de l'application...");
          break;
        case afficherStatsGlobales:
          controller.afficherStatistiquesGlobales();
          break;
        case afficherStatsSprint:
          System.out.print("ID du projet : ");
          String projetIdStat = sc.nextLine();
          System.out.print("ID du sprint : ");
          String sprintIdStat = sc.nextLine();
          controller.afficherStatistiquesSprint(projetIdStat, sprintIdStat);
          break;
        default:
          System.out.println("Choix invalide. Veuillez réessayer !");
      }
      System.out.println();
    }
    sc.close();
  }
}
