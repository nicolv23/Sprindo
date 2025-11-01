package ca.uqam.sprindo.modele;

/**
 * Représente un projet dans l'application de gestion agile Sprindo. Cette classe modélise les
 * informations essentielles d’un projet, telles que son identifiant unique, son nom et sa
 * description.
 *
 * <p>Elle sert de structure de base pour manipuler les projets dans les différentes fonctionnalités
 * de l’application (ajout, affichage, etc.).
 */
public class Projet {
  /** Identifiant unique du projet. */
  private String id;

  /** Nom du projet. */
  private String nom;

  /** Description détaillée du projet. */
  private String description;

  /**
   * Constructeur par défaut. Permet de créer un projet sans initialiser ses attributs
   * immédiatement.
   */
  public Projet() {}

  /**
   * Constructeur complet. Initialise un projet avec un identifiant, un nom et une description.
   *
   * @param id identifiant unique du projet
   * @param nom nom du projet
   * @param description description du projet
   */
  public Projet(String id, String nom, String description) {
    this.id = id;
    this.nom = nom;
    this.description = description;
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
   * @param id nouvel identifiant du projet
   */
  public void setId(String id) {
    this.id = id;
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
   * @param nom nouveau nom du projet
   */
  public void setNom(String nom) {
    this.nom = nom;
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
   * @param description nouvelle description du projet
   */
  public void setDescription(String description) {
    this.description = description;
  }

  /**
   * Retourne une représentation textuelle du projet.
   *
   * @return une chaîne contenant l'id, le nom et la description
   */
  @Override
  public String toString() {
    return String.format("Projet{id='%s', nom='%s', description='%s'}", id, nom, description);
  }
}
