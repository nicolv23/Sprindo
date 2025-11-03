package ca.uqam.sprindo;

import ca.uqam.sprindo.modele.Utilisateur;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Tests unitaires pour la classe Utilisateur.
 */
public class UtilisateurTest {

   private Utilisateur utilisateur;

   @Before
   public void setUp() {
      utilisateur = new Utilisateur("Alice", "Développeur");
   }

   @Test
   public void testConstructeur() {
      assertEquals("Alice", utilisateur.getNom());
      assertEquals("Développeur", utilisateur.getRole());
   }

   @Test
   public void testSetNom() {
      utilisateur.setNom("Bob");
      assertEquals("Bob", utilisateur.getNom());
   }

   @Test
   public void testSetRole() {
      utilisateur.setRole("Chef de projet");
      assertEquals("Chef de projet", utilisateur.getRole());
   }

   @Test
   public void testGetNom() {
      assertEquals("Alice", utilisateur.getNom());
   }

   @Test
   public void testGetRole() {
      assertEquals("Développeur", utilisateur.getRole());
   }

   @Test
   public void testChangerNomEtRoleSimultanement() {
      utilisateur.setNom("Charlie");
      utilisateur.setRole("Scrum Master");
      assertEquals("Charlie", utilisateur.getNom());
      assertEquals("Scrum Master", utilisateur.getRole());
   }
}
