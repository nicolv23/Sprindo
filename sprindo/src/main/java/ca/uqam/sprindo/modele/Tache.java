package ca.uqam.sprindo.modele;

/**
 * Représente une tâche dans le système de gestion.
 * Une tâche contient un identifiant unique, un titre,
 * une description, un statut et une personne à qui elle est assignée.
 */
public class Tache {

  /** Identifiant unique de la tâche. */
  private String id;

  /** Titre de la tâche. */
  private String titre;

  /** Description détaillée de la tâche. */
  private String description;

  /** Statut actuel de la tâche (par exemple :
   *  "À faire", "En cours", "Terminée"). */
  private String statut;

  /** Nom ou identifiant de la personne à qui la tâche est assignée. */
  private String assigneA;

  /**
   * Construit une nouvelle tâche avec tous ses attributs.
   *
   * @param idTache identifiant unique de la tâche
   * @param titreTache titre de la tâche
   * @param descriptionTache description détaillée de la tâche
   * @param statutTache statut actuel de la tâche
   * @param assigneAUser personne à qui la tâche est assignée
   */
  public Tache(final String idTache, final String titreTache,
               final String descriptionTache,
               final String statutTache, final String assigneAUser) {
    this.id = idTache;
    this.titre = titreTache;
    this.description = descriptionTache;
    this.statut = statutTache;
    this.assigneA = assigneAUser;
  }

  /**
   * Retourne l'identifiant de la tâche.
   *
   * @return identifiant de la tâche
   */
  public String getId() {
    return id;
  }

  /**
   * Retourne le titre de la tâche.
   *
   * @return titre de la tâche
   */
  public String getTitre() {
    return titre;
  }

  /**
   * Retourne la description de la tâche.
   *
   * @return description de la tâche
   */
  public String getDescription() {
    return description;
  }

  /**
   * Retourne le statut actuel de la tâche.
   *
   * @return statut de la tâche
   */
  public String getStatut() {
    return statut;
  }

  /**
   * Retourne la personne assignée à la tâche.
   *
   * @return nom ou identifiant de l'assigné
   */
  public String getAssigneA() {
    return assigneA;
  }

  /**
   * Modifie l'identifiant de la tâche.
   *
   * @param idTache nouvel identifiant
   */
  public void setId(final String idTache) {
    this.id = idTache;
  }

  /**
   * Modifie le titre de la tâche.
   *
   * @param titreTache nouveau titre
   */
  public void setTitre(final String titreTache) {
    this.titre = titreTache;
  }

  /**
   * Modifie la description de la tâche.
   *
   * @param descriptionTache nouvelle description
   */
  public void setDescription(final String descriptionTache) {
    this.description = descriptionTache;
  }

  /**
   * Modifie le statut de la tâche.
   *
   * @param statutTache nouveau statut
   */
  public void setStatut(final String statutTache) {
    this.statut = statutTache;
  }

  /**
   * Modifie la personne assignée à la tâche.
   *
   * @param assigneAUser nouvel assigné
   */
  public void setAssigneA(final String assigneAUser) {
    this.assigneA = assigneAUser;
  }
}
