package ca.uqam.sprindo;

import ca.uqam.sprindo.modele.Projet;
import ca.uqam.sprindo.modele.Sprint;
import ca.uqam.sprindo.modele.Tache;
import ca.uqam.sprindo.modele.Utilisateur;
import ca.uqam.sprindo.vue.SprindoVueImpl;
import java.util.Map;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;

import static org.junit.Assert.*;

/**
 * Tests unitaires pour la classe {@link SprindoVueImpl}.
 * Vérifie l'affichage de tous les éléments : projets, sprints, tâches, utilisateurs
 * ainsi que les statistiques et le menu principal.
 */
public class SprindoVueImplTest {

   private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
   private final PrintStream originalOut = System.out;
   private SprindoVueImpl vue;

   /**
   * Redirige la sortie console vers un flux interne avant chaque test.
   */
   @Before
   public void setUp() {
      System.setOut(new PrintStream(outContent));
      vue = new SprindoVueImpl();
   }

   /**
   * Restaure la sortie console après chaque test.
   */
   @After
   public void tearDown() {
      System.setOut(originalOut);
      outContent.reset();
   }

   /**
   * Vérifie l'affichage du menu principal.
   */
    @Test
    public void testAfficherMenu() {
        outContent.reset();
        vue.afficherMenu();
        String output = outContent.toString();

        assertTrue(output.contains("===== SPRINDO - GESTION DE PROJETS AGILES ====="));
        assertTrue(output.contains("1. Ajouter un projet"));
        assertTrue(output.contains("2. Afficher la liste des projets"));
        assertTrue(output.contains("3. Ajouter un sprint à un projet"));
        assertTrue(output.contains("4. Afficher les sprints d’un projet"));
        assertTrue(output.contains("5. Ajouter une tâche à un sprint"));
        assertTrue(output.contains("6. Afficher les tâches d’un sprint"));
        assertTrue(output.contains("7. Assigner une tâche à un utilisateur"));
        assertTrue(output.contains("8. Modifier le statut d’une tâche"));
        assertTrue(output.contains("9. Supprimer une tâche"));
        assertTrue(output.contains("10. Quitter l’application"));
        assertTrue(output.contains("11. Afficher les statistiques globales"));
        assertTrue(output.contains("12. Afficher les statistiques d’un sprint spécifique"));
        assertTrue(output.contains("==============================================="));
    }


   /**
   * Vérifie l'affichage d'un projet null.
   */
    @Test
   public void testAfficherProjet_Null() {
      vue.afficherProjet(null);
      String output = outContent.toString();
      assertTrue(output.contains("Aucun projet à afficher."));
   }

  /**
   * Vérifie l'affichage d'un projet valide.
   */
   @Test
   public void testAfficherProjet_Valide() {
      Projet projet = new Projet("P1", "Nom Projet", "Description Projet");
      vue.afficherProjet(projet);
      String output = outContent.toString();
      assertTrue(output.contains("---- Projet ----"));
      assertTrue(output.contains("ID          : P1"));
      assertTrue(output.contains("Nom         : Nom Projet"));
      assertTrue(output.contains("Description : Description Projet"));
      assertTrue(output.contains("----------------"));
   }

  /**
   * Vérifie l'affichage d'une liste vide de projets.
   */
   @Test
   public void testAfficherProjets_Vide() {
      vue.afficherProjets(Collections.emptyList());
      String output = outContent.toString();
      assertTrue(output.contains("Aucun projet trouvé."));
      assertTrue(output.contains("========================="));
   }

  /**
   * Vérifie l'affichage d'une liste de projets.
   */
   @Test
   public void testAfficherProjets_Valide() {
      Projet p1 = new Projet("P1", "Nom1", "Desc1");
      Projet p2 = new Projet("P2", "Nom2", "Desc2");
      vue.afficherProjets(Arrays.asList(p1, p2));
      String output = outContent.toString();
      assertTrue(output.contains("=== Liste des projets ==="));
      assertTrue(output.contains("ID          : P1"));
      assertTrue(output.contains("ID          : P2"));
      assertTrue(output.contains("========================="));
   }

