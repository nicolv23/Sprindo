package ca.uqam.sprindo.vue;

import ca.uqam.sprindo.modele.Projet;
import ca.uqam.sprindo.modele.Sprint;
import ca.uqam.sprindo.modele.Tache;
import ca.uqam.sprindo.modele.Utilisateur;
import java.util.List;
import java.util.Map;

/**
 * Interface représentant la vue de l'application Sprindo.
 */
public interface SprindoVue {
  void afficherMenu();

  void afficherProjet(Projet projet);

  void afficherProjets(List<Projet> projets);

  void afficherStatistiques(
      Projet projet, int nbSprints, int totalTaches, Map<String, Integer> parStatut);

  void afficherSprint(Sprint sprint);

  void afficherSprints(List<Sprint> sprints);

  void afficherTache(Tache tache);

  void afficherTaches(List<Tache> taches);

  void afficherUtilisateur(Utilisateur utilisateur);

  // ====== Nouvelles statistiques (Sprint 2) ======
  void afficherStatistiquesGlobales(
      int totalProjets, int totalSprints, int totalTaches, int totalUtilisateurs);

  void afficherStatistiquesSprint(
      Sprint sprint, int nbTaches, int nbDeveloppeurs, Map<String, Integer> parStatut);
}
