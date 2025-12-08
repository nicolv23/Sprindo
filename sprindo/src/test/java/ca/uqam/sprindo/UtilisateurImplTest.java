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
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.junit.Before;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

/**
 * Tests unitaires pour la classe {@link UtilisateurImpl}.
 * Vérifie l'ajout, l'accès, les doublons et la récupération des utilisateurs.
 */
public class UtilisateurImplTest {

    private UtilisateurImpl utilisateurImpl;

  /**
   * Initialise une instance neuve de {@link UtilisateurImpl} avant chaque test.
   */
    @Before
    public void setUp() {
        utilisateurImpl = new UtilisateurImpl();
    }

  /**
   * Vérifie qu'un utilisateur valide peut être ajouté.
   */
    @Test
    public void testAjouterUtilisateur() {
        Utilisateur utilisateur = new Utilisateur("Alice", "Développeuse");
        
        boolean resultat = utilisateurImpl.ajouterUtilisateur(utilisateur);
        
        assertTrue(resultat);
        assertEquals(1, utilisateurImpl.getUtilisateurs().size());
    }

  /**
   * Vérifie qu'un utilisateur ne peut pas être ajouté deux fois,
   * même si la casse diffère.
   */
    @Test
    public void testAjouterUtilisateurDoublon() {
        Utilisateur utilisateur1 = new Utilisateur("Alice", "Développeuse");
        Utilisateur utilisateur2 = new Utilisateur("alice", "Chef de projet");
        // Même nom, casse différente
        
        boolean premierAjout = utilisateurImpl.ajouterUtilisateur(utilisateur1);
        boolean secondAjout = utilisateurImpl.ajouterUtilisateur(utilisateur2);
        
        assertTrue(premierAjout);
        assertFalse(secondAjout); // Le deuxième ajout doit échouer
        assertEquals(1, utilisateurImpl.getUtilisateurs().size());
    }

  /**
   * Vérifie que @code getUtilisateur retourne l’utilisateur correspondant.
   */
    @Test
    public void testGetUtilisateur() {
        Utilisateur utilisateur = new Utilisateur("Bob", "Testeur");
        utilisateurImpl.ajouterUtilisateur(utilisateur);
        
        Utilisateur resultat = utilisateurImpl.getUtilisateur("Bob");
        
        assertNotNull(resultat);
        assertEquals("Bob", resultat.getNom());
        assertEquals("Testeur", resultat.getRole());
    }

    /**
     * Vérifie que code getUtilisateur est insensible à la casse.
     */
    @Test
    public void testGetUtilisateurInsensibleCasse() {
        Utilisateur utilisateur = new Utilisateur("Charlie", "Analyste");
        utilisateurImpl.ajouterUtilisateur(utilisateur);
        
        Utilisateur resultat = utilisateurImpl.getUtilisateur("charlie");
        
        assertNotNull(resultat);
        assertEquals("Charlie", resultat.getNom());
    }

    /**
     * Vérifie que getUtilisateur retourne code null si l'utilisateur n'existe pas.
     */
    @Test
    public void testGetUtilisateurInexistant() {
        Utilisateur resultat = utilisateurImpl.getUtilisateur("UtilisateurInexistant");
        assertNull(resultat);
    }

    /**
     * Vérifie que getUtilisateur retourne null si le nom est null.
     */
    @Test
    public void testGetUtilisateurNomNull() {
        Utilisateur resultat = utilisateurImpl.getUtilisateur(null);
        assertNull(resultat);
    }

    /**
     * Vérifie que getUtilisateurs retourne une liste vide initialement.
     */
    @Test
    public void testGetUtilisateursVide() {
        List<Utilisateur> utilisateurs = utilisateurImpl.getUtilisateurs();
        assertNotNull(utilisateurs);
        assertTrue(utilisateurs.isEmpty());
    }

    /**
     * Vérifie que getUtilisateurs retourne tous les utilisateurs ajoutés.
     */
    @Test
    public void testGetUtilisateurs() {
        Utilisateur utilisateur1 = new Utilisateur("Alice", "Développeuse");
        Utilisateur utilisateur2 = new Utilisateur("Bob", "Testeur");
        
        utilisateurImpl.ajouterUtilisateur(utilisateur1);
        utilisateurImpl.ajouterUtilisateur(utilisateur2);
        
        List<Utilisateur> utilisateurs = utilisateurImpl.getUtilisateurs();
        
        assertEquals(2, utilisateurs.size());
        assertTrue(utilisateurs.contains(utilisateur1));
        assertTrue(utilisateurs.contains(utilisateur2));
    }

    /**
     * Vérifie que getUtilisateurs retourne une copie indépendante de la liste interne.
     */
    @Test
    public void testGetUtilisateursCopieIndependante() {
        Utilisateur utilisateur = new Utilisateur("Alice", "Développeuse");
        utilisateurImpl.ajouterUtilisateur(utilisateur);
        
        List<Utilisateur> copie = utilisateurImpl.getUtilisateurs();
        copie.clear(); // Modification de la copie
        
        List<Utilisateur> originale = utilisateurImpl.getUtilisateurs();
        assertEquals(1, originale.size());
        assertEquals("Alice", originale.get(0).getNom());
    }

