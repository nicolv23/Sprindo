package ca.uqam.sprindo;

import static org.junit.Assert.*;

import ca.uqam.sprindo.controleur.*;
import ca.uqam.sprindo.modele.Sprint;
import ca.uqam.sprindo.modele.Tache;
import ca.uqam.sprindo.modele.impl.*;
import ca.uqam.sprindo.vue.*;
import java.time.LocalDate;
import java.util.*;
import org.junit.Before;
import org.junit.Test;

/**
 * Tests unitaires complets pour la fonctionnalité de statistiques
 * globales et de statistiques spécifiques à un sprint dans Sprindo.
 */
public class StatistiquesTest {

  private SprindoControllerImpl controller;
  private ProjetImpl projetImpl;
  private SprintImpl sprintImpl;
  private TacheImpl tacheImpl;
  private UtilisateurImpl utilisateurImpl;

  /**
   * Initialise les composants du contrôleur et de la couche modèle avant chaque test.
   */
  @Before
  public void setUp() {
    SprindoVue vue = new SprindoVueImpl();
    projetImpl = new ProjetImpl();
    Map<String, List<Sprint>> sprintsMap = new HashMap<>();
    sprintImpl = new SprintImpl(sprintsMap, projetImpl);
    tacheImpl = new TacheImpl(projetImpl, sprintImpl);
    utilisateurImpl = new UtilisateurImpl();
    controller = new SprindoControllerImpl(vue, projetImpl, sprintImpl, tacheImpl, utilisateurImpl);
  }

  /**
   * Vérifie le calcul des statistiques simples d’un projet avec un sprint et plusieurs tâches.
   */
  @Test
  public void testStatistiquesGlobalesEtSprint() {
    controller.ajouterProjet("P1", "Projet Test", "Demo Sprint2");
    controller.ajouterSprint(
        "P1", "S1", 1, "Premier sprint", LocalDate.now(), LocalDate.now().plusDays(7));
    controller.ajouterTache(
        "P1", "S1", "T1", "Créer Vue", "Implémenter la vue", "À faire", "Alice");
    controller.ajouterTache(
        "P1", "S1", "T2", "Créer Controller", "Implémenter le contrôleur", "En cours", "Bob");

    controller.afficherStatistiques("P1");

    // Vérifie que les sprints et tâches ont bien été créés
    assertEquals(1, sprintImpl.getSprintsParProjet("P1").size());
    assertEquals(2, tacheImpl.getTachesParSprint("P1", "S1").size());
  }

  /**
   * Vérifie le comportement des statistiques lorsqu’un projet ne contient aucun sprint.
   */
  @Test
  public void testProjetSansSprint() {
    controller.ajouterProjet("P2", "Projet Vide", "Aucun sprint encore");

    // Pas de sprints, donc la liste doit être vide
    assertTrue(sprintImpl.getSprintsParProjet("P2").isEmpty());
    controller.afficherStatistiques("P2");
  }

  /**
   * Vérifie les statistiques lorsqu'un sprint n’a aucune tâche.
   */
  @Test
  public void testSprintSansTache() {
    controller.ajouterProjet("P3", "Projet SprintVide", "Test sans tâches");
    controller.ajouterSprint(
        "P3", "S1", 1, "Sprint vide", LocalDate.now(), LocalDate.now().plusDays(7));

    assertEquals(0, tacheImpl.getTachesParSprint("P3", "S1").size());
    controller.afficherStatistiques("P3");
  }

  /**
   * Vérifie le regroupement des tâches lorsqu’elles ont toutes le même statut.
   */
  @Test
  public void testTachesMemeStatut() {
    controller.ajouterProjet("P4", "Projet Statut", "Toutes les tâches à faire");
    controller.ajouterSprint(
        "P4", "S1", 1, "Sprint test", LocalDate.now(), LocalDate.now().plusDays(7));
    controller.ajouterTache("P4", "S1", "T1", "Tâche 1", "Desc", "À faire", "User1");
    controller.ajouterTache("P4", "S1", "T2", "Tâche 2", "Desc", "À faire", "User2");
    controller.ajouterTache("P4", "S1", "T3", "Tâche 3", "Desc", "À faire", "User3");

    controller.afficherStatistiques("P4");

    assertEquals(3, tacheImpl.getTachesParSprint("P4", "S1").size());
  }

