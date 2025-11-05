package ca.uqam.sprindo;

import ca.uqam.sprindo.controleur.SprindoController;
import ca.uqam.sprindo.controleur.SprindoControllerImpl;
import ca.uqam.sprindo.vue.SprindoVue;
import ca.uqam.sprindo.vue.SprindoVueImpl;
import org.junit.Test;

import java.time.LocalDate;

import static org.junit.Assert.*;

public class SprindoTest {

   @Test
   public void testInitialisationController() {
      SprindoVue vue = new SprindoVueImpl();
      SprindoController controller = new SprindoControllerImpl(vue);
      assertNotNull(controller);
   }

   @Test
   public void testAjouterEtAfficherProjet() {
      SprindoController controller = new SprindoControllerImpl(new SprindoVueImpl());
      controller.ajouterProjet("P1", "Projet Test", "Description");
      controller.afficherProjet("P1"); // ne doit pas planter
   }

   @Test
   public void testAjouterSprintEtAfficher() {
      SprindoController controller = new SprindoControllerImpl(new SprindoVueImpl());
      controller.ajouterProjet("P2", "Projet Sprint", "Desc");
      controller.ajouterSprint("P2", "S1", 1, "Objectif", LocalDate.now(), LocalDate.now().plusDays(7));
      controller.afficherSprints("P2");
   }

   @Test
   public void testAjouterTacheEtAfficher() {
      SprindoController controller = new SprindoControllerImpl(new SprindoVueImpl());
      controller.ajouterProjet("P3", "Projet Tâche", "Desc");
      controller.ajouterSprint("P3", "S1", 1, "Sprint", LocalDate.now(), LocalDate.now().plusDays(7));
      controller.ajouterTache("P3", "S1", "T1", "Titre", "Desc", "À faire", "Alice");
      controller.afficherTaches("P3", "S1");
   }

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

   @Test
   public void testSupprimerTacheEtAfficherListe() {
      SprindoController controller = new SprindoControllerImpl(new SprindoVueImpl());
      controller.ajouterProjet("P5", "Projet Suppression", "Desc");
      controller.ajouterSprint("P5", "S1", 1, "Sprint", LocalDate.now(), LocalDate.now().plusDays(7));
      controller.ajouterTache("P5", "S1", "T1", "Titre", "Desc", "À faire", "User");
      controller.supprimerTache("P5", "S1", "T1");
      controller.afficherTaches("P5", "S1");
   }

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
