package Modele.impl;

import Modele.Projet;
import java.util.ArrayList;
import java.util.List;

public class ProjetImpl {
  //Liste pour stocker les projets
  private List<Projet> projets;

  // Constructeur : initialise la liste vide
  public ProjetImpl() {
    projets = new ArrayList<>();
  }

  // Ajouter un projet (vérifie qu'il n'est pas null et que l'id est unique)
  public void ajouterProjet(Projet p) {
    if (p == null || p.getId() == null) {
      throw new IllegalArgumentException("Projet ou id null");
    }
    // Vérifie si un projet avec le même id existe déjà
    for (Projet pr : projets) {
      if (pr.getId().equals(p.getId())) {
        throw new IllegalArgumentException("Id déjà utilisé");
      }
    }
    projets.add(p);
  }

  // Récupérer un projet par son id
  public Projet getProjet(String id) {
    for (Projet p : projets) {
      if (p.getId().equals(id)) {
        return p;
      }
    }
    return null; // si aucun projet trouvé
  }

  // Récupérer tous les projets
  public List<Projet> getProjets() {
    return projets;
  }
}