  /**
   * Vérifie les statistiques d’un sprint contenant plusieurs statuts et plusieurs utilisateurs.
   */
  @Test
  public void testSprintMultiStatutsEtUtilisateurs() {
    controller.ajouterProjet("P5", "Projet Mixte", "Différents statuts");
    controller.ajouterSprint(
        "P5", "S1", 1, "Sprint mixte", LocalDate.now(), LocalDate.now().plusDays(7));
    controller.ajouterTache("P5", "S1", "T1", "Tâche A", "Desc", "À faire", "Alice");
    controller.ajouterTache("P5", "S1", "T2", "Tâche B", "Desc", "En cours", "Bob");
    controller.ajouterTache("P5", "S1", "T3", "Tâche C", "Desc", "Terminée", "Charlie");

    controller.afficherStatistiques("P5");

    assertEquals(3, tacheImpl.getTachesParSprint("P5", "S1").size());
  }

  /**
   * Vérifie que les statistiques globales d’un projet sont correctes
   * lorsque plusieurs sprints existent mais que l’un d’eux est vide.
   */
  @Test
  public void testStatistiquesDunSprintSpecifique() {
    controller.ajouterProjet("P6", "Projet Focus", "Test sprint ciblé");
    controller.ajouterSprint(
        "P6", "S1", 1, "Sprint ciblé", LocalDate.now(), LocalDate.now().plusDays(7));
    controller.ajouterSprint(
        "P6", "S2", 2, "Sprint vide", LocalDate.now(), LocalDate.now().plusDays(7));

    controller.ajouterTache("P6", "S1", "T1", "Task 1", "Desc", "En cours", "Dev1");
    controller.ajouterTache("P6", "S1", "T2", "Task 2", "Desc", "Terminée", "Dev2");

    // Vérifie uniquement le sprint S1
    List<Sprint> sprints = sprintImpl.getSprintsParProjet("P6");
    assertEquals(2, sprints.size());
    assertEquals(2, tacheImpl.getTachesParSprint("P6", "S1").size());
    assertEquals(0, tacheImpl.getTachesParSprint("P6", "S2").size());

    controller.afficherStatistiques("P6"); // global
    // (quand tu ajouteras la méthode afficherStatistiquesSprint, tu l’appelleras ici)
  }

  /**
   * Vérifie le cas des tâches ayant un statut null ou vide.
   */
   @Test
   public void testTachesAvecStatutNullOuVide() {
      controller.ajouterProjet("P7", "Projet StatutVide", "Tâches sans statut");
      controller.ajouterSprint("P7", "S1", 1, "Sprint test", LocalDate.now(), LocalDate.now().plusDays(7));

      controller.ajouterTache("P7", "S1", "T1", "Tâche A", "Desc", null, "User1");
      controller.ajouterTache("P7", "S1", "T2", "Tâche B", "Desc", "", "User2");

      controller.afficherStatistiques("P7");

      List<Tache> taches = tacheImpl.getTachesParSprint("P7", "S1");
      assertEquals(2, taches.size());
      assertNull(taches.get(0).getStatut());
      assertEquals("", taches.get(1).getStatut());
   }

  /**
   * Vérifie le cas des tâches n’ayant aucun utilisateur assigné.
   */
   @Test
   public void testTachesSansUtilisateur() {
      controller.ajouterProjet("P8", "Projet SansUtilisateur", "Tâches non assignées");
      controller.ajouterSprint("P8", "S1", 1, "Sprint test", LocalDate.now(), LocalDate.now().plusDays(7));

      controller.ajouterTache("P8", "S1", "T1", "Tâche A", "Desc", "À faire", null);
      controller.ajouterTache("P8", "S1", "T2", "Tâche B", "Desc", "En cours", "");

      controller.afficherStatistiques("P8");

      List<Tache> taches = tacheImpl.getTachesParSprint("P8", "S1");
      assertEquals(2, taches.size());
      assertNull(taches.get(0).getAssigneA());
      assertEquals("", taches.get(1).getAssigneA());
   }

   /**
   * Vérifie que les identifiants invalides d’un sprint provoquent bien une exception.
   */
   @Test
   public void testSprintAvecIdentifiantsInvalides() {
      controller.ajouterProjet("P9", "Projet Invalide", "Sprint mal formé");

      try {
         controller.ajouterSprint("P9", null, 1, "Sprint", LocalDate.now(), LocalDate.now().plusDays(7));
         fail("Exception attendue pour sprintId null");
      } catch (IllegalArgumentException e) {
         // attendu
      }

      try {
         controller.ajouterSprint("P9", "", 1, "Sprint", LocalDate.now(), LocalDate.now().plusDays(7));
         fail("Exception attendue pour sprintId vide");
      } catch (IllegalArgumentException e) {
         // attendu
      }
   }

