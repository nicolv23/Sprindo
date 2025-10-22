package main.java.ca.uqam.sprindo.Modele;

import java.time.LocalDate;

/**
 * Représente un sprint dans le cadre de la gestion de projet Agile.
 * Un sprint possède un identifiant, un numéro, un objectif, ainsi qu'une date de début et de fin.
 */
public class Sprint {

    // Attributs
    private String id;
    private int numero;
    private String objectif;
    private LocalDate dateDebut;
    private LocalDate dateFin;

    /**
     * Constructeur complet pour créer un sprint avec tous les attributs.
     *
     * @param id         Identifiant unique du sprint.
     * @param numero     Numéro du sprint (ordre dans le projet).
     * @param objectif   Objectif principal du sprint.
     * @param dateDebut  Date de début du sprint.
     * @param dateFin    Date de fin du sprint.
     */
    public Sprint(String id, int numero, String objectif, LocalDate dateDebut, LocalDate dateFin) {
        this.id = id;
        this.numero = numero;
        this.objectif = objectif;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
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
     * @param id Nouvel identifiant du sprint.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Définit le numéro du sprint.
     *
     * @param numero Nouveau numéro du sprint.
     */
    public void setNumero(int numero) {
        this.numero = numero;
    }

    /**
     * Définit l'objectif du sprint.
     *
     * @param objectif Nouvel objectif du sprint.
     */
    public void setObjectif(String objectif) {
        this.objectif = objectif;
    }

    /**
     * Définit la date de début du sprint.
     *
     * @param dateDebut Nouvelle date de début.
     */
    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    /**
     * Définit la date de fin du sprint.
     *
     * @param dateFin Nouvelle date de fin.
     */
    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    /**
     * Retourne une représentation textuelle du sprint.
     *
     * @return Une chaîne décrivant les attributs du sprint.
     */
    @Override
    public String toString() {
        return "Sprint{" +
                "id='" + id + '\'' +
                ", numero=" + numero +
                ", objectif='" + objectif + '\'' +
                ", dateDebut=" + dateDebut +
                ", dateFin=" + dateFin +
                '}';
    }
}
