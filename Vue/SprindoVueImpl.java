import java.util.List;

public class SprindoVueImpl implements SprindoVue {

    // Afficher un seul projet
    @Override
    public void afficherProjet(Projet projet) {
        if (projet == null) {
            System.out.println("Aucun projet à afficher.");
            return;
        }
        System.out.println("╔════════════════════════════════════════════╗");
        System.out.println("║          📌 PROJET                         ║");
        System.out.println("╠════════════════════════════════════════════╣");
        System.out.println("║ ID          : " + projet.getId());
        System.out.println("║ Nom         : " + projet.getNom());
        System.out.println("║ Description : " + projet.getDescription());
        System.out.println("╚════════════════════════════════════════════╝");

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
        for (Sprint sprint : sprints) {
            afficherSprint(sprint);
        }
        System.out.println("----------------------------");
    }
}
