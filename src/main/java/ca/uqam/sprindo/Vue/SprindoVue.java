package main.java.ca.uqam.sprindo.Vue;

import main.java.ca.uqam.sprindo.Modele.Projet;
import main.java.ca.uqam.sprindo.Modele.Sprint;
import main.java.ca.uqam.sprindo.Modele.Tache;
import main.java.ca.uqam.sprindo.Modele.Utilisateur;

import java.util.List;
import java.util.Map;

public interface SprindoVue {
    void afficherMenu();
    void afficherProjet(Projet projet);
    void afficherProjets(List<Projet> projets);
    void afficherStatistiques(Projet projet, int nbSprints, int totalTaches, Map<String, Integer> parStatut);

    void afficherSprint(Sprint sprint);
    void afficherSprints(List<Sprint> sprints);

    void afficherTache(Tache tache);
    void afficherTaches(List<Tache> taches);

    void afficherUtilisateur(Utilisateur utilisateur);
}
