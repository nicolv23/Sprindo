package ca.uqam.sprindo.vue;

import ca.uqam.sprindo.modele.Projet;
import ca.uqam.sprindo.modele.Sprint;
import ca.uqam.sprindo.modele.Tache;
import ca.uqam.sprindo.modele.Utilisateur;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Implémentation console de l’interface {@link SprindoVue}.
 * Cette classe gère l’affichage des projets, sprints, tâches, utilisateurs
 * et statistiques du système Sprindo.
 */
public class SprindoVueImpl implements SprindoVue {

  // ====== MENU ======
  /**
   * Affiche le menu principal de l’application.
   */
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
    System.out.println("10. Quitter l’application");
    System.out.println("11. Afficher les statistiques globales");
    System.out.println("12. Afficher les statistiques d’un sprint spécifique");
    System.out.println("===============================================");
  }

  // ====== PROJETS ======
  /**
   * Affiche les informations détaillées d’un projet.
   *
   * @param projet projet à afficher,
   *               ou {@code null} si aucun projet ne correspond
   */
  @Override
  public void afficherProjet(final Projet projet) {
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

  /**
   * Affiche la liste complète des projets.
   *
   * @param projets liste des projets, peut être vide ou {@code null}
   */
  @Override
  public void afficherProjets(final List<Projet> projets) {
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

  /**
   * Affiche les statistiques d’un projet donné : nombre de sprints,
   * nombre total de tâches et répartition par statut.
   *
   * @param projet     projet concerné
   * @param nbSprints  nombre total de sprints du projet
   * @param totalTaches nombre total de tâches du projet
   * @param parStatut  répartition des tâches par statut
   */
  @Override
  public void afficherStatistiques(final Projet projet, final int nbSprints,
                                   final int totalTaches,
                                   final Map<String, Integer> parStatut) {
    System.out.println("=== Statistiques Projet ===");
    System.out.println("Projet        : " + projet.getNom()
        + " (id=" + projet.getId() + ")");
    System.out.println("Sprints       : " + nbSprints);
    System.out.println("Tâches (total): " + totalTaches);
    if (parStatut.isEmpty()) {
      System.out.println("Aucune tâche.");
    } else {
      System.out.println(
          "Par statut    : "
              + parStatut.entrySet().stream()
                  .map(e -> e.getKey() + "=" + e.getValue())
                  .collect(Collectors.joining(", ")));
    }
    System.out.println("===========================");
  }

  // ====== SPRINTS ======
  /**
   * Affiche les détails d'un sprint donné dans la console.
   *
   * @param sprint le sprint à afficher. Si null, un message est affiché
   */
  @Override
  public void afficherSprint(final Sprint sprint) {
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
   * @param sprints la liste des sprints à afficher.
   *                Si vide ou null, un message est affiché
   */
  @Override
  public void afficherSprints(final List<Sprint> sprints) {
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

  /**
   * Affiche dans la console les informations détaillées d'une tâche donnée.
   * Chaque tâche est affichée sous forme structurée avec ses attributs
   * Comme identifiant, titre, description, statut et utilisateur assigné.
   * Si la tâche fournie est null, un message spécifique est affiché
   * ("Aucune tâche à afficher.")
   * et aucun détail supplémentaire n'est produit.
   *
   * @param tache la tâche à afficher (peut être {@code null})
   */
  @Override
  public void afficherTache(final Tache tache) {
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

  /**
   * Affiche dans la console la liste complète des tâches.
   * La méthode affiche un en-tête suivi de l'ensemble des tâches,
   * chacune étant affichée via la méthode #afficherTache(Tache).
   * Si la liste est null ou vide, un message indiquant
   * "Aucune tâche trouvée." est affiché à la place.
   *
   * @param taches liste de tâches à afficher
   */
  @Override
  public void afficherTaches(final List<Tache> taches) {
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
  /**
   * Affiche les informations d’un utilisateur.
   *
   * @param utilisateur utilisateur à afficher, ou code null
   */
  @Override
  public void afficherUtilisateur(final Utilisateur utilisateur) {
    if (utilisateur == null) {
      System.out.println("Aucun utilisateur à afficher.");
      return;
    }
    System.out.println("=== Utilisateur ===");
    System.out.println("Nom  : " + utilisateur.getNom());
    System.out.println("Rôle : " + utilisateur.getRole());
    System.out.println("===================");
  }

  // ====== STATISTIQUES SPRINT 2 ======
  /**
   * Affiche les statistiques globales de l’application Sprindo.
   *
   * @param totalProjets      nombre de projets existants
   * @param totalSprints      nombre total de sprints
   * @param totalTaches       nombre total de tâches
   * @param totalUtilisateurs nombre total d’utilisateurs enregistrés
   */
  @Override
  public void afficherStatistiquesGlobales(final int totalProjets,
                                           final int totalSprints,
                                           final int totalTaches,
                                           final int totalUtilisateurs) {
    System.out.println("=== Statistiques globales (Sprindo) ===");
    System.out.println("Nombre de projets     : " + totalProjets);
    System.out.println("Nombre total de sprints: " + totalSprints);
    System.out.println("Nombre total de tâches : " + totalTaches);
    System.out.println("Nombre d’utilisateurs  : " + totalUtilisateurs);
    System.out.println("=======================================");
  }

  /**
   * Affiche les statistiques détaillées d’un sprint
   * Comme objectif, nombre de tâches,
   * nombre de développeurs actifs et répartition par statut.
   *
   * @param sprint         sprint concerné
   * @param nbTaches       nombre total de tâches du sprint
   * @param nbDeveloppeurs nombre d’utilisateurs impliqués
   * @param parStatut      répartition des tâches par statut
   */
  @Override
  public void afficherStatistiquesSprint(final Sprint sprint,
                                         final int nbTaches,
                                         final int nbDeveloppeurs,
                                         final Map<String, Integer> parStatut) {
    System.out.println("=== Statistiques du sprint ===");
    System.out.println("Sprint #" + sprint.getNumero()
        + " (" + sprint.getId() + ")");
    System.out.println("Objectif        : " + sprint.getObjectif());
    System.out.println("Tâches totales  : " + nbTaches);
    System.out.println("Développeurs actifs : " + nbDeveloppeurs);
    if (parStatut.isEmpty()) {
      System.out.println("Aucune tâche.");
    } else {
      System.out.println(
          "Par statut : "
              + parStatut.entrySet().stream()
                  .map(e -> e.getKey() + "=" + e.getValue())
                  .collect(Collectors.joining(", ")));
    }
    System.out.println("===============================");
  }
}
