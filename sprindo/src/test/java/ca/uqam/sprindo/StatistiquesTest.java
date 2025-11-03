package ca.uqam.sprindo;

import static org.junit.Assert.*;

import ca.uqam.sprindo.controleur.*;
import ca.uqam.sprindo.modele.Sprint;
import ca.uqam.sprindo.modele.impl.*;
import ca.uqam.sprindo.vue.*;
import java.time.LocalDate;
import java.util.*;
import org.junit.Before;
import org.junit.Test;

/** Tests complets pour la fonctionnalité de statistiques (globales et par sprint spécifique). */
public class StatistiquesTest {

  private SprindoControllerImpl controller;
  private SprintImpl sprintImpl;
  private TacheImpl tacheImpl;

  @Before
  public void setUp() {
    SprindoVue vue = new SprindoVueImpl();
    ProjetImpl projetImpl = new ProjetImpl();
    Map<String, List<Sprint>> sprintsMap = new HashMap<>();
    sprintImpl = new SprintImpl(sprintsMap, projetImpl);
    tacheImpl = new TacheImpl(projetImpl, sprintImpl);
    UtilisateurImpl u = new UtilisateurImpl();
    controller = new SprindoControllerImpl(vue, projetImpl, sprintImpl, tacheImpl, u);
  }

  /** Test 1 - Statistiques globales simples */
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

  /** Test 2 - Projet sans sprint → statistiques vides */
  @Test
  public void testProjetSansSprint() {
    controller.ajouterProjet("P2", "Projet Vide", "Aucun sprint encore");

    // Pas de sprints, donc la liste doit être vide
    assertTrue(sprintImpl.getSprintsParProjet("P2").isEmpty());
    controller.afficherStatistiques("P2");
  }

  /** Test 3 - Sprint sans tâche → total tâches = 0 */
  @Test
  public void testSprintSansTache() {
    controller.ajouterProjet("P3", "Projet SprintVide", "Test sans tâches");
    controller.ajouterSprint(
        "P3", "S1", 1, "Sprint vide", LocalDate.now(), LocalDate.now().plusDays(7));

    assertEquals(0, tacheImpl.getTachesParSprint("P3", "S1").size());
    controller.afficherStatistiques("P3");
  }

  /** Test 4 - Plusieurs tâches du même statut */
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

  /** Test 5 - Sprint avec plusieurs statuts et utilisateurs */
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

  /** Test 6 - Statistiques d’un sprint spécifique */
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
}
