package ca.uqam.sprindo;

import ca.uqam.sprindo.modele.Projet;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Tests unitaires pour le modèle Projet
 * Ces tests visent à assurer une couverture complète de tous les accesseurs,
 * mutateurs et du comportement général de la classe.
 */
public class ProjetTest {

   private Projet projet;

   @Before
   public void setUp() {
      projet = new Projet();
   }

   @Test
   public void testConstructeurParDefautCreeProjetVide() {
      assertNull(projet.getId());
      assertNull(projet.getNom());
      assertNull(projet.getDescription());
   }

   @Test
   public void testConstructeurCompletInitialiseChamps() {
      Projet p = new Projet("P1", "Nom projet", "Description projet");
      assertEquals("P1", p.getId());
      assertEquals("Nom projet", p.getNom());
      assertEquals("Description projet", p.getDescription());
   }

   @Test
   public void testSetEtGetId() {
      projet.setId("X1");
      assertEquals("X1", projet.getId());
   }

   @Test
   public void testSetEtGetNom() {
      projet.setNom("Projet Test");
      assertEquals("Projet Test", projet.getNom());
   }

   @Test
   public void testSetEtGetDescription() {
      projet.setDescription("Une description claire");
      assertEquals("Une description claire", projet.getDescription());
   }

   @Test
   public void testToStringRetourneInformationsCompletes() {
      projet.setId("A1");
      projet.setNom("Projet A");
      projet.setDescription("Description A");

      String result = projet.toString();
      assertTrue(result.contains("A1"));
      assertTrue(result.contains("Projet A"));
      assertTrue(result.contains("Description A"));
      assertTrue(result.startsWith("Projet{"));
   }

   @Test
   public void testToStringAvecChampsNulls() {
      Projet p = new Projet();
      String result = p.toString();
      assertTrue(result.contains("id='null'"));
      assertTrue(result.contains("nom='null'"));
      assertTrue(result.contains("description='null'"));
   }
}
