package ca.uqam.sprindo;

import ca.uqam.sprindo.modele.Utilisateur;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Tests unitaires pour la classe {@link Utilisateur}.
 * Vérifie les constructeurs, accesseurs et mutateurs.
 */
public class UtilisateurTest {

   private Utilisateur utilisateur;

   /**
    * Initialise un utilisateur avant chaque test.
    */
   @Before
   public void setUp() {
      utilisateur = new Utilisateur("Alice", "Développeur");
   }

   /**
    * Vérifie que le constructeur initialise correctement les champs.
    */
   @Test
   public void testConstructeur() {
      assertEquals("Alice", utilisateur.getNom());
      assertEquals("Développeur", utilisateur.getRole());
   }

   /**
    * Vérifie la mise à jour du nom de l'utilisateur.
    */
   @Test
   public void testSetNom() {
      utilisateur.setNom("Bob");
      assertEquals("Bob", utilisateur.getNom());
   }

   /**
    * Vérifie la mise à jour du rôle de l'utilisateur.
    */
   @Test
   public void testSetRole() {
      utilisateur.setRole("Chef de projet");
      assertEquals("Chef de projet", utilisateur.getRole());
   }

   /**
    * Vérifie le getter du nom.
    */
   @Test
   public void testGetNom() {
      assertEquals("Alice", utilisateur.getNom());
   }

   /**
    * Vérifie le getter du rôle.
    */
   @Test
   public void testGetRole() {
      assertEquals("Développeur", utilisateur.getRole());
   }

   /**
    * Vérifie que les champs nom et rôle peuvent être modifiés successivement.
    */
   @Test
   public void testChangerNomEtRoleSimultanement() {
      utilisateur.setNom("Charlie");
      utilisateur.setRole("Scrum Master");
      assertEquals("Charlie", utilisateur.getNom());
      assertEquals("Scrum Master", utilisateur.getRole());
   }
}
