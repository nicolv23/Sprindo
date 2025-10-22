package main.java.ca.uqam.sprindo.Modele;

/**
 * Représente un utilisateur dans le système de gestion.
 * Un utilisateur possède un nom unique et un rôle définissant ses permissions.
 */
public class Utilisateur {
    
    /**
     * Nom unique de l'utilisateur.
     */
    private String nom;
    
    /**
     * Rôle de l'utilisateur dans le système (ex: "Développeur", "Chef de projet").
     */
    private String role;

    /**
     * Construit un nouvel utilisateur avec tous ses attributs.
     * @param nom nom unique de l'utilisateur
     * @param role rôle de l'utilisateur dans le système
     */
    public Utilisateur(String nom, String role) {
        this.nom = nom;
        this.role = role;
    }

    /**
     * Retourne le nom de l'utilisateur.
     * @return nom de l'utilisateur
     */
    public String getNom() {
        return nom;
    }

    /**
     * Modifie le nom de l'utilisateur.
     * @param nom nouveau nom
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Retourne le rôle de l'utilisateur.
     * @return rôle de l'utilisateur
     */
    public String getRole() {
        return role;
    }

    /**
     * Modifie le rôle de l'utilisateur.
     * @param role nouveau rôle
     */
    public void setRole(String role) {
        this.role = role;
    }
}