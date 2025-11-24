package ca.uqam.sprindo;

import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;

public class SprintIntegrationTest {

    private Sprint sprint;
    private Tache tache1;
    private Tache tache2;

    @Before
    public void setUp() {
        sprint = new Sprint("Sprint Integration", "2025-01-01", "2025-01-14");
        tache1 = new Tache("Tâche 1", "Description tâche 1");
        tache2 = new Tache("Tâche 2", "Description tâche 2");
    }

    @Test
    public void testIntegrationSprintEtTaches() {
        // Test d'intégration entre Sprint et Tâches
        sprint.ajouterTache(tache1);
        sprint.ajouterTache(tache2);
        
        assertTrue("Le sprint doit contenir la tâche 1", 
                   sprint.getTaches().contains(tache1));
        assertTrue("Le sprint doit contenir la tâche 2", 
                   sprint.getTaches().contains(tache2));
        assertEquals("Le sprint doit contenir 2 tâches", 
                     2, sprint.getTaches().size());
    }

    @Test
    public void testIntegrationChangementEtatTache() {
        // Test d'intégration sur le changement d'état des tâches
        sprint.ajouterTache(tache1);
        
        tache1.demarrer();
        assertEquals("La tâche doit être en cours", 
                     EtatTache.EN_COURS, tache1.getEtat());
        
        tache1.terminer();
        assertEquals("La tâche doit être terminée", 
                     EtatTache.TERMINEE, tache1.getEtat());
    }

    @Test
    public void testIntegrationCalculChargeTravail() {
        // Test d'intégration pour le calcul de charge
        tache1.setChargeEstimee(5);
        tache2.setChargeEstimee(3);
        
        sprint.ajouterTache(tache1);
        sprint.ajouterTache(tache2);
        
        int chargeTotale = sprint.calculerChargeTotale();
        assertEquals("La charge totale doit être de 8 points", 
                     8, chargeTotale);
    }
}