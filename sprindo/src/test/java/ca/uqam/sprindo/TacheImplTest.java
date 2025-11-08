package ca.uqam.sprindo;

import ca.uqam.sprindo.controleur.SprindoControllerImpl;
import ca.uqam.sprindo.modele.*;
import ca.uqam.sprindo.modele.impl.*;
import ca.uqam.sprindo.vue.SprindoVue;
import org.junit.Before;
import org.junit.Test;

import java.time.LocalDate;
import java.util.*;

import static org.junit.Assert.*;

public class TacheImplTest {

   private TacheImpl tacheImpl;
   private ProjetImpl projetImpl;
   private SprintImpl sprintImpl;
   private SprindoControllerImpl controller;
   private UtilisateurImpl utilisateurImpl;

   private List<Tache> tachesAffichees;
   private List<Tache> tachesAfficheesIndividuellement;

   private class VueMock implements SprindoVue {
      @Override
      public void afficherTache(Tache tache) {
         tachesAfficheesIndividuellement.add(tache);
      }

      @Override
      public void afficherTaches(List<Tache> taches) {
         tachesAffichees.addAll(taches);
      }

      @Override
      public void afficherProjet(Projet p) {
      }

      @Override
      public void afficherProjets(List<Projet> projets) {
      }

      @Override
      public void afficherMenu() {
      }

      @Override
      public void afficherSprint(Sprint sprint) {
      }

      @Override
      public void afficherSprints(List<Sprint> sprints) {
      }

      @Override
      public void afficherUtilisateur(Utilisateur utilisateur) {
      }

