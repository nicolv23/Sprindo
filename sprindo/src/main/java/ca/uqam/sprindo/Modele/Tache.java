package main.java.ca.uqam.sprindo.Modele;

/**
 * Représente une tâche dans le système de gestion.
 * Une tâche contient un identifiant unique, un titre, une description,
 * un statut et une personne à qui elle est assignée.
 */
public class Tache {

    /**
     * Identifiant unique de la tâche.
     */
    private String id;

    /**
     * Titre de la tâche.
     */
    private String titre;

    /**
     * Description détaillée de la tâche.
     */
    private String description;

    /**
     * Statut actuel de la tâche (par exemple : "À faire", "En cours", "Terminée").
     */
    private String statut;

    /**
     * Nom ou identifiant de la personne à qui la tâche est assignée.
     */
    private String assigneA;

    /**
     * Construit une nouvelle tâche avec tous ses attributs.
     * @param id identifiant unique de la tâche
     * @param titre titre de la tâche
     * @param description description détaillée de la tâche
     * @param statut statut actuel de la tâche
     * @param assigneA personne à qui la tâche est assignée
     */
    public Tache(String id, String titre, String description, String statut, String assigneA) {
        this.id = id;
        this.titre = titre;
        this.description = description;
        this.statut = statut;
        this.assigneA = assigneA;
    }

    /**
     * Retourne l'identifiant de la tâche.
     * @return identifiant de la tâche
     */
    public String getId() {
        return id;
    }

    /**
     * Retourne le titre de la tâche.
     * @return titre de la tâche
     */
    public String getTitre() {
        return titre;
    }

    /**
     * Retourne la description de la tâche.
     * @return description de la tâche
     */
    public String getDescription() {
        return description;
    }

    /**
     * Retourne le statut actuel de la tâche.
     * @return statut de la tâche
     */
    public String getStatut() {
        return statut;
    }

    /**
     * Retourne la personne assignée à la tâche.
     * @return nom ou identifiant de l'assigné
     */
    public String getAssigneA() {
        return assigneA;
    }

    /**
     * Modifie l'identifiant de la tâche.
     * @param id nouvel identifiant
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Modifie le titre de la tâche.
     * @param titre nouveau titre
     */
    public void setTitre(String titre) {
        this.titre = titre;
    }

    /**
     * Modifie la description de la tâche.
     * @param description nouvelle description
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Modifie le statut de la tâche.
     * @param statut nouveau statut
     */
    public void setStatut(String statut) {
        this.statut = statut;
    }

    /**
     * Modifie la personne assignée à la tâche.
     * @param assigneA nouvel assigné
     */
    public void setAssigneA(String assigneA) {
        this.assigneA = assigneA;
    }
}
