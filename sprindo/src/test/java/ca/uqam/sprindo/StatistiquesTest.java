package ca.uqam.sprindo;


import ca.uqam.sprindo.controleur.*;
import ca.uqam.sprindo.modele.Sprint;
import ca.uqam.sprindo.modele.impl.*;
import ca.uqam.sprindo.vue.*;
import org.junit.Before;
import org.junit.Test;

import java.time.LocalDate;
import java.util.*;

public class StatistiquesTest {

  private SprindoController controller;

  @Before
  public void setUp() {
    SprindoVue vue = new SprindoVueImpl();
    ProjetImpl p = new ProjetImpl();
    Map<String, List<Sprint>> sprintsMap = new HashMap<>();
    SprintImpl s = new SprintImpl(sprintsMap, p);
    TacheImpl t = new TacheImpl(p, s);
    UtilisateurImpl u = new UtilisateurImpl();
    controller = new SprindoControllerImpl(vue, p, s, t, u);
  }

  @Test
  public void testStatistiquesGlobalesEtSprint() {
    controller.ajouterProjet("P1", "Projet Test", "Demo Sprint2");
    controller.ajouterSprint("P1", "S1", 1, "Premier sprint", LocalDate.now(), LocalDate.now().plusDays(7));
    controller.ajouterTache("P1", "S1", "T1", "Créer Vue", "Implémenter la vue", "À faire", "Alice");
    controller.ajouterTache("P1", "S1", "T2", "Créer Controller", "Implémenter le contrôleur", "En cours", "Bob");
    controller.afficherStatistiques("P1");
  }
}
