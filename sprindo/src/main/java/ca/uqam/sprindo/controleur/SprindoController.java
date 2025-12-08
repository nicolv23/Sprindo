package ca.uqam.sprindo.controleur;

import java.time.LocalDate;

/** Interface principale du contrôleur Sprindo.
 * Gère les interactions entre la vue et le modèle (projets, sprints, tâches, utilisateurs).
 * */
public interface SprindoController {

  /* ======================
  Projets - Avec gestion d'erreurs
  ====================== */
  void ajouterProjet(String id, String nom, String description);

  void afficherProjet(String id);

  void afficherProjets();

  /* ======================
  Sprints - Avec gestion d'erreurs
  ====================== */
  void ajouterSprint(
      String projetId,
      String sprintId,
      int numero,
      String objectif,
      LocalDate dateDebut,
      LocalDate dateFin);

  void afficherSprint(String projetId, String sprintId);

  void afficherSprints(String projetId);

  /* ======================
  Tâches
  ====================== */
  void ajouterTache(
      String projetId,
      String sprintId,
      String tacheId,
      String titre,
      String description,
      String statut,
      String assigneA);

  void afficherTache(String projetId, String sprintId, String tacheId);

  void afficherTaches(String projetId, String sprintId);

  void assignerTache(String projetId, String sprintId, String tacheId, String utilisateurNom);

  void modifierStatutTache(String projetId, String sprintId, String tacheId, String nouveauStatut);

  void supprimerTache(String projetId, String sprintId, String tacheId);

  /* ======================
  Utilisateurs
  ====================== */
  void ajouterUtilisateur(String nom, String role);

  void afficherUtilisateur(String nom);

  void afficherUtilisateurs();

  /* ======================
  Méthodes utilitaires
  ====================== */

  void afficherMenu();

  void afficherStatistiques(String projetId);

  // ======================
  // Nouvelles statistiques (Sprint 2)
  // ======================

  /** Affiche les statistiques globales du projet Sprindo (tous projets confondus). */
  void afficherStatistiquesGlobales();

  /** Affiche les statistiques d’un sprint précis d’un projet donné. */
  void afficherStatistiquesSprint(String projetId, String sprintId);
}
