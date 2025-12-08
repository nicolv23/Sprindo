package ca.uqam.sprindo.modele;

/**
 * Représente un projet dans l'application de gestion agile Sprindo.
 * Cette classe modélise les informations essentielles d’un projet,
 * telles que son identifiant unique, son nom et sa description.
 *
 * Elle sert de structure de base pour manipuler les projets
 * dans les différentes fonctionnalités de l’application
 * comme (ajout, affichage, etc.).
 */
public class Projet {
  /** Identifiant unique du projet. */
  private String id;

  /** Nom du projet. */
  private String nom;

  /** Description détaillée du projet. */
  private String description;

  /**
   * Constructeur par défaut.
   * Crée un projet sans initialiser ses attributs.
   */
  public Projet() { }

  /**
   * Constructeur complet. Initialise un projet avec un identifiant
   * un nom et une description.
   *
   * @param idProjet identifiant unique du projet
   * @param nomProjet nom du projet
   * @param descriptionProjet description du projet
   */
  public Projet(final String idProjet, final String nomProjet,
                final String descriptionProjet) {
    this.id = idProjet;
    this.nom = nomProjet;
    this.description = descriptionProjet;
  }

  /**
   * Retourne l’identifiant unique du projet.
   *
   * @return l’identifiant du projet
   */
  public String getId() {
    return id;
  }

  /**
   * Définit l’identifiant unique du projet.
   *
   * @param nouvelId nouvel identifiant du projet
   */
  public void setId(final String nouvelId) {
    this.id = nouvelId;
  }

  /**
   * Retourne le nom du projet.
   *
   * @return le nom du projet
   */
  public String getNom() {
    return nom;
  }

  /**
   * Définit le nom du projet.
   *
   * @param nouveauNom nouveau nom du projet
   */
  public void setNom(final String nouveauNom) {
    this.nom = nouveauNom;
  }

  /**
   * Retourne la description du projet.
   *
   * @return la description du projet
   */
  public String getDescription() {
    return description;
  }

  /**
   * Définit la description du projet.
   *
   * @param nouvelleDescription nouvelle description du projet
   */
  public void setDescription(final String nouvelleDescription) {
    this.description = nouvelleDescription;
  }

}
