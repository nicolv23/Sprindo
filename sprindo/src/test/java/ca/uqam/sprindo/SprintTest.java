package ca.uqam.sprindo;

import ca.uqam.sprindo.modele.Sprint;
import org.junit.Before;
import org.junit.Test;

import java.time.LocalDate;

import static org.junit.Assert.*;

/**
 * Tests unitaires pour la classe Sprint.
 * Vérifie les accesseurs et mutateurs du modèle.
 */
public class SprintTest {

   private Sprint sprint;
   private LocalDate debut;
   private LocalDate fin;

   /**
    * Initialise un sprint avec des valeurs valides avant chaque test.
    */
   @Before
   public void setUp() {
      debut = LocalDate.of(2025, 11, 1);
      fin = LocalDate.of(2025, 11, 15);
      sprint = new Sprint("S1", 1, "Objectif test", debut, fin);
   }

   /**
    * Vérifie le getter de l'identifiant.
    */
   @Test
   public void testGetId() {
      assertEquals("S1", sprint.getId());
   }

   /**
    * Vérifie le getter du numéro du sprint.
    */
   @Test
   public void testGetNumero() {
      assertEquals(1, sprint.getNumero());
   }

   /**
    * Vérifie le getter de l'objectif du sprint.
    */
   @Test
   public void testGetObjectif() {
      assertEquals("Objectif test", sprint.getObjectif());
   }

   /**
    * Vérifie le getter de la date de début.
    */
   @Test
   public void testGetDateDebut() {
      assertEquals(debut, sprint.getDateDebut());
   }

   /**
    * Vérifie le getter de la date de fin.
    */
   @Test
   public void testGetDateFin() {
      assertEquals(fin, sprint.getDateFin());
   }

   /**
    * Vérifie la mise à jour de l'identifiant.
    */
   @Test
   public void testSetId() {
      sprint.setId("S2");
      assertEquals("S2", sprint.getId());
   }

   /**
    * Vérifie la mise à jour du numéro du sprint.
    */
   @Test
   public void testSetNumero() {
      sprint.setNumero(5);
      assertEquals(5, sprint.getNumero());
   }

   /**
    * Vérifie la mise à jour de l'objectif.
    */
   @Test
   public void testSetObjectif() {
      sprint.setObjectif("Nouvel objectif");
      assertEquals("Nouvel objectif", sprint.getObjectif());
   }

   /**
    * Vérifie la mise à jour de la date de début.
    */
   @Test
   public void testSetDateDebut() {
      LocalDate nouvelleDebut = LocalDate.of(2025, 12, 1);
      sprint.setDateDebut(nouvelleDebut);
      assertEquals(nouvelleDebut, sprint.getDateDebut());
   }

   /**
    * Vérifie la mise à jour de la date de fin.
    */
   @Test
   public void testSetDateFin() {
      LocalDate nouvelleFin = LocalDate.of(2025, 12, 31);
      sprint.setDateFin(nouvelleFin);
      assertEquals(nouvelleFin, sprint.getDateFin());
   }

}