   /**
   * Vérifie l'affichage d'un sprint null.
   */
   @Test
   public void testAfficherSprint_Null() {
      vue.afficherSprint(null);
      String output = outContent.toString();
      assertTrue(output.contains("Aucun sprint à afficher."));
   }

   /**
   * Vérifie l'affichage d'un sprint valide.
   */
   @Test
   public void testAfficherSprint_Valide() {
      Sprint sprint = new Sprint("S1", 1, "Objectif Sprint", LocalDate.of(2025, 1, 1), LocalDate.of(2025, 1, 15));
      vue.afficherSprint(sprint);
      String output = outContent.toString();
      assertTrue(output.contains("---- Sprint ----"));
      assertTrue(output.contains("ID        : S1"));
      assertTrue(output.contains("Numéro    : 1"));
      assertTrue(output.contains("Objectif  : Objectif Sprint"));
      assertTrue(output.contains("Début     : 2025-01-01"));
      assertTrue(output.contains("Fin       : 2025-01-15"));
      assertTrue(output.contains("----------------"));
   }

   /**
   * Vérifie l'affichage d'une liste vide de sprints.
   */
   @Test
   public void testAfficherSprints_Vide() {
      vue.afficherSprints(Collections.emptyList());
      String output = outContent.toString();
      assertTrue(output.contains("Aucun sprint trouvé."));
      assertTrue(output.contains("========================="));
   }

   /**
   * Vérifie l'affichage d'une liste de sprints.
   */
   @Test
   public void testAfficherSprints_Valide() {
      Sprint s1 = new Sprint("S1", 1, "Objectif 1", LocalDate.of(2025, 1, 1), LocalDate.of(2025, 1, 15));
      Sprint s2 = new Sprint("S2", 2, "Objectif 2", LocalDate.of(2025, 2, 1), LocalDate.of(2025, 2, 15));
      vue.afficherSprints(Arrays.asList(s1, s2));
      String output = outContent.toString();
      assertTrue(output.contains("=== Liste des sprints ==="));
      assertTrue(output.contains("ID        : S1"));
      assertTrue(output.contains("ID        : S2"));
      assertTrue(output.contains("========================="));
   }

   /**
   * Vérifie l'affichage d'une tâche null.
   */
    @Test
    public void testAfficherTache_Null() {
        vue.afficherTache(null);
        String output = outContent.toString();
        assertTrue(output.contains("Aucune tâche à afficher."));
    }

   /**
   * Vérifie l'affichage d'une tâche valide.
   */
    @Test
    public void testAfficherTache_Valide() {
        Tache tache = new Tache("T1", "Titre", "Desc", "À faire", "Alice");
        vue.afficherTache(tache);
        String output = outContent.toString();
        assertTrue(output.contains("---- Tâche ----"));
        assertTrue(output.contains("ID         : T1"));
        assertTrue(output.contains("Titre      : Titre"));
        assertTrue(output.contains("Description: Desc"));
        assertTrue(output.contains("Statut     : À faire"));
        assertTrue(output.contains("Assignée à : Alice"));
        assertTrue(output.contains("--------------"));
    }

   /**
   * Vérifie l'affichage d'une liste vide de tâches.
   */
    @Test
    public void testAfficherTaches_Vide() {
        vue.afficherTaches(Collections.emptyList());
        String output = outContent.toString();
        assertTrue(output.contains("Aucune tâche trouvée."));
        assertTrue(output.contains("======================="));
    }

   /**
   * Vérifie l'affichage d'une liste de tâches.
   */
    @Test
    public void testAfficherTaches_Valide() {
        Tache t1 = new Tache("T1", "Titre1", "Desc1", "À faire", "Bob");
        Tache t2 = new Tache("T2", "Titre2", "Desc2", "En cours", "Alice");
        vue.afficherTaches(Arrays.asList(t1, t2));
        String output = outContent.toString();
        assertTrue(output.contains("=== Liste des tâches ==="));
        assertTrue(output.contains("ID         : T1"));
        assertTrue(output.contains("ID         : T2"));
        assertTrue(output.contains("======================="));
    }

