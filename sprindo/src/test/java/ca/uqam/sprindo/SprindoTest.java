package ca.uqam.sprindo;

import ca.uqam.sprindo.controleur.SprindoController;
import ca.uqam.sprindo.controleur.SprindoControllerImpl;
import ca.uqam.sprindo.vue.SprindoVue;
import ca.uqam.sprindo.vue.SprindoVueImpl;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import org.junit.Test;

import java.time.LocalDate;

import static org.junit.Assert.*;

/**
 * Tests d’intégration pour la classe Main et le fonctionnement global de Sprindo.
 * Vérifie le flux utilisateur via System.in / System.out et les interactions
 * à travers le menu console.
 */
public class SprindoTest {

  /**
   * Vérifie que le contrôleur peut être instancié sans erreur.
   */
   @Test
   public void testInitialisationController() {
      SprindoVue vue = new SprindoVueImpl();
      SprindoController controller = new SprindoControllerImpl(vue);
      assertNotNull(controller);
   }

  /**
   * Vérifie que la méthode Main.initialiserApplication() initialise correctement le contrôleur.
   */
   @Test
   public void testInitialiserApplicationDepuisMain() {
      SprindoController controller = Main.initialiserApplication();
      assertNotNull(controller);
      controller.ajouterProjet("P7", "Projet Main", "Test depuis main");
      controller.afficherProjet("P7");
   }

   /**
   * Vérifie qu’un choix invalide dans Main affiche un message d’erreur.
   */
    @Test
    public void testMainChoixInvalideAfficheMessage() {
        String input = "99\n10\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        Main.main(new String[]{});

        String console = out.toString();
        assertTrue(console.contains("Choix invalide"));

        System.setIn(System.in);
        System.setOut(System.out);
    }

  /**
   * Vérifie qu’on peut ajouter un projet via le menu.
   */
    @Test
    public void testMainAjouterProjet() {
      String input = "1\nP1\nNom projet\nDescription\n10\n";
      System.setIn(new ByteArrayInputStream(input.getBytes()));
      Main.main(new String[]{});
      System.setIn(System.in);
   }

  /**
   * Vérifie que les prompts d’ajout de projet apparaissent.
   */
    @Test
    public void testMainAjouterProjetAffichePrompts() {
        String input = "1\nP1\nNom projet\nDescription\n10\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        Main.main(new String[]{});

        String console = out.toString();
        assertTrue(console.contains("ID du projet :"));
        assertTrue(console.contains("Nom du projet :"));
        assertTrue(console.contains("Description :"));

        System.setIn(System.in);
        System.setOut(System.out);
    }

  /**
   * Vérifie que l’option d’affichage des projets fonctionne.
   */
    @Test
    public void testMainAfficherProjets() {
       String input = "2\n10\n";
       System.setIn(new ByteArrayInputStream(input.getBytes()));
       Main.main(new String[]{});
       System.setIn(System.in);
   }

  /**
   * Vérifie l’ajout d’un sprint via le menu.
   */
   @Test
   public void testMainAjouterSprint() {
      String input = "1\nP3\nNom\nDesc\n" +
          "3\nP3\nS1\n1\nObjectif\n2025-01-01\n2025-01-15\n" +
          "10\n";
      System.setIn(new ByteArrayInputStream(input.getBytes()));
      Main.main(new String[]{});
      System.setIn(System.in);
   }

  /**
   * Vérifie que les prompts d’ajout de sprint apparaissent.
   */
    @Test
    public void testMainAjouterSprintAffichePrompts() {
        // On crée d'abord le projet P3
        String input = ""
            + "1\nP3\nNom projet\nDesc projet\n" // ajouter projet
            + "3\nP3\nS1\n1\nObjectif\n2025-01-01\n2025-01-15\n" // ajouter sprint
            + "10\n"; // quitter

        System.setIn(new ByteArrayInputStream(input.getBytes()));
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        Main.main(new String[]{});

        String console = out.toString();
        assertTrue(console.contains("ID du projet :"));
        assertTrue(console.contains("ID du sprint :"));
        assertTrue(console.contains("Numéro du sprint :"));

        System.setIn(System.in);
        System.setOut(System.out);
    }

