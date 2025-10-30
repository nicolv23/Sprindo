package ca.uqam.sprindo;

import ca.uqam.sprindo.Modele.Projet;
import ca.uqam.sprindo.Modele.impl.ProjetImpl;
import java.util.List;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class ProjetImplTest {

  private ProjetImpl projetImpl;

  // Initialisation des objets avant chaque test
  @Before
  public void setUp() {
    projetImpl = new ProjetImpl();
  }

  @Test
  public void testAjouterProjet() {
    Projet projet = new Projet("1", "Projet A", "Description A");

    // Vérifie qu'on peut ajouter un projet
    projetImpl.ajouterProjet(projet);

    // Vérifie que le projet est bien ajouté
    assertEquals(1, projetImpl.getProjets().size());
    assertTrue(projetImpl.getProjets().contains(projet));
  }

  @Test
  public void testAjouterProjetNull() {
    // Vérifie qu'une exception est lancée si le projet est null
    try {
      projetImpl.ajouterProjet(null);
      fail("Une exception devrait être lancée");
    } catch (IllegalArgumentException e) {
      // Test réussi si l'exception est lancée
    }
  }

  @Test
  public void testAjouterProjetIdentifiantVide() {
    // Vérifie qu'une exception est lancée si l'identifiant du projet est vide
    Projet projet = new Projet("", "Projet B", "Description B");
    try {
      projetImpl.ajouterProjet(projet);
      fail("Une exception devrait être lancée");
    } catch (IllegalArgumentException e) {
      // Test réussi si l'exception est lancée
    }
  }

  @Test
  public void testAjouterProjetIdentifiantNull() {
    // Vérifie qu'une exception est lancée si l'identifiant du projet est null
    Projet projet = new Projet(null, "Projet C", "Description C");
    try {
      projetImpl.ajouterProjet(projet);
      fail("Une exception devrait être lancée");
    } catch (IllegalArgumentException e) {
      // Test réussi si l'exception est lancée
    }
  }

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

  @Test
  public void testGetProjet() {
    Projet projet = new Projet("1", "Projet A", "Description A");
    projetImpl.ajouterProjet(projet);

    // Vérifie que le projet peut être récupéré correctement
    Projet projetRetourne = projetImpl.getProjet("1");
    assertNotNull(projetRetourne);
    assertEquals(projet.getId(), projetRetourne.getId());
  }

  @Test
  public void testGetProjetInexistant() {
    // Vérifie qu'aucun projet n'est trouvé avec un id inexistant
    Projet projetRetourne = projetImpl.getProjet("999");
    assertNull(projetRetourne);
  }

  @Test
  public void testGetProjets() {
    // Vérifie que la méthode getProjets retourne bien une copie des projets
    Projet projet1 = new Projet("1", "Projet A", "Description A");
    Projet projet2 = new Projet("2", "Projet B", "Description B");

    projetImpl.ajouterProjet(projet1);
    projetImpl.ajouterProjet(projet2);

    // Vérifie que la taille de la liste retournée est correcte
    assertEquals(2, projetImpl.getProjets().size());

    // Vérifie que les projets sont bien présents dans la liste retournée
    assertTrue(projetImpl.getProjets().contains(projet1));
    assertTrue(projetImpl.getProjets().contains(projet2));
  }

  @Test
  public void testGetProjetsListeIndependante() {
    // Vérifie que la méthode getProjets retourne une nouvelle liste indépendante de l'originale
    Projet projet1 = new Projet("1", "Projet A", "Description A");
    projetImpl.ajouterProjet(projet1);

    // Récupère la liste des projets
    List<Projet> projetsRetournes = projetImpl.getProjets();
    projetsRetournes.remove(0);  // Supprime le projet de la liste retournée

    // Vérifie que le projet original est toujours dans la liste interne de ProjetImpl
    assertEquals(1, projetImpl.getProjets().size());
    assertTrue(projetImpl.getProjets().contains(projet1));
  }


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

   @Test
   public void testGetProjetInsensibleCasse() {
      Projet projet = new Projet("ProjetX", "Nom X", "Desc X");
      projetImpl.ajouterProjet(projet);

      Projet projetRetourne = projetImpl.getProjet("projetx");
      assertNotNull(projetRetourne);
      assertEquals("ProjetX", projetRetourne.getId());
   }

   @Test
   public void testGetProjetAvecIdNull() {
      Projet projetRetourne = projetImpl.getProjet(null);
      assertNull(projetRetourne);
   }

   @Test
   public void testGetProjetsModificationExterneNeModifiePasInterne() {
      Projet projet = new Projet("1", "Projet A", "Description A");
      projetImpl.ajouterProjet(projet);

      List<Projet> copie = projetImpl.getProjets();
      copie.clear(); // tentative de suppression externe

      // La liste interne ne doit pas être affectée
      assertEquals(1, projetImpl.getProjets().size());
   }
}
