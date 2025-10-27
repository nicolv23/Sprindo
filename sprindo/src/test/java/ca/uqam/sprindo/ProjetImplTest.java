package java.ca.uqam.sprindo;

import main.java.ca.uqam.sprindo.Modele.Projet;
import main.java.ca.uqam.sprindo.Modele.impl.ProjetImpl;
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
}
