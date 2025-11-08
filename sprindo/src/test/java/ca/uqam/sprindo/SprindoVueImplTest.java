package ca.uqam.sprindo;

import ca.uqam.sprindo.modele.Projet;
import ca.uqam.sprindo.modele.Sprint;
import ca.uqam.sprindo.vue.SprindoVueImpl;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;

import static org.junit.Assert.*;

public class SprindoVueImplTest {

   private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
   private final PrintStream originalOut = System.out;
   private SprindoVueImpl vue;

   @Before
   public void setUp() {
      System.setOut(new PrintStream(outContent));
      vue = new SprindoVueImpl();
   }

   @After
   public void tearDown() {
      System.setOut(originalOut);
      outContent.reset();
   }

   @Test
   public void testAfficherMenu() {
      vue.afficherMenu();
      String output = outContent.toString();
      assertTrue(output.contains("===== SPRINDO - GESTION DE PROJETS AGILES ====="));
      assertTrue(output.contains("1. Ajouter un projet"));
      assertTrue(output.contains("12. Afficher les statistiques d’un sprint spécifique"));
   }

   @Test
   public void testAfficherProjet_Null() {
      vue.afficherProjet(null);
      String output = outContent.toString();
      assertTrue(output.contains("Aucun projet à afficher."));
   }

   @Test
   public void testAfficherProjet_Valide() {
      Projet projet = new Projet("P1", "Nom Projet", "Description Projet");
      vue.afficherProjet(projet);
      String output = outContent.toString();
      assertTrue(output.contains("ID          : P1"));
      assertTrue(output.contains("Nom         : Nom Projet"));
      assertTrue(output.contains("Description : Description Projet"));
   }

   @Test
   public void testAfficherProjets_Vide() {
      vue.afficherProjets(Collections.emptyList());
      String output = outContent.toString();
      assertTrue(output.contains("Aucun projet trouvé."));
   }

   @Test
   public void testAfficherProjets_Valide() {
      Projet p1 = new Projet("P1", "Nom1", "Desc1");
      Projet p2 = new Projet("P2", "Nom2", "Desc2");
      vue.afficherProjets(Arrays.asList(p1, p2));
      String output = outContent.toString();
      assertTrue(output.contains("ID          : P1"));
      assertTrue(output.contains("ID          : P2"));
   }

   @Test
   public void testAfficherSprint_Null() {
      vue.afficherSprint(null);
      String output = outContent.toString();
      assertTrue(output.contains("Aucun sprint à afficher."));
   }

   @Test
   public void testAfficherSprint_Valide() {
      Sprint sprint = new Sprint("S1", 1, "Objectif Sprint", LocalDate.of(2025, 1, 1), LocalDate.of(2025, 1, 15));
      vue.afficherSprint(sprint);
      String output = outContent.toString();
      assertTrue(output.contains("ID        : S1"));
      assertTrue(output.contains("Numéro    : 1"));
      assertTrue(output.contains("Objectif  : Objectif Sprint"));
      assertTrue(output.contains("Début     : 2025-01-01"));
      assertTrue(output.contains("Fin       : 2025-01-15"));
   }

   @Test
   public void testAfficherSprints_Vide() {
      vue.afficherSprints(Collections.emptyList());
      String output = outContent.toString();
      assertTrue(output.contains("Aucun sprint trouvé."));
   }

   @Test
   public void testAfficherSprints_Valide() {
      Sprint s1 = new Sprint("S1", 1, "Objectif 1", LocalDate.of(2025, 1, 1), LocalDate.of(2025, 1, 15));
      Sprint s2 = new Sprint("S2", 2, "Objectif 2", LocalDate.of(2025, 2, 1), LocalDate.of(2025, 2, 15));
      vue.afficherSprints(Arrays.asList(s1, s2));
      String output = outContent.toString();
      assertTrue(output.contains("ID        : S1"));
      assertTrue(output.contains("ID        : S2"));
   }
}
