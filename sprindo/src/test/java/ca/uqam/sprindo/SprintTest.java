package ca.uqam.sprindo;

import ca.uqam.sprindo.modele.Sprint;
import org.junit.Before;
import org.junit.Test;

import java.time.LocalDate;

import static org.junit.Assert.*;

/**
 * Tests unitaires pour le modèle Sprint.
 */
public class SprintTest {

   private Sprint sprint;
   private LocalDate debut;
   private LocalDate fin;

   @Before
   public void setUp() {
      debut = LocalDate.of(2025, 11, 1);
      fin = LocalDate.of(2025, 11, 15);
      sprint = new Sprint("S1", 1, "Objectif test", debut, fin);
   }

   @Test
   public void testGetId() {
      assertEquals("S1", sprint.getId());
   }

   @Test
   public void testGetNumero() {
      assertEquals(1, sprint.getNumero());
   }

   @Test
   public void testGetObjectif() {
      assertEquals("Objectif test", sprint.getObjectif());
   }

   @Test
   public void testGetDateDebut() {
      assertEquals(debut, sprint.getDateDebut());
   }

   @Test
   public void testGetDateFin() {
      assertEquals(fin, sprint.getDateFin());
   }

   @Test
   public void testSetId() {
      sprint.setId("S2");
      assertEquals("S2", sprint.getId());
   }

   @Test
   public void testSetNumero() {
      sprint.setNumero(5);
      assertEquals(5, sprint.getNumero());
   }

   @Test
   public void testSetObjectif() {
      sprint.setObjectif("Nouvel objectif");
      assertEquals("Nouvel objectif", sprint.getObjectif());
   }

   @Test
   public void testSetDateDebut() {
      LocalDate nouvelleDebut = LocalDate.of(2025, 12, 1);
      sprint.setDateDebut(nouvelleDebut);
      assertEquals(nouvelleDebut, sprint.getDateDebut());
   }

   @Test
   public void testSetDateFin() {
      LocalDate nouvelleFin = LocalDate.of(2025, 12, 31);
      sprint.setDateFin(nouvelleFin);
      assertEquals(nouvelleFin, sprint.getDateFin());
   }

   @Test
   public void testToStringContientToutesInformations() {
      String str = sprint.toString();
      assertTrue(str.contains("S1"));
      assertTrue(str.contains("1"));
      assertTrue(str.contains("Objectif test"));
      assertTrue(str.contains(debut.toString()));
      assertTrue(str.contains(fin.toString()));
      assertTrue(str.startsWith("Sprint{"));
   }
}