    /**
     * Vérifie que plusieurs utilisateurs avec des noms différents peuvent être ajoutés.
     */
    @Test
    public void testAjouterUtilisateursNomsDifferentes() {
        Utilisateur utilisateur1 = new Utilisateur("Alice", "Développeuse");
        Utilisateur utilisateur2 = new Utilisateur("Bob", "Testeur");
        Utilisateur utilisateur3 = new Utilisateur("Charlie", "Analyste");
        
        boolean ajout1 = utilisateurImpl.ajouterUtilisateur(utilisateur1);
        boolean ajout2 = utilisateurImpl.ajouterUtilisateur(utilisateur2);
        boolean ajout3 = utilisateurImpl.ajouterUtilisateur(utilisateur3);
        
        assertTrue(ajout1);
        assertTrue(ajout2);
        assertTrue(ajout3);
        assertEquals(3, utilisateurImpl.getUtilisateurs().size());
    }

    /**
     * Vérifie que le rôle d'un utilisateur peut être modifié après récupération.
     */
    @Test
    public void testModifierRoleUtilisateur() {
        Utilisateur utilisateur = new Utilisateur("Alice", "Développeuse");
        utilisateurImpl.ajouterUtilisateur(utilisateur);
        
        Utilisateur utilisateurRecupere = utilisateurImpl.getUtilisateur("Alice");
        utilisateurRecupere.setRole("Chef de projet");
        
        assertEquals("Chef de projet", utilisateurRecupere.getRole());
    }

   /**
    * Vérifie que afficherUtilisateur appelle la vue avec l'utilisateur correspondant.
    */
   @Test
   public void testAfficherUtilisateurDepuisControleur() {
      Utilisateur utilisateur = new Utilisateur("Diane", "Designer");
      utilisateurImpl.ajouterUtilisateur(utilisateur);

      // Vue mockée
      SprindoVue vue = new SprindoVue() {
         @Override public void afficherUtilisateur(Utilisateur u) {
            assertNotNull(u);
            assertEquals("Diane", u.getNom());
         }
         @Override public void afficherProjets(List<Projet> projets) {}
         @Override public void afficherProjet(Projet p) {}
         @Override public void afficherMenu() {}
         @Override public void afficherSprint(Sprint sprint) {}
         @Override public void afficherSprints(List<Sprint> sprints) {}
         @Override public void afficherTache(Tache tache) {}
         @Override public void afficherTaches(List<Tache> taches) {}
         @Override public void afficherStatistiques(Projet projet, int nbSprints, int totalTaches, Map<String, Integer> parStatut) {}
         @Override public void afficherStatistiquesGlobales(int totalProjets, int totalSprints, int totalTaches, int totalUtilisateurs) {}
         @Override public void afficherStatistiquesSprint(Sprint sprint, int nbTaches, int nbDeveloppeurs, Map<String, Integer> parStatut) {}
      };

      SprindoControllerImpl controller = new SprindoControllerImpl(vue, new ProjetImpl(), new SprintImpl(new HashMap<>(), new ProjetImpl()), new TacheImpl(new ProjetImpl(), new SprintImpl(new HashMap<>(), new ProjetImpl())), utilisateurImpl);
      controller.afficherUtilisateur("Diane");
   }

   /**
    * Vérifie que afficherUtilisateurs affiche tous les utilisateurs via la vue.
    */
   @Test
   public void testAfficherUtilisateursDepuisControleur() {
      Utilisateur u1 = new Utilisateur("Eve", "Dev");
      Utilisateur u2 = new Utilisateur("Frank", "PO");
      utilisateurImpl.ajouterUtilisateur(u1);
      utilisateurImpl.ajouterUtilisateur(u2);

      Set<String> nomsAffiches = new HashSet<>();

      SprindoVue vue = new SprindoVue() {
         @Override public void afficherUtilisateur(Utilisateur u) {
            if (u != null) nomsAffiches.add(u.getNom());
         }
         @Override public void afficherProjets(List<Projet> projets) {}
         @Override public void afficherProjet(Projet p) {}
         @Override public void afficherMenu() {}
         @Override public void afficherSprint(Sprint sprint) {}
         @Override public void afficherSprints(List<Sprint> sprints) {}
         @Override public void afficherTache(Tache tache) {}
         @Override public void afficherTaches(List<Tache> taches) {}
         @Override public void afficherStatistiques(Projet projet, int nbSprints, int totalTaches, Map<String, Integer> parStatut) {}
         @Override public void afficherStatistiquesGlobales(int totalProjets, int totalSprints, int totalTaches, int totalUtilisateurs) {}
         @Override public void afficherStatistiquesSprint(Sprint sprint, int nbTaches, int nbDeveloppeurs, Map<String, Integer> parStatut) {}
      };

      SprindoControllerImpl controller = new SprindoControllerImpl(vue, new ProjetImpl(), new SprintImpl(new HashMap<>(), new ProjetImpl()), new TacheImpl(new ProjetImpl(), new SprintImpl(new HashMap<>(), new ProjetImpl())), utilisateurImpl);
      controller.afficherUtilisateurs();

      assertTrue(nomsAffiches.contains("Eve"));
      assertTrue(nomsAffiches.contains("Frank"));
      assertEquals(2, nomsAffiches.size());
   }

}