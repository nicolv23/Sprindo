package ca.uqam.sprindo;

import ca.uqam.sprindo.Modele.Projet;
import ca.uqam.sprindo.Modele.impl.ProjetImpl;
import java.util.List;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Classe permettant de pouvoir gérer les tests de gestion de projets.
 * Vérifie le bon fonctionnement des méthodes d’ajout, de recherche et de validation des projets.
 */
public class ProjetImplTest {

  private ProjetImpl projetImpl;

   /**
    * Initialise une instance de ProjetImpl avant chaque test.
    */
  @Before
  public void setUp() {
    projetImpl = new ProjetImpl();
  }

   /**
    * Vérifie qu’un projet valide peut être ajouté à la liste.
    * Le projet doit ensuite être présent dans la liste retournée
    */
  @Test
  public void testAjouterProjet() {
    Projet projet = new Projet("1", "Projet A", "Description A");

    projetImpl.ajouterProjet(projet);

    assertEquals(1, projetImpl.getProjets().size());
    assertTrue(projetImpl.getProjets().contains(projet));
  }

   /**
    * Vérifie qu’une exception est levée lorsqu’on tente d’ajouter un projet null.
    */
  @Test
  public void testAjouterProjetNull() {
    try {
      projetImpl.ajouterProjet(null);
      fail("Une exception devrait être lancée");
    } catch (IllegalArgumentException e) {
      // Test réussi si l'exception est lancée
    }
  }

   /**
    * Permet de vérifier si l'exception est lancée si le id du projet est vide.
    */
  @Test
  public void testAjouterProjetIdentifiantVide() {
    Projet projet = new Projet("", "Projet B", "Description B");
    try {
      projetImpl.ajouterProjet(projet);
      fail("Une exception devrait être lancée");
    } catch (IllegalArgumentException e) {
      // Test réussi si l'exception est lancée
    }
  }

   /**
    * Vérifie qu’une exception est levée si l’identifiant du projet est null.
    */
  @Test
  public void testAjouterProjetIdentifiantNull() {
    Projet projet = new Projet(null, "Projet C", "Description C");
    try {
      projetImpl.ajouterProjet(projet);
      fail("Une exception devrait être lancée");
    } catch (IllegalArgumentException e) {
      // Test réussi si l'exception est lancée
    }
  }

   /**
    * Vérifie qu’une exception est levée lorsqu’on tente d’ajouter un projet avec
    * un identifiant déjà existant.
    */
  @Test
  public void testAjouterProjetDoublon() {
    Projet projet1 = new Projet("1", "Projet A", "Description A");
    Projet projet2 = new Projet("1", "Projet B", "Description B");

    projetImpl.ajouterProjet(projet1);

    // Vérifie qu'une exception est lancée si un projet avec le même identifiant est ajouté
    try {
      projetImpl.ajouterProjet(projet2);
      fail("Une exception devrait être lancée");
    } catch (IllegalArgumentException e) {
      // Test réussi si l'exception est lancée
    }
  }

   /**
    * Vérifie que la méthode getProjet retourne correctement
    * un projet existant selon son identifiant.
    */
  @Test
  public void testGetProjet() {
    Projet projet = new Projet("1", "Projet A", "Description A");
    projetImpl.ajouterProjet(projet);

    Projet projetRetourne = projetImpl.getProjet("1");
    assertNotNull(projetRetourne);
    assertEquals(projet.getId(), projetRetourne.getId());
  }

   /**
    * Vérifie que la méthode getProjet retourne null
    * si aucun projet ne correspond à l’identifiant fourni.
    */
  @Test
  public void testGetProjetInexistant() {
    Projet projetRetourne = projetImpl.getProjet("999");
    assertNull(projetRetourne);
  }

   /**
    * Vérifie que la méthode getProjets retourne une liste contenant tous les projets ajoutés.
    * Ce test s'assure que les projets sont bien stockés et accessibles via la méthode publique.
    */
  @Test
  public void testGetProjets() {
    Projet projet1 = new Projet("1", "Projet A", "Description A");
    Projet projet2 = new Projet("2", "Projet B", "Description B");

    projetImpl.ajouterProjet(projet1);
    projetImpl.ajouterProjet(projet2);

    assertEquals(2, projetImpl.getProjets().size());

    assertTrue(projetImpl.getProjets().contains(projet1));
    assertTrue(projetImpl.getProjets().contains(projet2));
  }

   /**
    * Vérifie que la liste retournée par getProjets est une copie indépendante de la liste interne.
    * Toute modification de la liste retournée ne doit pas affecter la liste originale.
    */
  @Test
  public void testGetProjetsListeIndependante() {
    Projet projet1 = new Projet("1", "Projet A", "Description A");
    projetImpl.ajouterProjet(projet1);

    List<Projet> projetsRetournes = projetImpl.getProjets();
    projetsRetournes.remove(0);  // Supprime le projet de la liste retournée

    assertEquals(1, projetImpl.getProjets().size());
    assertTrue(projetImpl.getProjets().contains(projet1));
  }

   /**
    * Vérifie qu'une exception est levée lorsqu'on tente d'ajouter un projet
    * avec un identifiant déjà existant, en ignorant la casse.
    */
   @Test
   public void testAjouterProjetIdentifiantInsensibleCasse() {
      Projet projet1 = new Projet("ABC", "Projet A", "Description A");
      Projet projet2 = new Projet("abc", "Projet B", "Description B");

      projetImpl.ajouterProjet(projet1);

      try {
         projetImpl.ajouterProjet(projet2);
         fail("Une exception devrait être lancée pour doublon insensible à la casse");
      } catch (IllegalArgumentException e) {
         assertEquals("Un projet avec cet identifiant existe déjà", e.getMessage());
      }
   }

   /**
    * Vérifie que la méthode getProjet est insensible à la casse lors de la recherche.
    * Le projet doit être retrouvé même si l'identifiant est fourni avec une casse différente.
    */
   @Test
   public void testGetProjetInsensibleCasse() {
      Projet projet = new Projet("ProjetX", "Nom X", "Desc X");
      projetImpl.ajouterProjet(projet);

      Projet projetRetourne = projetImpl.getProjet("projetx");
      assertNotNull(projetRetourne);
      assertEquals("ProjetX", projetRetourne.getId());
   }

   /**
    * Vérifie que la méthode getProjet retourne null si l'identifiant fourni est null.
    * Cela permet de s'assurer que la méthode gère correctement les entrées nulles.
    */
   @Test
   public void testGetProjetAvecIdNull() {
      Projet projetRetourne = projetImpl.getProjet(null);
      assertNull(projetRetourne);
   }

   /**
    * Vérifie que la liste retournée par getProjets ne permet pas de modifier la liste interne.
    * Toute tentative de modification externe doit être sans effet sur l'état interne de ProjetImpl.
    */
   @Test
   public void testGetProjetsModificationExterneNeModifiePasInterne() {
      Projet projet = new Projet("1", "Projet A", "Description A");
      projetImpl.ajouterProjet(projet);

      List<Projet> copie = projetImpl.getProjets();
      copie.clear();

      assertEquals(1, projetImpl.getProjets().size());
   }
}
