package ca.uqam.sprindo.modele.impl;

import ca.uqam.sprindo.modele.Projet;
import java.util.ArrayList;
import java.util.List;

/**
 * Implémentation de la gestion des projets dans l’application.
 * Cette classe permet d’ajouter, de rechercher et de lister les projets,
 * avec vérification des doublons basée sur l’identifiant
 * (insensible à la casse).
 */
public class ProjetImpl {

  /**
   * Liste interne contenant tous les projets ajoutés.
   * Cette liste est initialisée vide et ne doit
   * pas être manipulée directement depuis l'extérieur de la classe.
   */
  private final List<Projet> projets = new ArrayList<>();

  /**
   * Ajoute un projet à la liste après avoir validé ses informations.
   *
   * @param p le projet à ajouter
   * @throws IllegalArgumentException si le projet est nul,
   * si son identifiant est vide ou s'il existe déjà
   * un projet avec le même identifiant
   */
  public void ajouterProjet(final Projet p) {
    if (p == null) {
      throw new IllegalArgumentException("Le projet ne peut pas être nul");
    }
    if (p.getId() == null || p.getId().trim().isEmpty()) {
      throw new IllegalArgumentException(
          "L'identifiant du projet ne peut pas être nul ou vide");
    }

    // Vérification de l'unicité (insensible à la casse si tu veux)
    for (Projet existant : projets) {
      if (existant.getId().equalsIgnoreCase(p.getId())) {
        throw new IllegalArgumentException(
            "Un projet avec cet identifiant existe déjà");
      }
    }

    projets.add(p);
  }

  /**
   * Recherche et retourne un projet en fonction de son identifiant.
   *
   * @param id l'identifiant du projet recherché
   * @return le projet correspondant,
   * ou {@code null} si aucun projet ne correspond
   */
  public Projet getProjet(final String id) {
    if (id == null) {
      return null;
    }
    for (Projet p : projets) {
      if (id.equalsIgnoreCase(p.getId())) {
        return p;
      }
    }
    return null;
  }

  /**
   * Retourne une copie de la liste de tous les projets.
   * La copie défensive empêche les modifications externes
   * de la liste interne.
   *
   * @return une nouvelle liste contenant tous les projets
   */
  public List<Projet> getProjets() {
    return new ArrayList<>(projets); // copie défensive
  }
}
