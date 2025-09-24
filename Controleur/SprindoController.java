import modele.Projet;
import modele.Sprint;
import modele.Tache;
import modele.Utilisateur;
import modele.impl.ProjetImpl;
import modele.SprintImpl;
import impl.TacheImpl;
import impl.UtilisateurImpl;

import java.time.LocalDate;
import java.util.List;
import java.util.HashMap;

public interface SprindoController {

    private final ProjetImpl projetImpl;
    private final SprintImpl sprintImpl;
    private final TacheImpl tacheImpl;
    private final UtilisateurImpl utilisateurImpl;
    private final SprindoVue vue;

    // Constructeur simplifié - crée les dépendances
    public SprindoController(SprindoVue vue)

    /* ======================
       Projets - Avec gestion d'erreurs
       ====================== */
    public void ajouterProjet(String id, String nom, String description)

    public void afficherProjet(String id)

    public void afficherProjets()

    /* ======================
       Sprints - Avec gestion d'erreurs
       ====================== */
    public void ajouterSprint(String projetId, String sprintId, int numero,
                              String objectif, LocalDate dateDebut, LocalDate dateFin)

    public void afficherSprint(String projetId, String sprintId)

    public void afficherSprints(String projetId)

    /* ======================
       Tâches
       ====================== */
    public void ajouterTache(String projetId, String sprintId,
                             String tacheId, String titre, String description,
                             String statut, String assigneA)

    public void afficherTache(String projetId, String sprintId, String tacheId)

    public void afficherTaches(String projetId, String sprintId)

    public void assignerTache(String projetId, String sprintId, String tacheId, String utilisateurNom)

    public void modifierStatutTache(String projetId, String sprintId, String tacheId, String nouveauStatut)

    public void supprimerTache(String projetId, String sprintId, String tacheId)

    /* ======================
       Utilisateurs
       ====================== */
    public void ajouterUtilisateur(String nom, String role)

    public void afficherUtilisateur(String nom)

    public void afficherUtilisateurs()

    /* ======================
       Méthodes utilitaires
       ====================== */

    public void afficherMenu()

    public void afficherStatistiques(String projetId)

}
