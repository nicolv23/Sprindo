package main.java.ca.uqam.sprindo.Modele.impl;

import main.java.ca.uqam.sprindo.Modele.Utilisateur;
import java.util.ArrayList;
import java.util.List;

/**
 * Implémentation de la gestion des utilisateurs dans le système.
 * Cette classe gère l'ajout, la récupération et la liste des utilisateurs
 * avec vérification des doublons basée sur le nom (insensible à la casse).
 */
public class UtilisateurImpl {

    /**
     * Liste interne des utilisateurs du système.
     */
    private List<Utilisateur> utilisateurs = new ArrayList<>();

    /**
     * Ajoute un nouvel utilisateur au système s'il n'existe pas déjà.
     * La vérification d'existence est insensible à la casse.
     * @param u utilisateur à ajouter
     * @return true si l'utilisateur a été ajouté, false si un utilisateur avec le même nom existe déjà
     */
    public boolean ajouterUtilisateur(Utilisateur u) {
        for (Utilisateur existant : utilisateurs) {
            if (existant.getNom().equalsIgnoreCase(u.getNom())) {
                return false; // utilisateur déjà présent
            }
        }
        utilisateurs.add(u);
        return true; // ajouté avec succès
    }

    /**
     * Récupère un utilisateur par son nom.
     * La recherche est insensible à la casse.
     * @param nom nom de l'utilisateur à rechercher
     * @return l'utilisateur trouvé, ou null si aucun utilisateur avec ce nom n'existe
     */
    public Utilisateur getUtilisateur(String nom) {
        for (Utilisateur u : utilisateurs) {
            if (u.getNom().equalsIgnoreCase(nom)) {
                return u;
            }
        }
        return null;
    }

    /**
     * Retourne la liste de tous les utilisateurs du système.
     * @return une copie défensive de la liste des utilisateurs
     */
    public List<Utilisateur> getUtilisateurs() {
        return new ArrayList<>(utilisateurs); // renvoie une copie défensive
    }
}