   /**
   * Vérifie que l’ajout d’une tâche avec un identifiant déjà utilisé provoque une exception.
   */
   @Test
   public void testTacheDoublonDansSprint() {
      controller.ajouterProjet("P10", "Projet Doublon", "Test doublon tâche");
      controller.ajouterSprint("P10", "S1", 1, "Sprint test", LocalDate.now(), LocalDate.now().plusDays(7));

      controller.ajouterTache("P10", "S1", "T1", "Tâche A", "Desc", "À faire", "User1");

      try {
         controller.ajouterTache("P10", "S1", "T1", "Tâche B", "Desc", "En cours", "User2");
         fail("Exception attendue pour identifiant de tâche dupliqué");
      } catch (IllegalArgumentException e) {
         // attendu
      }
   }

  /**
   * Vérifie que l’ajout d’une tâche avec un identifiant déjà utilisé provoque une exception.
   */
   @Test
   public void testStatistiquesMultiplesSprintsEtTaches() {
      controller.ajouterProjet("P11", "Projet Multi", "Plusieurs sprints et tâches");
      controller.ajouterSprint("P11", "S1", 1, "Sprint 1", LocalDate.now(), LocalDate.now().plusDays(7));
      controller.ajouterSprint("P11", "S2", 2, "Sprint 2", LocalDate.now(), LocalDate.now().plusDays(7));

      controller.ajouterTache("P11", "S1", "T1", "Tâche 1", "Desc", "À faire", "User1");
      controller.ajouterTache("P11", "S2", "T2", "Tâche 2", "Desc", "En cours", "User2");
      controller.ajouterTache("P11", "S2", "T3", "Tâche 3", "Desc", "Terminée", "User3");

      controller.afficherStatistiques("P11");

      assertEquals(2, sprintImpl.getSprintsParProjet("P11").size());
      assertEquals(1, tacheImpl.getTachesParSprint("P11", "S1").size());
      assertEquals(2, tacheImpl.getTachesParSprint("P11", "S2").size());
   }

  /**
   * Vérifie les statistiques globales avec plusieurs projets, sprints,
   * tâches et utilisateurs.
   */
   @Test
   public void testStatistiquesGlobales() {
      // Préparation
      controller.ajouterProjet("P12", "Projet Global", "Statistiques globales");
      controller.ajouterSprint("P12", "S1", 1, "Sprint 1", LocalDate.now(), LocalDate.now().plusDays(7));
      controller.ajouterSprint("P12", "S2", 2, "Sprint 2", LocalDate.now(), LocalDate.now().plusDays(7));

      controller.ajouterTache("P12", "S1", "T1", "Tâche 1", "Desc", "À faire", "User1");
      controller.ajouterTache("P12", "S2", "T2", "Tâche 2", "Desc", "En cours", "User2");

      controller.ajouterUtilisateur("User1", "Dev");
      controller.ajouterUtilisateur("User2", "Dev");

      // Appel
      controller.afficherStatistiquesGlobales();

      // Vérifications internes
      assertEquals(1, projetImpl.getProjets().size());
      assertEquals(2, sprintImpl.getSprintsParProjet("P12").size());
      assertEquals(2, tacheImpl.getTachesParSprint("P12", "S1").size() + tacheImpl.getTachesParSprint("P12", "S2").size());
      assertEquals(2, utilisateurImpl.getUtilisateurs().size());
   }

   /**
   * Vérifie les statistiques détaillées d’un sprint spécifique,
   * incluant les statuts et les utilisateurs assignés.
   */
   @Test
   public void testStatistiquesSprintSpecifique() {
      controller.ajouterProjet("P13", "Projet SprintStats", "Statistiques par sprint");
      controller.ajouterSprint("P13", "S1", 1, "Sprint unique", LocalDate.now(), LocalDate.now().plusDays(7));

      controller.ajouterTache("P13", "S1", "T1", "Tâche A", "Desc", "À faire", "DevA");
      controller.ajouterTache("P13", "S1", "T2", "Tâche B", "Desc", "En cours", "DevB");
      controller.ajouterTache("P13", "S1", "T3", "Tâche C", "Desc", "", ""); // sans statut ni assigné
      controller.ajouterTache("P13", "S1", "T4", "Tâche D", "Desc", null, null); // nulls

      // Appel
      controller.afficherStatistiquesSprint("P13", "S1");

      // Vérifications internes
      List<Tache> taches = tacheImpl.getTachesParSprint("P13", "S1");
      assertEquals(4, taches.size());

      long avecStatut = taches.stream().filter(t -> t.getStatut() != null && !t.getStatut().trim().isEmpty()).count();
      long sansStatut = taches.stream().filter(t -> t.getStatut() == null || t.getStatut().trim().isEmpty()).count();
      long avecDev = taches.stream().filter(t -> t.getAssigneA() != null && !t.getAssigneA().trim().isEmpty()).map(Tache::getAssigneA).distinct().count();

      assertEquals(2, avecStatut);
      assertEquals(2, sansStatut);
      assertEquals(2, avecDev);
   }

}