  /**
   * Vérifie l’affichage des sprints via le menu.
   */
    @Test
   public void testMainAfficherSprints() {
      String input = "4\nP3\n10\n";
      System.setIn(new ByteArrayInputStream(input.getBytes()));
      Main.main(new String[]{});
      System.setIn(System.in);
   }

  /**
   * Vérifie que l’affichage des sprints montre les prompts nécessaires.
   */
    @Test
    public void testMainAfficherSprintsAfficheMessage() {
        String input = "4\nP3\n10\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        Main.main(new String[]{});

        String console = out.toString();
        assertTrue(console.contains("ID du projet :"));

        System.setIn(System.in);
        System.setOut(System.out);
    }

   /**
   * Vérifie que l’affichage des projets montre le prompt utilisateur.
   */
    @Test
    public void testMainAfficherProjetsAfficheMessage() {
        String input = "2\n10\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        Main.main(new String[]{});

        String console = out.toString();
        assertTrue(console.contains("Votre choix :"));

        System.setIn(System.in);
        System.setOut(System.out);
    }

  /**
   * Vérifie que les prompts d’ajout de tâche apparaissent.
   */
    @Test
    public void testMainAjouterTacheAffichePrompts() {
        String input = ""
            + "1\nP3\nNom projet\nDesc projet\n" // créer projet
            + "3\nP3\nS1\n1\nObjectif\n2025-01-01\n2025-01-15\n" // créer sprint
            + "5\nP3\nS1\nT1\nTitre\nDesc\nÀ faire\n" // ajouter tâche
            + "10\n"; // quitter

        System.setIn(new ByteArrayInputStream(input.getBytes()));
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        Main.main(new String[]{});

        String console = out.toString();
        assertTrue(console.contains("ID du projet :"));
        assertTrue(console.contains("ID du sprint :"));
        assertTrue(console.contains("ID de la tâche :"));
        assertTrue(console.contains("Titre :"));

        System.setIn(System.in);
        System.setOut(System.out);
    }

  /**
   * Vérifie l’affichage des tâches d’un sprint.
   */
    @Test
   public void testMainAfficherTaches() {
      String input = "6\nP3\nS1\n10\n";
      System.setIn(new ByteArrayInputStream(input.getBytes()));
      Main.main(new String[]{});
      System.setIn(System.in);
   }

  /**
   * Vérifie que l’affichage des tâches montre les prompts nécessaires.
   */
    @Test
    public void testMainAfficherTachesAfficheMessage() {
        String input = "6\nP3\nS1\n10\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        Main.main(new String[]{});

        String console = out.toString();
        assertTrue(console.contains("ID du projet :"));
        assertTrue(console.contains("ID du sprint :"));

        System.setIn(System.in);
        System.setOut(System.out);
    }

  /**
   * Vérifie l’assignation d’une tâche via le menu.
   */
    @Test
   public void testMainAssignerTache() {
      String input = "1\nP9\nProjet Assignation\nDesc\n" +
          "3\nP9\nS9\n1\nSprint objectif\n2025-01-01\n2025-01-15\n" +
          "5\nP9\nS9\nT9\nTitre\nDesc\nÀ faire\n" +
          "7\nP9\nS9\nT9\nCharlie\n" +
          "10\n";
      System.setIn(new ByteArrayInputStream(input.getBytes()));
      Main.main(new String[]{});
      System.setIn(System.in);
   }

  /**
   * Vérifie que les prompts d’assignation apparaissent.
   */
    @Test
    public void testMainAssignerTacheAffichePrompts() {
        String input = ""
            + "1\nP3\nNom projet\nDesc projet\n"
            + "3\nP3\nS1\n1\nObjectif\n2025-01-01\n2025-01-15\n"
            + "5\nP3\nS1\nT1\nTitre\nDesc\nÀ faire\n"
            + "7\nP3\nS1\nT1\nAlice\n"
            + "10\n";

        System.setIn(new ByteArrayInputStream(input.getBytes()));
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        Main.main(new String[]{});

        String console = out.toString();
        assertTrue(console.contains("Nom de l'utilisateur :"));

        System.setIn(System.in);
        System.setOut(System.out);
    }

