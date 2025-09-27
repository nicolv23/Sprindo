package modele.impl;

import modele.Projet;
import modele.Sprint;
import modele.Tache;

import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.Objects;
import java.util.Collections;

public class TacheImpl {
    private ProjetImpl projetImpl;
    private SprintImpl sprintImpl;

    // Stockage interne des tâches : projetId -> (sprintId -> liste de tâches)
    private final Map<String, Map<String, List<Tache>>> taches = new HashMap<>();

    public TacheImpl(ProjetImpl projetImpl, SprintImpl sprintImpl) {
        this.projetImpl = projetImpl;
        this.sprintImpl = sprintImpl;
    }

    /* =========================
       Méthodes ajoutées/corrigées
       ========================= */

    // crée (si besoin) et retourne le "bucket" des tâches pour (projetId, sprintId)
    private List<Tache> bucket(String projetId, String sprintId, boolean createIfMissing) {
        Map<String, List<Tache>> parSprint = taches.get(projetId);
        if (parSprint == null && createIfMissing) {
            parSprint = new HashMap<>();
            taches.put(projetId, parSprint);
        }
        List<Tache> liste = parSprint == null ? null : parSprint.get(sprintId);
        if (liste == null && createIfMissing) {
            liste = new ArrayList<>();
            parSprint.put(sprintId, liste);
        }
        return liste;
    }

    public void ajouterTache(String projetId, String sprintId, Tache t) {
        Objects.requireNonNull(t, "La tâche ne doit pas être nulle");
        if (t.getId() == null || t.getId().isEmpty()) {
            throw new IllegalArgumentException("L'id de la tâche est requis");
        }

        // Vérifications d’existence du projet/sprint
        Projet p = projetImpl.getProjet(projetId);
        if (p == null) {
            throw new IllegalArgumentException("Projet introuvable: " + projetId);
        }
        Sprint s = sprintImpl.getSprint(projetId, sprintId);
        if (s == null) {
            throw new IllegalArgumentException("Sprint introuvable: " + sprintId + " pour projet " + projetId);
        }

        List<Tache> liste = bucket(projetId, sprintId, true);

        // unicité de l'id dans le sprint
        boolean existeDeja = liste.stream().anyMatch(x -> t.getId().equals(x.getId()));
        if (existeDeja) {
            throw new IllegalArgumentException("Une tâche avec l'id " + t.getId() + " existe déjà dans ce sprint");
        }

        liste.add(t);
    }

    public Tache getTache(String projetId, String sprintId, String tacheId) {
        if (tacheId == null) return null;
        List<Tache> liste = bucket(projetId, sprintId, false);
        if (liste == null) return null;
        for (Tache t : liste) {
            if (tacheId.equals(t.getId())) {
                return t;
            }
        }
        return null;
    }

    public List<Tache> getTachesParSprint(String projetId, String sprintId) {
        List<Tache> liste = bucket(projetId, sprintId, false);
        if (liste == null) return Collections.emptyList();
        return new ArrayList<>(liste); // copie défensive
    }

    public void assignerTache(String projetId, String sprintId, String tacheId, String utilisateur) {
        Tache t = getTache(projetId, sprintId, tacheId);
        if (t == null) {
            throw new IllegalArgumentException("Tâche introuvable: " + tacheId);
        }
        t.setAssigneA(utilisateur);
    }

    public void changerStatut(String projetId, String sprintId, String tacheId, String nouveauStatut) {
        Tache tache = getTache(projetId, sprintId, tacheId);
        if (tache != null) {
            tache.setStatut(nouveauStatut);
        } else {
            throw new IllegalArgumentException("Tâche introuvable: " + tacheId);
        }
    }

    public void supprimerTache(String projetId, String sprintId, String tacheId) {
        List<Tache> liste = bucket(projetId, sprintId, false);
        if (liste == null) return;
        liste.removeIf(t -> t.getId().equals(tacheId));
    }
}
