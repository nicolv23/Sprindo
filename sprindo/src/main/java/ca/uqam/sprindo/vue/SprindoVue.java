package ca.uqam.sprindo.vue;

import ca.uqam.sprindo.modele.Projet;
import ca.uqam.sprindo.modele.Sprint;
import ca.uqam.sprindo.modele.Tache;
import ca.uqam.sprindo.modele.Utilisateur;
import java.util.List;
import java.util.Map;

/**
 * Interface représentant la vue de l'application Sprindo.
 * Elle définit toutes les opérations d'affichage nécessaires
 * pour présenter les projets, sprints, tâches, utilisateurs
 * ainsi que les statistiques globales et spécifiques.
 */
public interface SprindoVue {

  /**
   * Affiche le menu principal de l'application.
   */
  void afficherMenu();

  /**
   * Affiche les informations détaillées d'un projet.
   *
   * @param projet projet à afficher, ou code null s'il n'existe pas
   */
  void afficherProjet(Projet projet);

  /**
   * Affiche l'ensemble des projets.
   *
   * @param projets liste de projets, pouvant être vide ou code null
   */
  void afficherProjets(List<Projet> projets);

  /**
   * Affiche les statistiques d'un projet donné.
   *
   * @param projet      projet concerné
   * @param nbSprints   nombre total de sprints du projet
   * @param totalTaches nombre total de tâches dans le projet
   * @param parStatut   répartition des tâches par statut
   */
  void afficherStatistiques(
      Projet projet, int nbSprints,
      int totalTaches, Map<String, Integer> parStatut);

  /**
   * Affiche les informations d'un sprint.
   *
   * @param sprint sprint à afficher, ou code null s'il est introuvable
   */
  void afficherSprint(Sprint sprint);

  /**
   * Affiche une liste complète de sprints.
   *
   * @param sprints liste de sprints, pouvant être vide ou code null
   */
  void afficherSprints(List<Sprint> sprints);

   /**
   * Affiche les informations détaillées d'une tâche.
   *
   * @param tache tâche à afficher, ou code null
   */
  void afficherTache(Tache tache);

  /**
   * Affiche une liste de tâches.
   *
   * @param taches liste de tâches, pouvant être vide ou code null
   */
  void afficherTaches(List<Tache> taches);

  /**
   * Affiche les informations d'un utilisateur.
   *
   * @param utilisateur utilisateur à afficher, ou code null
   */
  void afficherUtilisateur(Utilisateur utilisateur);

  // ====== Nouvelles statistiques (Sprint 2) ======
  /**
   * Affiche les statistiques globales de l'application Sprindo.
   *
   * @param totalProjets      nombre total de projets
   * @param totalSprints      nombre total de sprints
   * @param totalTaches       nombre total de tâches
   * @param totalUtilisateurs nombre total d'utilisateurs enregistrés
   */
  void afficherStatistiquesGlobales(
      int totalProjets, int totalSprints,
      int totalTaches, int totalUtilisateurs);

  /**
   * Affiche les statistiques détaillées d'un sprint spécifique.
   *
   * @param sprint         sprint concerné
   * @param nbTaches       nombre total de tâches du sprint
   * @param nbDeveloppeurs nombre d'utilisateurs impliqués dans le sprint
   * @param parStatut      répartition des tâches par statut
   */
  void afficherStatistiquesSprint(
      Sprint sprint, int nbTaches,
      int nbDeveloppeurs, Map<String, Integer> parStatut);
}