  /**
   * Vérifie la modification du statut d’une tâche via le menu.
   */
    @Test
   public void testMainModifierStatutTache() {
      String input = "1\nP10\nProjet Statut\nDesc\n" +
          "3\nP10\nS10\n1\nSprint objectif\n2025-01-01\n2025-01-15\n" +
          "5\nP10\nS10\nT10\nTitre\nDesc\nÀ faire\n" +
          "8\nP10\nS10\nT10\nTerminée\n" +
          "10\n";
      System.setIn(new ByteArrayInputStream(input.getBytes()));
      Main.main(new String[]{});
      System.setIn(System.in);
   }

  /**
   * Vérifie que les prompts de changement de statut apparaissent.
   */
    @Test
    public void testMainModifierStatutTacheAffichePrompts() {
        String input = ""
            + "1\nP3\nNom projet\nDesc projet\n"
            + "3\nP3\nS1\n1\nObjectif\n2025-01-01\n2025-01-15\n"
            + "5\nP3\nS1\nT1\nTitre\nDesc\nÀ faire\n"
            + "8\nP3\nS1\nT1\nTerminée\n"
            + "10\n";

        System.setIn(new ByteArrayInputStream(input.getBytes()));
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        Main.main(new String[]{});

        String console = out.toString();
        assertTrue(console.contains("Nouveau statut :"));

        System.setIn(System.in);
        System.setOut(System.out);
    }

  /**
   * Vérifie la suppression d’une tâche via le menu.
   */
    @Test
   public void testMainSupprimerTache() {
      String input = "9\nP3\nS1\nT1\n10\n";
      System.setIn(new ByteArrayInputStream(input.getBytes()));
      Main.main(new String[]{});
      System.setIn(System.in);
   }

  /**
   * Vérifie que les prompts de suppression apparaissent.
   */
    @Test
    public void testMainSupprimerTacheAffichePrompts() {
        String input = "9\nP3\nS1\nT1\n10\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        Main.main(new String[]{});

        String console = out.toString();
        assertTrue(console.contains("ID du projet :"));
        assertTrue(console.contains("ID du sprint :"));
        assertTrue(console.contains("ID de la tâche :"));

        System.setIn(System.in);
        System.setOut(System.out);
    }

  /**
   * Vérifie que quitter l’application affiche un message.
   */
    @Test
    public void testMainQuitterAfficheMessage() {
        String input = "10\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        Main.main(new String[]{});

        String console = out.toString();
        assertTrue(console.contains("Fermeture de l'application"));

        System.setIn(System.in);
        System.setOut(System.out);
    }

  /**
   * Vérifie l’affichage des statistiques globales via le menu.
   */
    @Test
   public void testMainAfficherStatistiquesGlobales() {
      String input = "11\n10\n";
      System.setIn(new ByteArrayInputStream(input.getBytes()));
      Main.main(new String[]{});
      System.setIn(System.in);
   }

  /**
   * Vérifie que les prompts de statistiques globales apparaissent.
   */
    @Test
    public void testMainAfficherStatistiquesGlobalesAfficheMessage() {
        String input = "11\n10\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        Main.main(new String[]{});

        String console = out.toString();
        assertTrue(console.contains("Votre choix :"));

        System.setIn(System.in);
        System.setOut(System.out);
    }

  /**
   * Vérifie que les prompts d’affichage des statistiques d’un sprint apparaissent.
   */
    @Test
    public void testMainAfficherStatistiquesSprintAffichePrompts() {
        String input = ""
            + "1\nP3\nNom projet\nDesc projet\n"
            + "3\nP3\nS1\n1\nObjectif\n2025-01-01\n2025-01-15\n"
            + "5\nP3\nS1\nT1\nTitre\nDesc\nÀ faire\n"
            + "12\nP3\nS1\n"
            + "10\n";

        System.setIn(new ByteArrayInputStream(input.getBytes()));
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        Main.main(new String[]{});

        String console = out.toString();
        assertTrue(console.contains("ID du projet :"));
        assertTrue(console.contains("ID du sprint :"));

        System.setIn(System.in);
        System.setOut(System.out);
    }

