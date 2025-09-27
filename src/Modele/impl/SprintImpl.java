package modele.impl;

import modele.Projet;
import modele.Sprint;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

public class SprintImpl {

    // Liste de Sprints
    private Map<String, List<Sprint>> sprintsParProjet;

    // Constructeur
    public SprintImpl(Map<String, List<Sprint>> sprintsParProjet) {
        this.sprintsParProjet = sprintsParProjet;
    }

    // Méthode pour ajouter un Sprint à un projet donné
    public void ajouterSprint(String projetId, Sprint s) {
        // Vérifier que le projetId n'est pas nul ou vide
        if (projetId == null || projetId.trim().isEmpty()) {
            throw new IllegalArgumentException("L'identifiant du projet ne peut pas être nul ou vide");
        }
        else if (s == null) {
            throw new IllegalArgumentException("Le sprint à ajouter ne peut pas être nul");
        }

        // Si le projet n'existe pas, il faut créer une nouvelle liste
        if (!sprintsParProjet.containsKey(projetId)) {
            sprintsParProjet.put(projetId, new ArrayList<>());
        }

        sprintsParProjet.get(projetId).add(s);
    }

    // Méthode pour récuperer un Sprint par son identifiant et celui du projet
    public Sprint getSprint(String projetId, String sprintId) {
        // Récupérer la liste des sprints pour le projet donné
        List<Sprint> listeSprints = sprintsParProjet.get(projetId);

        // Vérifier que listeSprints n'est pas nulle
        if (listeSprints != null) {
            for (Sprint sprint : listeSprints) {
                if (sprint.getId().equals(sprintId)) {
                    return sprint;
                }
            }
        }
        return null;
    }

    // Récupérer la liste des Sprints pour un projet donné
    public List<Sprint> getSprintsParProjet(String projetId) {
        // Retourne la liste existante ou une liste vide si le projetId n'existe pas
        return sprintsParProjet.getOrDefault(projetId, new ArrayList<>());
    }
}