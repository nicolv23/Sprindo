package ca.uqam.sprindo;

import ca.uqam.sprindo.modele.Tache;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Tests unitaires pour le modèle Tache.
 */
public class TacheTest {

   private Tache tache;

   @Before
   public void setUp() {
      tache = new Tache("T1", "Titre initial", "Description initiale", "À faire", "Alice");
   }

   @Test
   public void testGetId() {
      assertEquals("T1", tache.getId());
   }

   @Test
   public void testGetTitre() {
      assertEquals("Titre initial", tache.getTitre());
   }

   @Test
   public void testGetDescription() {
      assertEquals("Description initiale", tache.getDescription());
   }

   @Test
   public void testGetStatut() {
      assertEquals("À faire", tache.getStatut());
   }

   @Test
   public void testGetAssigneA() {
      assertEquals("Alice", tache.getAssigneA());
   }

   @Test
   public void testSetId() {
      tache.setId("T2");
      assertEquals("T2", tache.getId());
   }

   @Test
   public void testSetTitre() {
      tache.setTitre("Nouveau titre");
      assertEquals("Nouveau titre", tache.getTitre());
   }

   @Test
   public void testSetDescription() {
      tache.setDescription("Nouvelle description");
      assertEquals("Nouvelle description", tache.getDescription());
   }

   @Test
   public void testSetStatut() {
      tache.setStatut("En cours");
      assertEquals("En cours", tache.getStatut());
   }

   @Test
   public void testSetAssigneA() {
      tache.setAssigneA("Bob");
      assertEquals("Bob", tache.getAssigneA());
   }
}
