package main.java.ca.uqam.sprindo.Modele.impl;

import main.java.ca.uqam.sprindo.Modele.Sprint;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Gestion des sprints par projet.
 * - Stockage : projetId -> List<Sprint>
 * - Vérifie (optionnel) l'existence du projet si un ProjetImpl est fourni.
 * - Empêche les doublons de sprintId au sein d'un même projet.
 * - Retourne des copies en lecture pour protéger l'état interne.
 */
public class SprintImpl {

    // projetId -> liste des sprints
    private final Map<String, List<Sprint>> sprintsParProjet;

    // Référence optionnelle : si fournie, on valide l'existence du projet.
    private final ProjetImpl projetImpl;

    /**
     * Constructeur sans vérification d'existence de projet (pour compatibilité).
     *
     * @param sprintsParProjet Dictionnaire projetId -> liste de sprints.
     */
    public SprintImpl(Map<String, List<Sprint>> sprintsParProjet) {
        this(sprintsParProjet, /*projetImpl*/ null);
    }

    /**
     * Constructeur avec validation de l'existence du projet (si projetImpl fourni).
     *
     * @param sprintsParProjet Dictionnaire projetId -> liste de sprints.
     * @param projetImpl       Implémentation de gestion de projets (peut être null).
     */
    public SprintImpl(Map<String, List<Sprint>> sprintsParProjet, ProjetImpl projetImpl) {
        this.sprintsParProjet = Objects.requireNonNull(sprintsParProjet, "sprintsParProjet ne doit pas être null");
        this.projetImpl = projetImpl; // peut être null (dans ce cas on ne valide pas l'existence du projet)
    }

    /**
     * Ajoute un sprint à un projet donné.
     *
     * @param projetId Identifiant du projet.
     * @param s        Sprint à ajouter.
     * @throws IllegalArgumentException si le projet ou le sprint est invalide ou s'il existe déjà un sprint avec le même id.
     */
    public void ajouterSprint(String projetId, Sprint s) {
        if (projetId == null || projetId.trim().isEmpty())
            throw new IllegalArgumentException("L'identifiant du projet ne peut pas être nul ou vide");
        if (s == null)
            throw new IllegalArgumentException("Le sprint à ajouter ne peut pas être nul");
        if (s.getId() == null || s.getId().trim().isEmpty())
            throw new IllegalArgumentException("L'identifiant du sprint ne peut pas être nul ou vide");

        // 1) Vérifier que le projet existe si on a un ProjetImpl
        if (projetImpl != null && projetImpl.getProjet(projetId) == null) {
            throw new IllegalArgumentException("Projet introuvable: " + projetId);
        }

        // 2) Récupérer/créer le "bucket" de sprints
        List<Sprint> liste = bucket(projetId, true);

        // 3) Empêcher les doublons de sprintId pour ce projet
        boolean existeDeja = liste.stream().anyMatch(sp -> s.getId().equals(sp.getId()));
        if (existeDeja) {
            throw new IllegalArgumentException("Un sprint avec l'id " + s.getId() + " existe déjà pour le projet " + projetId);
        }

        // 4) Ajouter
        liste.add(s);
    }

    /**
     * Récupère un sprint par projetId et sprintId.
     *
     * @param projetId Identifiant du projet.
     * @param sprintId Identifiant du sprint.
     * @return Le sprint correspondant ou null s'il n'existe pas.
     */
    public Sprint getSprint(String projetId, String sprintId) {
        if (projetId == null || sprintId == null) return null;
        List<Sprint> liste = bucket(projetId, false);
        if (liste == null) return null;
        for (Sprint sp : liste) {
            if (sprintId.equals(sp.getId())) return sp;
        }
        return null;
    }

    /**
     * Retourne une copie de la liste des sprints d’un projet.
     *
     * @param projetId Identifiant du projet.
     * @return Liste des sprints (vide si aucun).
     */
    public List<Sprint> getSprintsParProjet(String projetId) {
        List<Sprint> liste = bucket(projetId, false);
        return (liste == null) ? new ArrayList<>() : new ArrayList<>(liste);
    }

    /**
     * Récupère (ou crée) la liste des sprints associée à un projet.
     *
     * @param projetId        Identifiant du projet.
     * @param createIfMissing Si true, crée une nouvelle liste si elle n'existe pas.
     * @return La liste des sprints ou null si inexistante et non créée.
     */
    private List<Sprint> bucket(String projetId, boolean createIfMissing) {
        List<Sprint> liste = sprintsParProjet.get(projetId);
        if (liste == null && createIfMissing) {
            liste = new ArrayList<>();
            sprintsParProjet.put(projetId, liste);
        }
        return liste;
    }
}
