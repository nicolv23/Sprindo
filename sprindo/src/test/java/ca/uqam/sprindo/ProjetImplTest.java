package ca.uqam.sprindo;

import ca.uqam.sprindo.controleur.SprindoControllerImpl;
import ca.uqam.sprindo.modele.Projet;
import ca.uqam.sprindo.modele.Sprint;
import ca.uqam.sprindo.modele.Tache;
import ca.uqam.sprindo.modele.Utilisateur;
import ca.uqam.sprindo.modele.impl.ProjetImpl;
import ca.uqam.sprindo.modele.impl.SprintImpl;
import ca.uqam.sprindo.modele.impl.TacheImpl;
import ca.uqam.sprindo.modele.impl.UtilisateurImpl;
import ca.uqam.sprindo.vue.SprindoVue;
import org.junit.Before;
import org.junit.Test;

import java.util.*;

import static org.junit.Assert.*;

/**
 * Tests unitaires complets pour ProjetImpl et SprindoControllerImpl.
 */
public class ProjetImplTest {

   private ProjetImpl projetImpl;
   private SprindoControllerImpl controller;
   private List<Projet> projetsAffiches;

   /**
    * Vue factice permettant de capturer les projets affichés par le contrôleur.
    */
   private class VueMock implements SprindoVue {
      @Override
      public void afficherMenu() {

      }

      @Override
      public void afficherProjet(Projet p) {
         projetsAffiches.add(p);
      }

      @Override
      public void afficherProjets(List<Projet> projets) {
         projetsAffiches.addAll(projets);
      }

      @Override
      public void afficherStatistiques(Projet projet, int nbSprints, int totalTaches,
                                       Map<String, Integer> parStatut) {

      }

      @Override
      public void afficherSprint(Sprint sprint) {

      }

      @Override
      public void afficherSprints(List<Sprint> sprints) {

      }

      @Override
      public void afficherTache(Tache tache) {

      }

      @Override
      public void afficherTaches(List<Tache> taches) {

      }

      @Override
      public void afficherUtilisateur(Utilisateur utilisateur) {

      }

      @Override
      public void afficherStatistiquesGlobales(int totalProjets, int totalSprints, int totalTaches,
                                               int totalUtilisateurs) {

      }

      @Override
      public void afficherStatistiquesSprint(Sprint sprint, int nbTaches, int nbDeveloppeurs,
                                             Map<String, Integer> parStatut) {

      }
   }

   /**
    * Initialise les instances nécessaires aux tests : ProjetImpl, SprintImpl,
    * TacheImpl, UtilisateurImpl et un contrôleur utilisant une vue fictive.
    */
   @Before
   public void setUp() {
      projetImpl = new ProjetImpl();
      projetsAffiches = new ArrayList<>();
      SprindoVue vue = new VueMock();
      SprintImpl sprintImpl = new SprintImpl(new HashMap<>(), projetImpl);
      TacheImpl tacheImpl = new TacheImpl(projetImpl, sprintImpl);
      UtilisateurImpl utilisateurImpl = new UtilisateurImpl();
      controller = new SprindoControllerImpl(vue, projetImpl, sprintImpl, tacheImpl, utilisateurImpl);
   }

   // Tests ProjetImpl

   /**
    * Vérifie qu'un projet valide peut être ajouté correctement.
    */
   @Test
   public void testAjouterProjetValide() {
      Projet projet = new Projet("1", "Projet A", "Desc A");
      projetImpl.ajouterProjet(projet);
      List<Projet> projets = projetImpl.getProjets();
      assertEquals(1, projets.size());
      assertTrue(projets.contains(projet));
   }

   /**
    * Vérifie que l'ajout d'un projet null génère une exception.
    */
   @Test(expected = IllegalArgumentException.class)
   public void testAjouterProjetNullDoitLeverException() {
      projetImpl.ajouterProjet(null);
   }

   @Test(expected = IllegalArgumentException.class)
   public void testAjouterProjetIdNullDoitLeverException() {
      projetImpl.ajouterProjet(new Projet(null, "Nom", "Desc"));
   }

   /**
    * Vérifie que l'ajout d'un projet avec un ID null génère une exception.
    */
   @Test(expected = IllegalArgumentException.class)
   public void testAjouterProjetIdVideDoitLeverException() {
      projetImpl.ajouterProjet(new Projet("  ", "Nom", "Desc"));
   }