  /**
   * Vérifie l’affichage des statistiques d’un sprint via le menu.
   */
    @Test
   public void testMainAfficherStatistiquesSprint() {
      String input = "1\nP8\nProjet Stat\nDesc\n" +
          "3\nP8\nS8\n1\nObjectif\n2025-01-01\n2025-01-15\n" +
          "5\nP8\nS8\nT8\nTitre\nDesc\nÀ faire\n" +
          "12\nP8\nS8\n10\n";
      System.setIn(new ByteArrayInputStream(input.getBytes()));
      Main.main(new String[]{});
      System.setIn(System.in);
   }

  /**
   * Vérifie qu’un choix invalide ne fait pas planter le programme.
   */
   @Test
   public void testMainChoixInvalide() {
      String input = "99\n10\n";
      System.setIn(new ByteArrayInputStream(input.getBytes()));
      Main.main(new String[]{});
      System.setIn(System.in);
   }

  /**
   * Vérifie l’ajout et l’affichage d’un projet via le contrôleur directement.
   */
   @Test
   public void testAjouterEtAfficherProjet() {
      SprindoController controller = new SprindoControllerImpl(new SprindoVueImpl());
      controller.ajouterProjet("P1", "Projet Test", "Description");
      controller.afficherProjet("P1"); // ne doit pas planter
   }

  /**
   * Vérifie l’ajout d’un sprint puis son affichage.
   */
   @Test
   public void testAjouterSprintEtAfficher() {
      SprindoController controller = new SprindoControllerImpl(new SprindoVueImpl());
      controller.ajouterProjet("P2", "Projet Sprint", "Desc");
      controller.ajouterSprint("P2", "S1", 1, "Objectif", LocalDate.now(), LocalDate.now().plusDays(7));
      controller.afficherSprints("P2");
   }

  /**
   * Vérifie l’ajout d’une tâche puis son affichage.
   */
   @Test
   public void testAjouterTacheEtAfficher() {
      SprindoController controller = new SprindoControllerImpl(new SprindoVueImpl());
      controller.ajouterProjet("P3", "Projet Tâche", "Desc");
      controller.ajouterSprint("P3", "S1", 1, "Sprint", LocalDate.now(), LocalDate.now().plusDays(7));
      controller.ajouterTache("P3", "S1", "T1", "Titre", "Desc", "À faire", "Alice");
      controller.afficherTaches("P3", "S1");
   }

  /**
   * Vérifie assignation + changement de statut + affichage d’une tâche.
   */
   @Test
   public void testAssignerEtModifierStatutTache() {
      SprindoController controller = new SprindoControllerImpl(new SprindoVueImpl());
      controller.ajouterProjet("P4", "Projet Modif", "Desc");
      controller.ajouterSprint("P4", "S1", 1, "Sprint", LocalDate.now(), LocalDate.now().plusDays(7));
      controller.ajouterTache("P4", "S1", "T1", "Titre", "Desc", "À faire", null);
      controller.assignerTache("P4", "S1", "T1", "Bob");
      controller.modifierStatutTache("P4", "S1", "T1", "Terminée");
      controller.afficherTache("P4", "S1", "T1");
   }

  /**
   * Vérifie suppression d’une tâche + affichage de la liste mise à jour.
   */
   @Test
   public void testSupprimerTacheEtAfficherListe() {
      SprindoController controller = new SprindoControllerImpl(new SprindoVueImpl());
      controller.ajouterProjet("P5", "Projet Suppression", "Desc");
      controller.ajouterSprint("P5", "S1", 1, "Sprint", LocalDate.now(), LocalDate.now().plusDays(7));
      controller.ajouterTache("P5", "S1", "T1", "Titre", "Desc", "À faire", "User");
      controller.supprimerTache("P5", "S1", "T1");
      controller.afficherTaches("P5", "S1");
   }

  /**
   * Vérifie affichage des statistiques globales et des statistiques d’un sprint.
   */
   @Test
   public void testStatistiquesGlobalesEtSprint() {
      SprindoController controller = new SprindoControllerImpl(new SprindoVueImpl());
      controller.ajouterProjet("P6", "Projet Stats", "Desc");
      controller.ajouterSprint("P6", "S1", 1, "Sprint", LocalDate.now(), LocalDate.now().plusDays(7));
      controller.ajouterTache("P6", "S1", "T1", "Titre", "Desc", "En cours", "Dev");
      controller.afficherStatistiquesGlobales();
      controller.afficherStatistiquesSprint("P6", "S1");
   }
}
