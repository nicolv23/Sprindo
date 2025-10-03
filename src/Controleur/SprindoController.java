package Controleur;

import java.time.LocalDate;

public interface SprindoController {

    /* ======================
       Projets - Avec gestion d'erreurs
       ====================== */
    public void ajouterProjet(String id, String nom, String description);



    /* ======================
       Sprints - Avec gestion d'erreurs
       ====================== */
    public void ajouterSprint(String projetId, String sprintId, int numero,
                              String objectif, LocalDate dateDebut, LocalDate dateFin);



    /* ======================
       Tâches
       ====================== */
    public void ajouterTache(String projetId, String sprintId,
                             String tacheId, String titre, String description,
                             String statut, String assigneA);


    public void assignerTache(String projetId, String sprintId, String tacheId, String utilisateurNom);

    public void modifierStatutTache(String projetId, String sprintId, String tacheId, String nouveauStatut);

    public void supprimerTache(String projetId, String sprintId, String tacheId);

    /* ======================
       Utilisateurs
       ====================== */
    public void ajouterUtilisateur(String nom, String role);

    public void afficherUtilisateur(String nom);

    public void afficherUtilisateurs();

    /* ======================
       Méthodes utilitaires
       ====================== */



    public void afficherStatistiques(String projetId);

}
