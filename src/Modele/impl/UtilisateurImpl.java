package modele.impl;

import modele.Utilisateur;
import java.util.ArrayList;
import java.util.List;

public class UtilisateurImpl {
    private List<Utilisateur> utilisateurs = new ArrayList<>();

    public void ajouterUtilisateur(Utilisateur u) {
        // Vérifier si l'utilisateur existe déjà
        for (Utilisateur utilisateur : utilisateurs) {
            if (utilisateur.getNom().equals(u.getNom())) {
                System.out.println("Erreur : Un utilisateur avec ce nom existe déjà.");
                return;
            }
        }
        utilisateurs.add(u);
        System.out.println("Utilisateur ajouté avec succès : " + u.getNom());
    }

    public Utilisateur getUtilisateur(String nom) {
        for (Utilisateur utilisateur : utilisateurs) {
            if (utilisateur.getNom().equals(nom)) {
                return utilisateur;
            }
        }
        System.out.println("Aucun utilisateur trouvé avec le nom : " + nom);
        return null;
    }

    public List<Utilisateur> getUtilisateurs() {
        return new ArrayList<>(utilisateurs); // Retourne une copie pour éviter les modifications externes
    }
}