      @Override
      public void afficherStatistiques(Projet projet, int nbSprints, int totalTaches,
                                       Map<String, Integer> parStatut) {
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

   @Before
   public void setUp() {
      projetImpl = new ProjetImpl();
      sprintImpl = new SprintImpl(new HashMap<>(), projetImpl);
      tacheImpl = new TacheImpl(projetImpl, sprintImpl);
      utilisateurImpl = new UtilisateurImpl();
      tachesAffichees = new ArrayList<>();
      tachesAfficheesIndividuellement = new ArrayList<>();
      controller = new SprindoControllerImpl(new VueMock(), projetImpl, sprintImpl, tacheImpl,
          utilisateurImpl);

      Projet projet = new Projet("P1", "Projet Test", "Description");
      Sprint sprint =
          new Sprint("S1", 1, "Sprint Test", LocalDate.now(), LocalDate.now().plusDays(14));
      projetImpl.ajouterProjet(projet);
      sprintImpl.ajouterSprint("P1", sprint);
   }

   private Tache creerTache(String id, String titre) {
      return new Tache(id, titre, "Description", "À faire", null);
   }

   // Tests TacheImpl

   @Test(expected = NullPointerException.class)
   public void testAjouterTache_NullTache() {
      tacheImpl.ajouterTache("P1", "S1", null);
   }

   @Test(expected = IllegalArgumentException.class)
   public void testAjouterTache_TacheSansId() {
      Tache t = new Tache(null, "Tâche sans ID", "desc", "À faire", null);
      tacheImpl.ajouterTache("P1", "S1", t);
   }

   @Test(expected = IllegalArgumentException.class)
   public void testAjouterTache_ProjetInexistant() {
      Tache t = creerTache("T1", "Tâche");
      tacheImpl.ajouterTache("Invalide", "S1", t);
   }

   @Test(expected = IllegalArgumentException.class)
   public void testAjouterTache_SprintInexistant() {
      Tache t = creerTache("T1", "Tâche");
      tacheImpl.ajouterTache("P1", "Invalide", t);
   }

   @Test(expected = IllegalArgumentException.class)
   public void testAjouterTache_Doublon() {
      Tache t1 = creerTache("T1", "Tâche 1");
      Tache t2 = creerTache("T1", "Tâche 2");
      tacheImpl.ajouterTache("P1", "S1", t1);
      tacheImpl.ajouterTache("P1", "S1", t2);
   }

   @Test
   public void testGetTache_Inexistante() {
      assertNull(tacheImpl.getTache("P1", "S1", "Invalide"));
   }

   @Test
   public void testGetTache_NullId() {
      assertNull(tacheImpl.getTache("P1", "S1", null));
   }

   @Test(expected = IllegalArgumentException.class)
   public void testAssignerTache_Inexistante() {
      tacheImpl.assignerTache("P1", "S1", "Invalide", "Alice");
   }

   @Test
   public void testAssignerTache_Valide() {
      Tache t = creerTache("T1", "Tâche assignée");
      tacheImpl.ajouterTache("P1", "S1", t);
      tacheImpl.assignerTache("P1", "S1", "T1", "Bob");
      assertEquals("Bob", tacheImpl.getTache("P1", "S1", "T1").getAssigneA());
   }

   @Test(expected = IllegalArgumentException.class)
   public void testChangerStatut_TacheInexistante() {
      tacheImpl.changerStatut("P1", "S1", "Invalide", "Terminé");
   }

   @Test
   public void testChangerStatut_Valide() {
      Tache t = creerTache("T1", "Tâche à terminer");
      tacheImpl.ajouterTache("P1", "S1", t);
      tacheImpl.changerStatut("P1", "S1", "T1", "Terminé");
      assertEquals("Terminé", tacheImpl.getTache("P1", "S1", "T1").getStatut());
   }

   @Test
   public void testSupprimerTache_TacheInexistante() {
      tacheImpl.supprimerTache("P1", "S1", "Invalide");
   }

   @Test
   public void testSupprimerTache_Valide() {
      Tache t = creerTache("T1", "À supprimer");
      tacheImpl.ajouterTache("P1", "S1", t);
      tacheImpl.supprimerTache("P1", "S1", "T1");
      assertNull(tacheImpl.getTache("P1", "S1", "T1"));
   }

   @Test
   public void testGetTachesParSprint_Vide() {
      assertTrue(tacheImpl.getTachesParSprint("P1", "S1").isEmpty());
   }

   @Test
   public void testGetTachesParSprint_CopieIndependante() {
      Tache t = creerTache("T1", "Copie test");
      tacheImpl.ajouterTache("P1", "S1", t);
      List<Tache> copie = tacheImpl.getTachesParSprint("P1", "S1");
      copie.clear();
      assertEquals(1, tacheImpl.getTachesParSprint("P1", "S1").size());
   }

   @Test
   public void testAjouterEtRecupererTache_Valide() {
      Tache t = creerTache("T1", "Tâche valide");
      tacheImpl.ajouterTache("P1", "S1", t);
      Tache result = tacheImpl.getTache("P1", "S1", "T1");
      assertNotNull(result);
      assertEquals("T1", result.getId());
   }

   // Tests SprindoControllerImpl (tâches)

   @Test
   public void testControllerAfficherTacheExistante() {
      controller.ajouterTache("P1", "S1", "T1", "Titre", "Desc", "À faire", "Alice");

      // Nettoyer la liste avant l'affichage
      tachesAfficheesIndividuellement.clear();

      controller.afficherTache("P1", "S1", "T1");

      assertEquals(1, tachesAfficheesIndividuellement.size());
      assertEquals("T1", tachesAfficheesIndividuellement.get(0).getId());
   }

   @Test
   public void testControllerAfficherTacheInexistante() {
      controller.afficherTache("P1", "S1", "Invalide");
      assertEquals(1, tachesAfficheesIndividuellement.size());
      assertNull(tachesAfficheesIndividuellement.get(0));
   }

   @Test
   public void testControllerAfficherTachesSprint() {
      controller.ajouterTache("P1", "S1", "T1", "A", "Desc", "À faire", "U1");
      controller.ajouterTache("P1", "S1", "T2", "B", "Desc", "En cours", "U2");

      controller.afficherTaches("P1", "S1");

      assertEquals(2, tachesAffichees.size());
      assertEquals("T1", tachesAffichees.get(0).getId());
      assertEquals("T2", tachesAffichees.get(1).getId());
   }

   @Test
   public void testControllerAssignerTache_UtilisateurExistant() {
      utilisateurImpl.ajouterUtilisateur(new Utilisateur("Charlie", "Developpeur"));
      controller.ajouterTache("P1", "S1", "T1", "Titre", "Desc", "À faire", null);

      tachesAfficheesIndividuellement.clear();
      controller.assignerTache("P1", "S1", "T1", "Charlie");

      Tache result = tacheImpl.getTache("P1", "S1", "T1");
      assertEquals("Charlie", result.getAssigneA());
      assertEquals(1, tachesAfficheesIndividuellement.size());
      assertEquals("T1", tachesAfficheesIndividuellement.get(0).getId());
   }

   @Test
   public void testControllerAssignerTache_UtilisateurInexistant_CreationAutomatique() {
      controller.ajouterTache("P1", "S1", "T1", "Titre", "Desc", "À faire", null);

      tachesAfficheesIndividuellement.clear();
      controller.assignerTache("P1", "S1", "T1", "NouvelUtilisateur");

      Tache result = tacheImpl.getTache("P1", "S1", "T1");
      assertEquals("NouvelUtilisateur", result.getAssigneA());
      assertNotNull(utilisateurImpl.getUtilisateur("NouvelUtilisateur"));
      assertEquals(1, tachesAfficheesIndividuellement.size());
   }

   @Test
   public void testControllerModifierStatutTache() {
      controller.ajouterTache("P1", "S1", "T1", "Titre", "Desc", "À faire", "Alice");

      tachesAfficheesIndividuellement.clear();
      controller.modifierStatutTache("P1", "S1", "T1", "Terminée");

      Tache result = tacheImpl.getTache("P1", "S1", "T1");
      assertEquals("Terminée", result.getStatut());
      assertEquals(1, tachesAfficheesIndividuellement.size());
      assertEquals("T1", tachesAfficheesIndividuellement.get(0).getId());
   }

   @Test
   public void testControllerSupprimerTacheEtAfficherListe() {
      controller.ajouterTache("P1", "S1", "T1", "Titre", "Desc", "À faire", "Alice");
      controller.ajouterTache("P1", "S1", "T2", "Titre", "Desc", "En cours", "Bob");

      tachesAffichees.clear();
      controller.supprimerTache("P1", "S1", "T1");

      assertNull(tacheImpl.getTache("P1", "S1", "T1"));
      assertEquals(1, tachesAffichees.size());
      assertEquals("T2", tachesAffichees.get(0).getId());
   }

}