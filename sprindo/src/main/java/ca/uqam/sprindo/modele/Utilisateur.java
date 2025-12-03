package ca.uqam.sprindo.modele;

/**
 * Représente un utilisateur dans le système de gestion.
 * Un utilisateur possède un nom unique et un
 * rôle définissant ses permissions.
 */
public class Utilisateur {

  /** Nom unique de l'utilisateur. */
  private String nom;

  /** Rôle de l'utilisateur dans le système
   * (ex: "Développeur", "Chef de projet"). */
  private String role;

  /**
   * Construit un nouvel utilisateur avec tous ses attributs.
   *
   * @param nomUtilisateur nom unique de l'utilisateur
   * @param roleUtilisateur rôle de l'utilisateur dans le système
   */
  public Utilisateur(final String nomUtilisateur,
                     final String roleUtilisateur) {
    this.nom = nomUtilisateur;
    this.role = roleUtilisateur;
  }

  /**
   * Retourne le nom de l'utilisateur.
   *
   * @return nom de l'utilisateur
   */
  public String getNom() {
    return nom;
  }

  /**
   * Modifie le nom de l'utilisateur.
   *
   * @param nomUtilisateur nouveau nom
   */
  public void setNom(final String nomUtilisateur) {
    this.nom = nomUtilisateur;
  }

  /**
   * Retourne le rôle de l'utilisateur.
   *
   * @return rôle de l'utilisateur
   */
  public String getRole() {
    return role;
  }

  /**
   * Modifie le rôle de l'utilisateur.
   *
   * @param roleUtilisateur nouveau rôle
   */
  public void setRole(final String roleUtilisateur) {
    this.role = roleUtilisateur;
  }
}