   /**
   * Vérifie l'affichage d'un utilisateur null.
   */
    @Test
    public void testAfficherUtilisateur_Null() {
        vue.afficherUtilisateur(null);
        String output = outContent.toString();
        assertTrue(output.contains("Aucun utilisateur à afficher."));
    }

   /**
   * Vérifie l'affichage d'un utilisateur valide.
   */
    @Test
    public void testAfficherUtilisateur_Valide() {
        Utilisateur u = new Utilisateur("Charlie", "Développeur");
        vue.afficherUtilisateur(u);
        String output = outContent.toString();
        assertTrue(output.contains("=== Utilisateur ==="));
        assertTrue(output.contains("Nom  : Charlie"));
        assertTrue(output.contains("Rôle : Développeur"));
        assertTrue(output.contains("==================="));
    }

   /**
   * Vérifie l'affichage des statistiques d'un projet vide.
   */
    @Test
    public void testAfficherStatistiques_Vide() {
        Projet projet = new Projet("P1", "Nom", "Desc");
        vue.afficherStatistiques(projet, 0, 0, Collections.emptyMap());
        String output = outContent.toString();
        assertTrue(output.contains("Aucune tâche."));
    }

   /**
   * Vérifie l'affichage des statistiques d'un projet avec données.
   */
    @Test
    public void testAfficherStatistiques_Valide() {
        Projet projet = new Projet("P1", "Nom", "Desc");
        Map<String, Integer> stats = Collections.singletonMap("À faire", 3);
        vue.afficherStatistiques(projet, 1, 3, stats);
        String output = outContent.toString();
        assertTrue(output.contains("=== Statistiques Projet ==="));
        assertTrue(output.contains("==========================="));
    }

   /**
   * Vérifie l'affichage des statistiques globales de la plateforme.
   */
    @Test
    public void testAfficherStatistiquesGlobales() {
        vue.afficherStatistiquesGlobales(2, 3, 5, 4);
        String output = outContent.toString();
        assertTrue(output.contains("=== Statistiques globales (Sprindo) ==="));
        assertTrue(output.contains("Nombre de projets     : 2"));
        assertTrue(output.contains("Nombre total de sprints: 3"));
        assertTrue(output.contains("Nombre total de tâches : 5"));
        assertTrue(output.contains("Nombre d’utilisateurs  : 4"));
        assertTrue(output.contains("======================================="));
    }

   /**
   * Vérifie l'affichage des statistiques d'un sprint vide.
   */
    @Test
    public void testAfficherStatistiquesSprint_Vide() {
        Sprint sprint = new Sprint("S1", 1, "Objectif", LocalDate.now(), LocalDate.now().plusDays(7));
        vue.afficherStatistiquesSprint(sprint, 0, 0, Collections.emptyMap());
        String output = outContent.toString();
        assertTrue(output.contains("Aucune tâche."));
    }

   /**
   * Vérifie l'affichage des statistiques d'un sprint valide.
   */
    @Test
    public void testAfficherStatistiquesSprint_Valide() {
        Sprint sprint = new Sprint("S1", 1, "Objectif", LocalDate.now(), LocalDate.now().plusDays(7));
        Map<String, Integer> stats = Collections.singletonMap("Terminée", 2);
        vue.afficherStatistiquesSprint(sprint, 5, 2, stats);
        String output = outContent.toString();
        assertTrue(output.contains("=== Statistiques du sprint ==="));
        assertTrue(output.contains("Objectif        : " + sprint.getObjectif()));
        assertTrue(output.contains("Par statut : Terminée=2"));
        assertTrue(output.contains("==============================="));
    }

   /**
   * Vérifie l'affichage de plusieurs statuts dans les statistiques de projet.
   */
    @Test
    public void testAfficherStatistiques_MultiStatuts() {
        Projet projet = new Projet("P2", "Nom", "Desc");
        Map<String, Integer> stats = Map.of("À faire", 2, "Terminée", 1);
        vue.afficherStatistiques(projet, 1, 3, stats);
        String output = outContent.toString();
        assertTrue(output.contains("À faire=2"));
        assertTrue(output.contains("Terminée=1"));
    }

}
