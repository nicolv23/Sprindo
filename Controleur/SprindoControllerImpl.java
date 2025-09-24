package controleur;

import modele.Sprint;
import vue.SprindoVue;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SprindoControllerImpl {

    private SprindoVue vue;
    private List<Sprint> sprints;

    public SprindoController(SprindoVue vue, List<Sprint> sprints) {
        this.vue = vue;
        this.sprints = new ArrayList<>();
    }

    private void ajouterSprint(Scanner scanner) {
        System.out.println("ID du sprint : ");
        String id = scanner.nextLine();

        System.out.println("Numéro du sprint : ");
        int numero = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Objectif : ");
        String objectif = scanner.nextLine();

        System.out.println("Date de début (AAAA-MM-JJ) : ");
        LocalDate dateDebut = LocalDate.parse(scanner.nextLine());

        System.out.println("Date de fin (AAAA-MM-JJ) : ");
        LocalDate dateFin = LocalDate.parse(scanner.nextLine());

        Sprint sprint = new Sprint(id, numero, objectif, dateDebut, dateFin);
        sprints.add(sprint);
        System.out.println("Sprint ajouté avec succès !");
    }

    private void afficherTousLesSprints() {
        vue.afficherSprints(sprints);
    }
}