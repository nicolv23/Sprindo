package Vue;

import Modele.Projet;
import Modele.Sprint;
import Modele.Tache;
import Modele.Utilisateur;

import java.util.List;

public interface SprindoVue {
    void afficherMenu();
    void afficherProjet(Projet projet);
    void afficherProjets(List<Projet> projets);

    void afficherSprint(Sprint sprint);
    void afficherSprints(List<Sprint> sprints);

    void afficherTache(Tache tache);
    void afficherTaches(List<Tache> taches);

    void afficherUtilisateur(Utilisateur utilisateur);
}
