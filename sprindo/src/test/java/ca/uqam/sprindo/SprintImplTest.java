package ca.uqam.sprindo;

import ca.uqam.sprindo.modele.Projet;
import ca.uqam.sprindo.modele.Sprint;
import ca.uqam.sprindo.modele.impl.ProjetImpl;
import ca.uqam.sprindo.modele.impl.SprintImpl;
import org.junit.Before;
import org.junit.Test;

import java.util.*;

import static org.junit.Assert.*;

/**
 * Tests unitaires pour la classe {@link SprintImpl}.
 * Vérifie l'ajout de sprints, la récupération et
 * la protection des structures internes.
 */
public class SprintImplTest {

   private SprintImpl sprintImpl;
   private Map<String, List<Sprint>> sprintsParProjet;

    /**
    * Initialise une instance de SprintImpl avant chaque test.
    */
   @Before
   public void setUp() {
      sprintsParProjet = new HashMap<>();
      sprintImpl = new SprintImpl(sprintsParProjet);
   }

   /**
    * Vérifie qu’un sprint valide peut être ajouté à un projet.
    */
   @Test
   public void testAjouterSprint() {
      Sprint sprint = new Sprint("s1", 1, "Objectif", null, null);
      sprintImpl.ajouterSprint("p1", sprint);

      List<Sprint> sprints = sprintImpl.getSprintsParProjet("p1");
      assertEquals(1, sprints.size());
      assertEquals("s1", sprints.get(0).getId());
   }

   /**
    * Vérifie qu’une exception est levée si le projetId est null.
    */
   @Test(expected = IllegalArgumentException.class)
   public void testAjouterSprintProjetIdNull() {
      Sprint sprint = new Sprint("s1", 1, "Objectif", null, null);
      sprintImpl.ajouterSprint(null, sprint);
   }

   /**
    * Vérifie qu’une exception est levée si le sprint est null.
    */
   @Test(expected = IllegalArgumentException.class)
   public void testAjouterSprintNull() {
      sprintImpl.ajouterSprint("p1", null);
   }

   /**
    * Vérifie qu’une exception est levée si l’identifiant du sprint est vide.
    */
   @Test(expected = IllegalArgumentException.class)
   public void testAjouterSprintIdVide() {
      Sprint sprint = new Sprint("", 1, "Objectif", null, null);
      sprintImpl.ajouterSprint("p1", sprint);
   }

   /**
    * Vérifie qu’un doublon de sprintId dans le même projet est interdit.
    */
   @Test(expected = IllegalArgumentException.class)
   public void testAjouterSprintDoublon() {
      Sprint sprint1 = new Sprint("s1", 1, "Objectif", null, null);
      Sprint sprint2 = new Sprint("s1", 2, "Autre objectif", null, null);

      sprintImpl.ajouterSprint("p1", sprint1);
      sprintImpl.ajouterSprint("p1", sprint2); // doit échouer
   }

   /**
    * Vérifie que getSprint retourne le bon sprint selon projetId et sprintId.
    */
   @Test
   public void testGetSprint() {
      Sprint sprint = new Sprint("s1", 1, "Objectif", null, null);
      sprintImpl.ajouterSprint("p1", sprint);

      Sprint result = sprintImpl.getSprint("p1", "s1");
      assertNotNull(result);
      assertEquals("s1", result.getId());
   }

   /**
    * Vérifie que getSprint retourne null si le sprint spécifié n'existe pas
    */
   @Test
   public void testGetSprintInexistant() {
      Sprint resultat = sprintImpl.getSprint("p1", "s999");
      assertNull(resultat);
   }

   /**
    * Permet de vérifier si la méthode getSprint retourne null si le projetId est null
    */
   @Test
   public void testGetSprintProjetIdNull() {
      Sprint resultat = sprintImpl.getSprint(null, "s1");
      assertNull(resultat);
   }

   /**
    * Vérifie que getSprint retourne null si le sprintId est null.
    */
   @Test
   public void testGetSprintIdNull() {
      Sprint resultat = sprintImpl.getSprint("p1", null);
      assertNull(resultat);
   }

   /**
    * Vérifie que la récupération des sprints d’un projet vide retourne une liste vide.
    */
   @Test
   public void testGetSprintsParProjetVide() {
      List<Sprint> sprints = sprintImpl.getSprintsParProjet("p1");
      assertNotNull(sprints);
      assertTrue(sprints.isEmpty());
   }

   /**
    * Vérifie que getSprintsParProjet retourne une copie indépendante de la liste interne.
    */
   @Test
   public void testGetSprintsParProjetCopieIndependante() {
      Sprint sprint = new Sprint("s1", 1, "Objectif", null, null);
      sprintImpl.ajouterSprint("p1", sprint);

      List<Sprint> copie = sprintImpl.getSprintsParProjet("p1");
      copie.clear(); // tentative de modification externe

      List<Sprint> originale = sprintImpl.getSprintsParProjet("p1");
      assertEquals(1, originale.size());
      assertEquals("s1", originale.get(0).getId());
   }

   /**
    * Vérifie que l'ajout échoue si le projet n'existe pas et que ProjetImpl est fourni.
    */
   @Test(expected = IllegalArgumentException.class)
   public void testAjouterSprintProjetInexistantAvecValidation() {
      Sprint sprint = new Sprint("s1", 1, "Objectif", null, null);
      SprintImpl sprintImplAvecValidation = new SprintImpl(sprintsParProjet, new ProjetImpl());

      sprintImplAvecValidation.ajouterSprint("pInexistant", sprint);
   }

   /**
    * Vérifie que l'ajout fonctionne si le projet existe dans ProjetImpl.
    */
   @Test
   public void testAjouterSprintProjetExistantAvecValidation() {
      ProjetImpl projetImpl = new ProjetImpl();
      projetImpl.ajouterProjet(new Projet("p1", "Nom", "Desc"));

      SprintImpl sprintImplAvecValidation = new SprintImpl(sprintsParProjet, projetImpl);
      Sprint sprint = new Sprint("s1", 1, "Objectif", null, null);

      sprintImplAvecValidation.ajouterSprint("p1", sprint);
      List<Sprint> sprints = sprintImplAvecValidation.getSprintsParProjet("p1");

      assertEquals(1, sprints.size());
      assertEquals("s1", sprints.get(0).getId());
   }
}
