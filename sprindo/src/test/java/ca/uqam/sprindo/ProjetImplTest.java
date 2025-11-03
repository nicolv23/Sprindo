package ca.uqam.sprindo;

import ca.uqam.sprindo.modele.Projet;
import ca.uqam.sprindo.modele.impl.ProjetImpl;
import org.junit.Before;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

/**
 * Tests unitaires améliorés pour ProjetImpl pour une couverture maximale.
 */
public class ProjetImplTest {

   private ProjetImpl projetImpl;

   @Before
   public void setUp() {
      projetImpl = new ProjetImpl();
   }

   @Test
   public void testAjouterProjetValide() {
      Projet projet = new Projet("1", "Projet A", "Desc A");
      projetImpl.ajouterProjet(projet);
      List<Projet> projets = projetImpl.getProjets();
      assertEquals(1, projets.size());
      assertTrue(projets.contains(projet));
   }

   @Test(expected = IllegalArgumentException.class)
   public void testAjouterProjetNullDoitLeverException() {
      projetImpl.ajouterProjet(null);
   }

   @Test(expected = IllegalArgumentException.class)
   public void testAjouterProjetIdNullDoitLeverException() {
      projetImpl.ajouterProjet(new Projet(null, "Nom", "Desc"));
   }

   @Test(expected = IllegalArgumentException.class)
   public void testAjouterProjetIdVideDoitLeverException() {
      projetImpl.ajouterProjet(new Projet("  ", "Nom", "Desc"));
   }

   @Test(expected = IllegalArgumentException.class)
   public void testAjouterProjetDoublonExactDoitLeverException() {
      projetImpl.ajouterProjet(new Projet("A", "Nom1", "Desc1"));
      projetImpl.ajouterProjet(new Projet("A", "Nom2", "Desc2"));
   }

   @Test(expected = IllegalArgumentException.class)
   public void testAjouterProjetDoublonInsensibleCasseDoitLeverException() {
      projetImpl.ajouterProjet(new Projet("ABC", "Nom1", "Desc1"));
      projetImpl.ajouterProjet(new Projet("abc", "Nom2", "Desc2"));
   }

   @Test
   public void testGetProjet() {
      Projet p = new Projet("P1", "Nom", "Desc");
      projetImpl.ajouterProjet(p);
      assertEquals(p, projetImpl.getProjet("P1"));
      assertEquals(p, projetImpl.getProjet("p1")); // insensible à la casse
      assertNull(projetImpl.getProjet("ZZZ"));
      assertNull(projetImpl.getProjet(null));
      assertNull(projetImpl.getProjet(""));
   }

   @Test
   public void testGetProjetsCopieIndependante() {
      Projet p1 = new Projet("1", "Nom1", "Desc1");
      projetImpl.ajouterProjet(p1);
      List<Projet> copie = projetImpl.getProjets();
      copie.clear(); // ne doit pas affecter la liste originale
      assertEquals(1, projetImpl.getProjets().size());
      assertTrue(projetImpl.getProjets().contains(p1));
   }

   @Test
   public void testGetProjetsVide() {
      List<Projet> projets = projetImpl.getProjets();
      assertNotNull(projets);
      assertTrue(projets.isEmpty());
   }

   @Test
   public void testAjouterMultiplesProjets() {
      for (int i = 1; i <= 5; i++) {
         projetImpl.ajouterProjet(new Projet(String.valueOf(i), "Nom" + i, "Desc" + i));
      }
      assertEquals(5, projetImpl.getProjets().size());
      assertNotNull(projetImpl.getProjet("3"));
   }
}
