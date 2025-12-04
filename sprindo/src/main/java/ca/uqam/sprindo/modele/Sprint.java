package ca.uqam.sprindo.modele;

import java.time.LocalDate;

/**
 * Représente un sprint dans le cadre de la gestion de projet Agile.
 * Un sprint possède un identifiant, un numéro, un objectif,
 * ainsi qu'une date de début et de fin.
 */
public class Sprint {

  /**
   * Identifiant unique du sprint.
   */
  private String id;

  /**
   * Numéro du sprint dans le projet.
   */
  private int numero;

  /**
   * Objectif principal défini pour ce sprint.
   */
  private String objectif;

  /**
   * Date de début du sprint.
   */
  private LocalDate dateDebut;

  /**
   * Date de fin du sprint.
   */
  private LocalDate dateFin;

  /**
   * Constructeur complet pour créer un sprint avec tous les attributs.
   *
   * @param idSprint Identifiant unique du sprint.
   * @param numeroSprint Numéro du sprint (ordre dans le projet).
   * @param objectifSprint Objectif principal du sprint.
   * @param dateDebutSprint Date de début du sprint.
   * @param dateFinSprint Date de fin du sprint.
   */
  public Sprint(final String idSprint, final int numeroSprint,
                final String objectifSprint,
                final LocalDate dateDebutSprint,
                final LocalDate dateFinSprint) {
    this.id = idSprint;
    this.numero = numeroSprint;
    this.objectif = objectifSprint;
    this.dateDebut = dateDebutSprint;
    this.dateFin = dateFinSprint;
  }

  /**
   * Récupère l'identifiant du sprint.
   *
   * @return L'identifiant du sprint.
   */
  public String getId() {
    return id;
  }

  /**
   * Récupère le numéro du sprint.
   *
   * @return Le numéro du sprint.
   */
  public int getNumero() {
    return numero;
  }

  /**
   * Récupère l'objectif du sprint.
   *
   * @return L'objectif du sprint.
   */
  public String getObjectif() {
    return objectif;
  }

  /**
   * Récupère la date de début du sprint.
   *
   * @return La date de début.
   */
  public LocalDate getDateDebut() {
    return dateDebut;
  }

  /**
   * Récupère la date de fin du sprint.
   *
   * @return La date de fin.
   */
  public LocalDate getDateFin() {
    return dateFin;
  }

  /**
   * Définit l'identifiant du sprint.
   *
   * @param idSprint Nouvel identifiant du sprint.
   */
  public void setId(final String idSprint) {
    this.id = idSprint;
  }

  /**
   * Définit le numéro du sprint.
   *
   * @param numeroSprint Nouveau numéro du sprint.
   */
  public void setNumero(final int numeroSprint) {
    this.numero = numeroSprint;
  }

  /**
   * Définit l'objectif du sprint.
   *
   * @param objectifSprint Nouvel objectif du sprint.
   */
  public void setObjectif(final String objectifSprint) {
    this.objectif = objectifSprint;
  }

  /**
   * Définit la date de début du sprint.
   *
   * @param dateDebutSprint Nouvelle date de début.
   */
  public void setDateDebut(final LocalDate dateDebutSprint) {
    this.dateDebut = dateDebutSprint;
  }

  /**
   * Définit la date de fin du sprint.
   *
   * @param dateFinSprint Nouvelle date de fin.
   */
  public void setDateFin(final LocalDate dateFinSprint) {
    this.dateFin = dateFinSprint;
  }

}
