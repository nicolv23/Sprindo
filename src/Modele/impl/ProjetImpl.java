package Modele.impl;

import Modele.Projet;
import java.util.ArrayList;
import java.util.List;

public class ProjetImpl {

  private List<Projet> projets = new ArrayList<>();

  public void ajouterProjet(Projet p) {
    if (p == null) {
      throw new IllegalArgumentException("Le projet ne peut pas être nul");
    }
    if (p.getId() == null || p.getId().trim().isEmpty()) {
      throw new IllegalArgumentException("L'identifiant du projet ne peut pas être nul ou vide");
    }

    // Vérification de l'unicité (insensible à la casse si tu veux)
    for (Projet existant : projets) {
      if (existant.getId().equalsIgnoreCase(p.getId())) {
        throw new IllegalArgumentException("Un projet avec cet identifiant existe déjà");
      }
    }

    projets.add(p);
  }

  public Projet getProjet(String id) {
    if (id == null) return null;
    for (Projet p : projets) {
      if (id.equalsIgnoreCase(p.getId())) {
        return p;
      }
    }
    return null;
  }

  public List<Projet> getProjets() {
    return new ArrayList<>(projets); // copie défensive
  }
}
