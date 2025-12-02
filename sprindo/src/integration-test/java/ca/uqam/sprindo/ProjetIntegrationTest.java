package ca.uqam.sprindo;

import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;

/**
 * Tests d'intégration entre les classes Projet et Sprint.
 * Vérifie les interactions principales comme l'ajout de sprints et
 * les changements d'état du projet.
 */
public class ProjetIntegrationTest {

    private Projet projet;
    private Sprint sprint;

    /**
     * Initialise les objets utilisés dans les tests d'intégration.
     */
    @Before
    public void setUp() {
        // Initialisation des objets pour les tests d'intégration
        projet = new Projet("Projet Test Integration", "Description du projet de test");
        sprint = new Sprint("Sprint 1", "2025-01-01", "2025-01-15");
    }

    /**
     * Vérifie que l'ajout d'un sprint à un projet met correctement
     * à jour les deux entités.
     */
    @Test
    public void testIntegrationProjetEtSprint() {
        // Test d'intégration entre Projet et Sprint
        projet.ajouterSprint(sprint);
        
        assertTrue("Le projet doit contenir le sprint ajouté", 
                   projet.getSprints().contains(sprint));
        assertEquals("Le sprint doit avoir une référence au projet", 
                     projet, sprint.getProjet());
    }

    /**
     * Vérifie que plusieurs sprints peuvent être ajoutés à un projet.
     */
    @Test
    public void testIntegrationAjoutMultipleSprints() {
        // Test d'intégration avec plusieurs sprints
        Sprint sprint2 = new Sprint("Sprint 2", "2025-01-16", "2025-01-30");
        
        projet.ajouterSprint(sprint);
        projet.ajouterSprint(sprint2);
        
        assertEquals("Le projet doit contenir 2 sprints", 
                     2, projet.getSprints().size());
    }

    /**
     * Vérifie les changements d'état du projet lorsqu'il démarre
     * puis lorsqu'il est terminé.
     */
    @Test
    public void testIntegrationChangementEtatProjet() {
        // Test d'intégration sur les changements d'état
        projet.demarrer();
        assertEquals("Le projet doit être en état 'EN_COURS'", 
                     EtatProjet.EN_COURS, projet.getEtat());
        
        projet.terminer();
        assertEquals("Le projet doit être en état 'TERMINE'", 
                     EtatProjet.TERMINE, projet.getEtat());
    }
}