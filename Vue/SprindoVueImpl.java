import java.util.List;

public class SprindoVueImpl implements SprindoVue {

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
