package ca.uqam.sprindo;

import ca.uqam.sprindo.modele.Projet;
import ca.uqam.sprindo.modele.impl.ProjetImpl;
import java.util.List;
import org.junit.Before;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

/**
 * Tests unitaires améliorés pour ProjetImpl afin d'assurer une couverture maximale du code.
 */
public class ProjetImplTest {

   private ProjetImpl projetImpl;

   @Before
   public void setUp() {
      projetImpl = new ProjetImpl();
   }

   // --- TESTS AJOUT DE PROJETS ---

   @Test
   public void testAjouterProjetValide() {
      Projet projet = new Projet("1", "Projet A", "Description A");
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
   public void testAjouterProjetIdentifiantNullDoitLeverException() {
      Projet projet = new Projet(null, "Nom", "Desc");
      projetImpl.ajouterProjet(projet);
   }

   @Test(expected = IllegalArgumentException.class)
   public void testAjouterProjetIdentifiantVideDoitLeverException() {
      Projet projet = new Projet("   ", "Nom", "Desc");
      projetImpl.ajouterProjet(projet);
   }

   @Test(expected = IllegalArgumentException.class)
   public void testAjouterProjetDoublonExactDoitLeverException() {
      Projet projet1 = new Projet("A1", "Nom", "Desc");
      Projet projet2 = new Projet("A1", "Nom2", "Desc2");

      projetImpl.ajouterProjet(projet1);
      projetImpl.ajouterProjet(projet2);
   }

   @Test(expected = IllegalArgumentException.class)
   public void testAjouterProjetDoublonInsensibleCasseDoitLeverException() {
      Projet projet1 = new Projet("ABC", "Nom", "Desc");
      Projet projet2 = new Projet("abc", "Nom2", "Desc2");

      projetImpl.ajouterProjet(projet1);
      projetImpl.ajouterProjet(projet2);
   }

   // --- TESTS GETPROJET ---

   @Test
   public void testGetProjetRetourneBonProjet() {
      Projet projet = new Projet("P1", "Nom", "Desc");
      projetImpl.ajouterProjet(projet);

      Projet resultat = projetImpl.getProjet("P1");
      assertNotNull(resultat);
      assertEquals("P1", resultat.getId());
   }

   @Test
   public void testGetProjetInsensibleCasse() {
      Projet projet = new Projet("ProjetX", "Nom", "Desc");
      projetImpl.ajouterProjet(projet);

      Projet resultat = projetImpl.getProjet("projetx");
      assertNotNull(resultat);
      assertEquals("ProjetX", resultat.getId());
   }

   @Test
   public void testGetProjetAvecIdInexistantRetourneNull() {
      Projet resultat = projetImpl.getProjet("ZZZ");
      assertNull(resultat);
   }

   @Test
   public void testGetProjetAvecIdNullRetourneNull() {
      Projet resultat = projetImpl.getProjet(null);
      assertNull(resultat);
   }

   @Test
   public void testGetProjetAvecIdVideRetourneNull() {
      Projet resultat = projetImpl.getProjet("");
      assertNull(resultat);
   }

   // --- TESTS GETPROJETS ---

   @Test
   public void testGetProjetsRetourneCopieIndependante() {
      Projet p1 = new Projet("1", "Nom1", "Desc1");
      projetImpl.ajouterProjet(p1);

      List<Projet> copie = projetImpl.getProjets();
      copie.clear(); // on vide la copie

      assertEquals(1, projetImpl.getProjets().size());
      assertTrue(projetImpl.getProjets().contains(p1));
   }

   @Test
   public void testGetProjetsVideRetourneListeVideNonNull() {
      List<Projet> projets = projetImpl.getProjets();
      assertNotNull(projets);
      assertTrue(projets.isEmpty());
   }

   @Test
   public void testGetProjetsContientTousLesProjetsAjoutes() {
      Projet p1 = new Projet("1", "Nom1", "Desc1");
      Projet p2 = new Projet("2", "Nom2", "Desc2");

      projetImpl.ajouterProjet(p1);
      projetImpl.ajouterProjet(p2);

      List<Projet> projets = projetImpl.getProjets();
      assertEquals(2, projets.size());
      assertTrue(projets.contains(p1));
      assertTrue(projets.contains(p2));
   }

   // --- TESTS DIVERS SUPPLÉMENTAIRES POUR COUVERTURE MAXIMALE ---

   @Test
   public void testAjoutEtRecuperationMultiplesProjets() {
      for (int i = 1; i <= 5; i++) {
         projetImpl.ajouterProjet(new Projet(String.valueOf(i), "Nom" + i, "Desc" + i));
      }

      assertEquals(5, projetImpl.getProjets().size());
      assertNotNull(projetImpl.getProjet("3"));
   }

}
