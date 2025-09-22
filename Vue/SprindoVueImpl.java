import java.util.List;

public class SprindoVueImpl implements SprindoVue {

    // Afficher un seul projet
    @Override
    public void afficherProjet(Projet projet) {
        if (projet == null) {
            System.out.println("Aucun projet à afficher.");
            return;
        }

        System.out.println("---- Projet ----");
        System.out.println(" ID          : " + projet.getId());
        System.out.println(" Nom         : " + projet.getNom());
        System.out.println(" Description : " + projet.getDescription());
        System.out.println("-----------------");

    }

    // Afficher plusieurs projets
    @Override
    public void afficherProjets(List<Projet> projets) {
        if (projets == null || projets.isEmpty()) {
            System.out.println("Aucun projet trouvé.");
            return;
        }
        System.out.println("=== Liste des projets ===");
        for (Projet p : projets) {
            afficherProjet(p); // réutilise la méthode ci-dessus
        }
    }

    @Override
    public void afficherSprint(Sprint sprint) {
        System.out.println("---- Sprint ----");
        System.out.println("ID: " + sprint.getId());
        System.out.println("Numéro: " + sprint.getNumero());
        System.out.println("Objectif: " + sprint.getObjectif());
        System.out.println("Date de début: " + sprint.getDateDebut());
        System.out.println("Date de fin: " + sprint.getDateFin());
        System.out.println("----------------");
    }

    @Override
    public void afficherSprints(List<Sprint> sprints) {
        System.out.println("---- Liste des Sprints ----");
        if (sprints == null || sprints.isEmpty()) {
            System.out.println("Aucun sprint trouvé.");
            return;
        }
        for (Sprint sprint : sprints) {
            afficherSprint(sprint);
        }
        System.out.println("----------------------------");
    }

    public void afficherTache(Tache tache) {
        System.out.println("---- Tache ----");
        System.out.println("ID: " + tache.getId());
        System.out.println("Titre: " + tache.getTitre());
        System.out.println("Description: " + tache.getDescription());
        System.out.println("Status: " + tache.getStatut());
        System.out.println("Assigne à: " + tache.getAssigneA());
        System.out.println("----------------");
    }

    @Override
    public void afficherTaches(List<Tache> taches) {
        System.out.println("---- Liste des taches ----");
        if (taches == null || taches.isEmpty()) {
            System.out.println("Aucune taches trouvé.");
            return;
        }
        for (Tache tache : taches) {
            afficherTache(tache);
        }
        System.out.println("----------------------------");
    }
}
