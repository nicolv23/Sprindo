package ca.uqam.sprindo.modele.impl;

import ca.uqam.sprindo.modele.Sprint;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Gestion des sprints par projet. - Stockage : projetId
 * L'existence du projet si un ProjetImpl est fourni.
 * Empêche les doublons de sprintId au sein d'un même projet.
 * Retourne des copies en lecture pour protéger l'état interne.
 */
public class SprintImpl {

  /**
   * Association entre l'identifiant d'un projet
   * et la liste des sprints qui sont rattachés.
   */
  private final Map<String, List<Sprint>> sprintsParProjet;

  /**
   * Référence vers l'implémentation du modèle Projet.
   */
  private final ProjetImpl projetImpl;

  /**
   * Constructeur sans vérification d'existence de projet (pour compatibilité).
   *
   * @param sprintsParProjetSprindo Dictionnaire projetId
   *                               -> liste de sprints.
   */
  public SprintImpl(final Map<String,
      List<Sprint>> sprintsParProjetSprindo) {
    this(sprintsParProjetSprindo, /*projetImpl*/ null);
  }

  /**
   * Constructeur avec validation de l'existence du projet
   * (si projetImpl fourni).
   *
   * @param sprintsParProjetSprindo Dictionnaire projetId
   *                                -> liste de sprints.
   * @param projetImplSprindo Implémentation de
   *                          gestion de projets (peut être null).
   */
  public SprintImpl(final Map<String,
                        List<Sprint>> sprintsParProjetSprindo,
                    final ProjetImpl projetImplSprindo) {
    this.sprintsParProjet =
        Objects.requireNonNull(sprintsParProjetSprindo,
            "sprintsParProjet ne doit pas être null");
    this.projetImpl =
        projetImplSprindo; // peut être null
  }

  /**
   * Ajoute un sprint à un projet donné.
   *
   * @param projetId Identifiant du projet.
   * @param s Sprint à ajouter.
   * @throws IllegalArgumentException si le projet ou le sprint est invalide
   * ou s'il existe déjà un sprint avec le même id.
   */
  public void ajouterSprint(final String projetId, final Sprint s) {
    if (projetId == null || projetId.trim().isEmpty()) {
      throw new IllegalArgumentException(
          "L'identifiant du projet ne peut pas être nul ou vide");
    }
    if (s == null) {
      throw new IllegalArgumentException(
          "Le sprint à ajouter ne peut pas être nul");
    }
    if (s.getId() == null || s.getId().trim().isEmpty()) {
      throw new IllegalArgumentException(
          "L'identifiant du sprint ne peut pas être nul ou vide");
    }
    // 1) Vérifier que le projet existe si on a un ProjetImpl
    if (projetImpl != null && projetImpl.getProjet(projetId) == null) {
      throw new IllegalArgumentException("Projet introuvable: " + projetId);
    }

    // 2) Récupérer/créer le "bucket" de sprints
    List<Sprint> liste = bucket(projetId, true);

    // 3) Empêcher les doublons de sprintId pour ce projet
    boolean existeDeja = liste.stream().anyMatch(
        sp -> s.getId().equals(sp.getId()));
    if (existeDeja) {
      throw new IllegalArgumentException(
          "Un sprint avec l'id " + s.getId()
              + " existe déjà pour le projet " + projetId);
    }

    // 4) Ajouter
    liste.add(s);
  }

  /**
   * Récupère un sprint par projetId et sprintId.
   *
   * @param projetId Identifiant du projet.
   * @param sprintId Identifiant du sprint.
   * @return Le sprint correspondant ou null s'il n'existe pas.
   */
  public Sprint getSprint(final String projetId, final String sprintId) {
    if (projetId == null || sprintId == null) {
      return null;
    }
    List<Sprint> liste = bucket(projetId, false);
    if (liste == null) {
      return null;
    }
    for (Sprint sp : liste) {
      if (sprintId.equals(sp.getId())) {
        return sp;
      }
    }
    return null;
  }

  /**
   * Retourne une copie de la liste des sprints d’un projet.
   *
   * @param projetId Identifiant du projet.
   * @return Liste des sprints (vide si aucun).
   */
  public List<Sprint> getSprintsParProjet(final String projetId) {
    List<Sprint> liste = bucket(projetId, false);
    return (liste == null) ? new ArrayList<>() : new ArrayList<>(liste);
  }

  /**
   * Récupère (ou crée) la liste des sprints associée à un projet.
   *
   * @param projetId Identifiant du projet.
   * @param createIfMissing Si true,
   *                        crée une nouvelle liste si elle n'existe pas.
   * @return La liste des sprints ou null si inexistante et non créée.
   */
  private List<Sprint> bucket(final String projetId,
                              final boolean createIfMissing) {
    List<Sprint> liste = sprintsParProjet.get(projetId);
    if (liste == null && createIfMissing) {
      liste = new ArrayList<>();
      sprintsParProjet.put(projetId, liste);
    }
    return liste;
  }
}
