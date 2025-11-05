package ca.uqam.sprindo;

import ca.uqam.sprindo.modele.Tache;
import ca.uqam.sprindo.modele.impl.ProjetImpl;
import ca.uqam.sprindo.modele.impl.SprintImpl;
import ca.uqam.sprindo.modele.impl.TacheImpl;
import ca.uqam.sprindo.modele.Projet;
import ca.uqam.sprindo.modele.Sprint;
import org.junit.Before;
import org.junit.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.Assert.*;

public class TacheImplTest {

   private TacheImpl tacheImpl;
   private ProjetImpl projetImpl;
   private SprintImpl sprintImpl;

   @Before
   public void setUp() {
      projetImpl = new ProjetImpl();
      sprintImpl = new SprintImpl(new java.util.HashMap<>(), projetImpl);
      tacheImpl = new TacheImpl(projetImpl, sprintImpl);

      Projet projet = new Projet("P1", "Projet Test", "Description");
      Sprint sprint = new Sprint("S1", 1, "Sprint Test", LocalDate.now(), LocalDate.now().plusDays(14));

      projetImpl.ajouterProjet(projet);
      sprintImpl.ajouterSprint("P1", sprint);
   }

   private Tache creerTache(String id, String titre) {
      return new Tache(id, titre, "Description", "À faire", null);
   }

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
      Tache result = tacheImpl.getTache("P1", "S1", "Invalide");
      assertNull(result);
   }

   @Test
   public void testGetTache_NullId() {
      Tache result = tacheImpl.getTache("P1", "S1", null);
      assertNull(result);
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
      Tache result = tacheImpl.getTache("P1", "S1", "T1");
      assertEquals("Bob", result.getAssigneA());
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
      Tache result = tacheImpl.getTache("P1", "S1", "T1");
      assertEquals("Terminé", result.getStatut());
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
      List<Tache> taches = tacheImpl.getTachesParSprint("P1", "S1");
      assertTrue(taches.isEmpty());
   }

   @Test
   public void testGetTachesParSprint_CopieIndependante() {
      Tache t = creerTache("T1", "Copie test");
      tacheImpl.ajouterTache("P1", "S1", t);
      List<Tache> taches = tacheImpl.getTachesParSprint("P1", "S1");
      assertEquals(1, taches.size());
      taches.clear();
      List<Tache> original = tacheImpl.getTachesParSprint("P1", "S1");
      assertEquals(1, original.size());
   }

   @Test
   public void testAjouterEtRecupererTache_Valide() {
      Tache t = creerTache("T1", "Tâche valide");
      tacheImpl.ajouterTache("P1", "S1", t);
      Tache result = tacheImpl.getTache("P1", "S1", "T1");
      assertNotNull(result);
      assertEquals("T1", result.getId());
      assertEquals("Tâche valide", result.getTitre());
   }
}
