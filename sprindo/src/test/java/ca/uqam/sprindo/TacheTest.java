package ca.uqam.sprindo;

import ca.uqam.sprindo.modele.Tache;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Tests unitaires pour la classe {@link Tache}.
 * Vérifie les accesseurs et mutateurs du modèle.
 */
public class TacheTest {

   private Tache tache;

   /**
    * Initialise une tâche avec des valeurs valides avant chaque test.
    */
   @Before
   public void setUp() {
      tache = new Tache("T1", "Titre initial", "Description initiale", "À faire", "Alice");
   }

   /**
    * Vérifie le getter de l'identifiant.
    */
   @Test
   public void testGetId() {
      assertEquals("T1", tache.getId());
   }

   /**
    * Vérifie le getter du titre.
    */
   @Test
   public void testGetTitre() {
      assertEquals("Titre initial", tache.getTitre());
   }

   /**
    * Vérifie le getter de la description.
    */
   @Test
   public void testGetDescription() {
      assertEquals("Description initiale", tache.getDescription());
   }

   /**
    * Vérifie le getter du statut.
    */
   @Test
   public void testGetStatut() {
      assertEquals("À faire", tache.getStatut());
   }

   /**
    * Vérifie le getter du nom de l'utilisateur assigné.
    */
   @Test
   public void testGetAssigneA() {
      assertEquals("Alice", tache.getAssigneA());
   }

   /**
    * Vérifie la mise à jour de l'identifiant.
    */
   @Test
   public void testSetId() {
      tache.setId("T2");
      assertEquals("T2", tache.getId());
   }

   /**
    * Vérifie la mise à jour du titre.
    */
   @Test
   public void testSetTitre() {
      tache.setTitre("Nouveau titre");
      assertEquals("Nouveau titre", tache.getTitre());
   }

   /**
    * Vérifie la mise à jour de la description.
    */
   @Test
   public void testSetDescription() {
      tache.setDescription("Nouvelle description");
      assertEquals("Nouvelle description", tache.getDescription());
   }

   /**
    * Vérifie la mise à jour du statut.
    */
   @Test
   public void testSetStatut() {
      tache.setStatut("En cours");
      assertEquals("En cours", tache.getStatut());
   }

   /**
    * Vérifie la mise à jour du nom de l'utilisateur assigné.
    */
   @Test
   public void testSetAssigneA() {
      tache.setAssigneA("Bob");
      assertEquals("Bob", tache.getAssigneA());
   }
}
