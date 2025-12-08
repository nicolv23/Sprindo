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

   /**
    * Initialise un projet vide avant chaque test.
    */
   @Before
   public void setUp() {
      projet = new Projet();
   }

   /**
    * Vérifie que le constructeur par défaut crée un projet avec des champs nuls.
    */
   @Test
   public void testConstructeurParDefautCreeProjetVide() {
      assertNull(projet.getId());
      assertNull(projet.getNom());
      assertNull(projet.getDescription());
   }

   /**
    * Vérifie que le constructeur complet initialise correctement les champs.
    */
   @Test
   public void testConstructeurCompletInitialiseChamps() {
      Projet p = new Projet("P1", "Nom projet", "Description projet");
      assertEquals("P1", p.getId());
      assertEquals("Nom projet", p.getNom());
      assertEquals("Description projet", p.getDescription());
   }

   /**
    * Vérifie le bon fonctionnement des méthodes setId et getId.
    */
   @Test
   public void testSetEtGetId() {
      projet.setId("X1");
      assertEquals("X1", projet.getId());
   }

   /**
    * Vérifie le bon fonctionnement des méthodes setNom et getNom.
    */
   @Test
   public void testSetEtGetNom() {
      projet.setNom("Projet Test");
      assertEquals("Projet Test", projet.getNom());
   }

   /**
    * Vérifie le bon fonctionnement des méthodes setDescription et getDescription.
    */
   @Test
   public void testSetEtGetDescription() {
      projet.setDescription("Une description claire");
      assertEquals("Une description claire", projet.getDescription());
   }

}
