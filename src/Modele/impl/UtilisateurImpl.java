package Modele.impl;

import Modele.Utilisateur;
import java.util.ArrayList;
import java.util.List;

public class UtilisateurImpl {

    private List<Utilisateur> utilisateurs = new ArrayList<>();

    public boolean ajouterUtilisateur(Utilisateur u) {
        for (Utilisateur existant : utilisateurs) {
            if (existant.getNom().equalsIgnoreCase(u.getNom())) {
                return false; // utilisateur déjà présent
            }
        }
        utilisateurs.add(u);
        return true; // ajouté avec succès
    }

    public Utilisateur getUtilisateur(String nom) {
        for (Utilisateur u : utilisateurs) {
            if (u.getNom().equalsIgnoreCase(nom)) {
                return u;
            }
        }
        return null;
    }

    public List<Utilisateur> getUtilisateurs() {
        return new ArrayList<>(utilisateurs); // renvoie une copie défensive
    }
}