   /**
    * Vérifie que l'ajout d'un projet avec un ID vide génère une exception.
    */
   @Test(expected = IllegalArgumentException.class)
   public void testAjouterProjetDoublonExactDoitLeverException() {
      projetImpl.ajouterProjet(new Projet("A", "Nom1", "Desc1"));
      projetImpl.ajouterProjet(new Projet("A", "Nom2", "Desc2"));
   }

   /**
    * Vérifie qu'un doublon exact d'ID provoque une exception.
    */
   @Test(expected = IllegalArgumentException.class)
   public void testAjouterProjetDoublonInsensibleCasseDoitLeverException() {
      projetImpl.ajouterProjet(new Projet("ABC", "Nom1", "Desc1"));
      projetImpl.ajouterProjet(new Projet("abc", "Nom2", "Desc2"));
   }

   /**
    * Vérifie la récupération correcte d'un projet existant.
    */
   @Test
   public void testGetProjet() {
      Projet p = new Projet("P1", "Nom", "Desc");
      projetImpl.ajouterProjet(p);
      assertEquals(p, projetImpl.getProjet("P1"));
      assertEquals(p, projetImpl.getProjet("p1"));
      assertNull(projetImpl.getProjet("ZZZ"));
      assertNull(projetImpl.getProjet(null));
      assertNull(projetImpl.getProjet(""));
   }

   /**
    * Vérifie que la liste de projets retournée est une copie indépendante.
    */
   @Test
   public void testGetProjetsCopieIndependante() {
      Projet p1 = new Projet("1", "Nom1", "Desc1");
      projetImpl.ajouterProjet(p1);
      List<Projet> copie = projetImpl.getProjets();
      copie.clear();
      assertEquals(1, projetImpl.getProjets().size());
      assertTrue(projetImpl.getProjets().contains(p1));
   }

   /**
    * Vérifie que la récupération de projets fonctionne sur un ProjetImpl vide.
    */
   @Test
   public void testGetProjetsVide() {
      List<Projet> projets = projetImpl.getProjets();
      assertNotNull(projets);
      assertTrue(projets.isEmpty());
   }

   /**
    * Vérifie que plusieurs projets peuvent être ajoutés correctement.
    */
   @Test
   public void testAjouterMultiplesProjets() {
      for (int i = 1; i <= 5; i++) {
         projetImpl.ajouterProjet(new Projet(String.valueOf(i), "Nom" + i, "Desc" + i));
      }
      assertEquals(5, projetImpl.getProjets().size());
      assertNotNull(projetImpl.getProjet("3"));
   }

   // Tests SprindoControllerImpl

   /**
    * Vérifie que le contrôleur ajoute un projet et déclenche l'affichage via la vue.
    */
   @Test
   public void testControllerAjouterProjetEtAffichage() {
      controller.ajouterProjet("P1", "Nom Projet", "Description");
      assertEquals(1, projetImpl.getProjets().size());
      assertEquals(1, projetsAffiches.size());
      assertEquals("P1", projetsAffiches.get(0).getId());
   }

   /**
    * Vérifie qu'une exception est levée lorsque l'ID d'un projet est null.
    */
   @Test(expected = IllegalArgumentException.class)
   public void testControllerAjouterProjetAvecIdNull() {
      controller.ajouterProjet(null, "Nom", "Desc");
   }

   /**
    * Vérifie qu'une exception est levée lorsque l'ID d'un projet est vide.
    */
   @Test(expected = IllegalArgumentException.class)
   public void testControllerAjouterProjetAvecIdVide() {
      controller.ajouterProjet("  ", "Nom", "Desc");
   }

   /**
    * Vérifie que le contrôleur affiche correctement un projet existant.
    */
   @Test
   public void testControllerAfficherProjetExistant() {
      Projet p = new Projet("P2", "Nom", "Desc");
      projetImpl.ajouterProjet(p);
      controller.afficherProjet("P2");
      assertEquals(1, projetsAffiches.size());
      assertEquals("P2", projetsAffiches.get(0).getId());
   }

   /**
    * Vérifie que l'affichage d'un projet inexistant transmet null à la vue.
    */
   @Test
   public void testControllerAfficherProjetInexistant() {
      controller.afficherProjet("Inconnu");
      assertEquals(1, projetsAffiches.size());
      assertNull(projetsAffiches.get(0));
   }

   /**
    * Vérifie que le contrôleur affiche correctement plusieurs projets.
    */
   @Test
   public void testControllerAfficherProjetsMultiples() {
      for (int i = 1; i <= 3; i++) {
         controller.ajouterProjet("P" + i, "Nom" + i, "Desc" + i);
      }
      projetsAffiches.clear();
      controller.afficherProjets();
      assertEquals(3, projetsAffiches.size());
   }
}
