package ca.uqam.sprindo;

import ca.uqam.sprindo.Modele.Sprint;
import ca.uqam.sprindo.Modele.impl.SprintImpl;
import org.junit.Before;
import org.junit.Test;

import java.util.*;

import static org.junit.Assert.*;

/**
 * Tests unitaires pour la classe SprintImpl.
 * Vérifie l'ajout, la récupération et la protection des sprints par projet.
 */
public class SprintImplTest {

   private SprintImpl sprintImpl;
   private Map<String, List<Sprint>> sprintsParProjet;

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
}
