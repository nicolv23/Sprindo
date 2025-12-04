package ca.uqam.sprindo.modele.impl;

import ca.uqam.sprindo.modele.Projet;
import ca.uqam.sprindo.modele.Sprint;
import ca.uqam.sprindo.modele.Tache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Implémentation de la gestion des tâches
 * dans un contexte de projet et de sprint.
 * Cette classe gère l’ajout, la récupération, la modification
 * et la suppression des tâches, tout en assurant
 * leur association correcte à un projet et à un sprint.
 */
public class TacheImpl {

  /** Gestionnaire des projets. */
  private final ProjetImpl projetImpl;

  /** Gestionnaire des sprints. */
  private final SprintImpl sprintImpl;

  /** Stockage interne des tâches par projet et sprint. */
  private final Map<String, Map<String, List<Tache>>> taches = new HashMap<>();

  /**
   * Construit un gestionnaire de tâches lié à
   * un gestionnaire de projets et de sprints.
   *
   * @param projetImplementation gestionnaire de projets
   * @param sprintImplementation gestionnaire de sprints
   */
  public TacheImpl(final ProjetImpl projetImplementation,
                   final SprintImpl sprintImplementation) {
    this.projetImpl = projetImplementation;
    this.sprintImpl = sprintImplementation;
  }

  /**
   * Retourne (et crée si nécessaire) le conteneur de tâches
   * pour un projet et un sprint donnés.
   *
   * @param projetId identifiant du projet
   * @param sprintId identifiant du sprint
   * @param createIfMissing indique si le conteneur
   *                        doit être créé s’il n’existe pas
   * @return liste de tâches correspondante, ou null si inexistante
   */
  private List<Tache> bucket(final String projetId, final String sprintId,
                             final boolean createIfMissing) {
    Map<String, List<Tache>> parSprint = taches.get(projetId);
    if (parSprint == null && createIfMissing) {
      parSprint = new HashMap<>();
      taches.put(projetId, parSprint);
    }
    List<Tache> liste = parSprint == null ? null : parSprint.get(sprintId);
    if (liste == null && createIfMissing) {
      liste = new ArrayList<>();
      parSprint.put(sprintId, liste);
    }
    return liste;
  }

  /**
   * Ajoute une tâche à un sprint d’un projet donné.
   *
   * @param projetId identifiant du projet
   * @param sprintId identifiant du sprint
   * @param t tâche à ajouter
   * @throws IllegalArgumentException si la tâche est nulle, sans identifiant,
   * si le projet ou le sprint n’existe pas,
   * ou si une tâche avec le même identifiant existe déjà
   */
  public void ajouterTache(final String projetId, final String sprintId,
                           final Tache t) {
    Objects.requireNonNull(t, "La tâche ne doit pas être nulle");
    if (t.getId() == null || t.getId().isEmpty()) {
      throw new IllegalArgumentException("L'id de la tâche est requis");
    }

    Projet p = projetImpl.getProjet(projetId);
    if (p == null) {
      throw new IllegalArgumentException("Projet introuvable: " + projetId);
    }
    Sprint s = sprintImpl.getSprint(projetId, sprintId);
    if (s == null) {
      throw new IllegalArgumentException(
          "Sprint introuvable: " + sprintId + " pour projet " + projetId);
    }

    List<Tache> liste = bucket(projetId, sprintId, true);

    boolean existeDeja = liste.stream().anyMatch(
        x -> t.getId().equals(x.getId()));
    if (existeDeja) {
      throw new IllegalArgumentException(
          "Une tâche avec l'id " + t.getId() + " existe déjà dans ce sprint");
    }

    liste.add(t);
  }

  /**
   * Récupère une tâche spécifique à partir de son identifiant.
   *
   * @param projetId identifiant du projet
   * @param sprintId identifiant du sprint
   * @param tacheId identifiant de la tâche
   * @return la tâche trouvée, ou {@code null} si absente
   */
  public Tache getTache(final String projetId,
                        final String sprintId, final String tacheId) {
    if (tacheId == null) {
      return null;
    }
    List<Tache> liste = bucket(projetId, sprintId, false);
    if (liste == null) {
      return null;
    }
    for (Tache t : liste) {
      if (tacheId.equals(t.getId())) {
        return t;
      }
    }
    return null;
  }

  /**
   * Retourne toutes les tâches associées à un sprint d’un projet donné.
   *
   * @param projetId identifiant du projet
   * @param sprintId identifiant du sprint
   * @return liste (copie) des tâches du sprint, ou liste vide si aucune
   */
  public List<Tache> getTachesParSprint(final String projetId,
                                        final String sprintId) {
    List<Tache> liste = bucket(projetId, sprintId, false);
    if (liste == null) {
      return Collections.emptyList();
    }
    return new ArrayList<>(liste);
  }

  /**
   * Assigne une tâche à un utilisateur.
   *
   * @param projetId identifiant du projet
   * @param sprintId identifiant du sprint
   * @param tacheId identifiant de la tâche
   * @param utilisateur nom de l’utilisateur assigné
   * @throws IllegalArgumentException si la tâche n’existe pas
   */
  public void assignerTache(final String projetId, final String sprintId,
                            final String tacheId, final String utilisateur) {
    Tache t = getTache(projetId, sprintId, tacheId);
    if (t == null) {
      throw new IllegalArgumentException("Tâche introuvable: " + tacheId);
    }
    t.setAssigneA(utilisateur);
  }

  /**
   * Change le statut d’une tâche.
   *
   * @param projetId identifiant du projet
   * @param sprintId identifiant du sprint
   * @param tacheId identifiant de la tâche
   * @param nouveauStatut nouveau statut à appliquer
   * @throws IllegalArgumentException si la tâche n’existe pas
   */
  public void changerStatut(final String projetId, final String sprintId,
                            final String tacheId, final String nouveauStatut) {
    Tache tache = getTache(projetId, sprintId, tacheId);
    if (tache != null) {
      tache.setStatut(nouveauStatut);
    } else {
      throw new IllegalArgumentException("Tâche introuvable: " + tacheId);
    }
  }

  /**
   * Supprime une tâche d’un sprint donné.
   *
   * @param projetId identifiant du projet
   * @param sprintId identifiant du sprint
   * @param tacheId identifiant de la tâche
   */
  public void supprimerTache(final String projetId, final String sprintId,
                             final String tacheId) {
    List<Tache> liste = bucket(projetId, sprintId, false);
    if (liste == null) {
      return;
    }
    liste.removeIf(t -> t.getId().equals(tacheId));
  }
}
