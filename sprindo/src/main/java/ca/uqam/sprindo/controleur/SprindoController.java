package ca.uqam.sprindo.controleur;

import java.time.LocalDate;

/** Interface principale du contrôleur Sprindo.
 * Gère les interactions entre la vue et le modèle
 * (projets, sprints, tâches, utilisateurs).
 * */
public interface SprindoController {

  /* ======================
  Projets - Avec gestion d'erreurs
  ====================== */
  /**
   * Ajoute un nouveau projet.
   *
   * @param id identifiant unique du projet
   * @param nom nom du projet
   * @param description description du projet
   */
  void ajouterProjet(String id, String nom, String description);

  /**
   * Affiche les informations d’un projet spécifique.
   *
   * @param id identifiant du projet à afficher
   */
  void afficherProjet(String id);

  /**
   * Affiche la liste complète des projets existants.
   */
  void afficherProjets();

  /* ======================
  Sprints - Avec gestion d'erreurs
  ====================== */
  /**
   * Ajoute un sprint à un projet.
   *
   * @param projetId identifiant du projet
   * @param sprintId identifiant du sprint
   * @param numero numéro du sprint
   * @param objectif objectif du sprint
   * @param dateDebut date de début
   * @param dateFin date de fin
   */
  void ajouterSprint(
      String projetId,
      String sprintId,
      int numero,
      String objectif,
      LocalDate dateDebut,
      LocalDate dateFin);

  /**
   * Affiche un sprint spécifique d’un projet.
   *
   * @param projetId identifiant du projet
   * @param sprintId identifiant du sprint
   */
  void afficherSprint(String projetId, String sprintId);

  /**
   * Affiche tous les sprints d’un projet donné.
   *
   * @param projetId identifiant du projet
   */
  void afficherSprints(String projetId);

  /* ======================
  Tâches
  ====================== */
  /**
   * Ajoute une tâche à un sprint d’un projet.
   *
   * @param projetId identifiant du projet
   * @param sprintId identifiant du sprint
   * @param tacheId identifiant de la tâche
   * @param titre titre de la tâche
   * @param description description de la tâche
   * @param statut statut initial de la tâche
   * @param assigneA nom de l’utilisateur assigné, ou null
   */
  void ajouterTache(
      String projetId,
      String sprintId,
      String tacheId,
      String titre,
      String description,
      String statut,
      String assigneA);

  /**
   * Affiche une tâche précise.
   *
   * @param projetId identifiant du projet
   * @param sprintId identifiant du sprint
   * @param tacheId identifiant de la tâche
   */
  void afficherTache(String projetId, String sprintId, String tacheId);

  /**
   * Affiche toutes les tâches d’un sprint.
   *
   * @param projetId identifiant du projet
   * @param sprintId identifiant du sprint
   */
  void afficherTaches(String projetId, String sprintId);

  /**
   * Assigne une tâche à un utilisateur.
   *
   * @param projetId identifiant du projet
   * @param sprintId identifiant du sprint
   * @param tacheId identifiant de la tâche
   * @param utilisateurNom nom de l’utilisateur
   */
  void assignerTache(String projetId, String sprintId,
                     String tacheId, String utilisateurNom);

  /**
   * Modifie le statut d’une tâche.
   *
   * @param projetId identifiant du projet
   * @param sprintId identifiant du sprint
   * @param tacheId identifiant de la tâche
   * @param nouveauStatut nouveau statut de la tâche
   */
  void modifierStatutTache(String projetId, String sprintId,
                           String tacheId, String nouveauStatut);

  /**
   * Supprime une tâche d’un sprint.
   *
   * @param projetId identifiant du projet
   * @param sprintId identifiant du sprint
   * @param tacheId identifiant de la tâche à supprimer
   */
  void supprimerTache(String projetId, String sprintId, String tacheId);

  /* ======================
  Utilisateurs
  ====================== */
  /**
   * Ajoute un nouvel utilisateur.
   *
   * @param nom nom de l’utilisateur
   * @param role rôle assigné à l’utilisateur
   */
  void ajouterUtilisateur(String nom, String role);

  /**
   * Affiche les informations d’un utilisateur.
   *
   * @param nom nom de l’utilisateur
   */
  void afficherUtilisateur(String nom);

  /**
   * Affiche tous les utilisateurs.
   */
  void afficherUtilisateurs();

  /* ======================
  Méthodes utilitaires
  ====================== */

  /**
   * Affiche le menu principal du système.
   */
  void afficherMenu();

  /**
   * Affiche les statistiques d’un projet.
   *
   * @param projetId identifiant du projet
   */
  void afficherStatistiques(String projetId);

  // ======================
  // Nouvelles statistiques (Sprint 2)
  // ======================

  /**
   * Affiche les statistiques globales de Sprindo.
   */
  void afficherStatistiquesGlobales();

  /**
   * Affiche les statistiques d’un sprint d’un projet.
   *
   * @param projetId identifiant du projet
   * @param sprintId identifiant du sprint
   */
  void afficherStatistiquesSprint(String projetId, String sprintId);
}
