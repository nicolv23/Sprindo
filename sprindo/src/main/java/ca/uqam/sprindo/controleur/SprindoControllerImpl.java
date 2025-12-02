package ca.uqam.sprindo.controleur;

import ca.uqam.sprindo.modele.Projet;
import ca.uqam.sprindo.modele.Sprint;
import ca.uqam.sprindo.modele.Tache;
import ca.uqam.sprindo.modele.Utilisateur;
import ca.uqam.sprindo.modele.impl.ProjetImpl;
import ca.uqam.sprindo.modele.impl.SprintImpl;
import ca.uqam.sprindo.modele.impl.TacheImpl;
import ca.uqam.sprindo.modele.impl.UtilisateurImpl;
import ca.uqam.sprindo.vue.SprindoVue;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * Contrôleur central : coordonne Modèle <-> Vue. - Pas d'affichage direct ici (on délègue à la
 * Vue). - Valide l'existence des entités avant opérations.
 */
public class SprindoControllerImpl implements SprindoController {

  private final SprindoVue vue;

  // Implémentations du modèle
  private final ProjetImpl projetImpl;
  private final SprintImpl sprintImpl;
  private final TacheImpl tacheImpl;
  private final UtilisateurImpl utilisateurImpl;

  /* ==========
  Constructeurs
  ========== */

  /**
   * Constructeur principal. Initialise les implémentations et les lie à la vue.
   *
   * @param vue instance de la vue à utiliser
   */
  public SprindoControllerImpl(SprindoVue vue) {
    this.vue = Objects.requireNonNull(vue, "La vue ne doit pas être nulle");

    // Instances uniques partagées
    this.projetImpl = new ProjetImpl();

    // Map de sprints partagée par projet
    Map<String, List<Sprint>> sprintsMap = new HashMap<>();
    // Si tu as ajouté un constructeur SprintImpl(Map, ProjetImpl), tu peux l'utiliser :
    this.sprintImpl = new SprintImpl(sprintsMap /*, projetImpl*/);

    this.tacheImpl = new TacheImpl(projetImpl, sprintImpl);
    this.utilisateurImpl = new UtilisateurImpl();
  }

  /**
   * Constructeur avec injection de dépendances.
   *
   * @param vue vue à utiliser
   * @param p implémentation des projets
   * @param s implémentation des sprints
   * @param t implémentation des tâches
   * @param u implémentation des utilisateurs
   */
  public SprindoControllerImpl(
      SprindoVue vue, ProjetImpl p, SprintImpl s, TacheImpl t, UtilisateurImpl u) {
    this.vue = Objects.requireNonNull(vue, "La vue ne doit pas être nulle");
    this.projetImpl = Objects.requireNonNull(p, "ProjetImpl ne doit pas être nul");
    this.sprintImpl = Objects.requireNonNull(s, "SprintImpl ne doit pas être nul");
    this.tacheImpl = Objects.requireNonNull(t, "TacheImpl ne doit pas être nul");
    this.utilisateurImpl = Objects.requireNonNull(u, "UtilisateurImpl ne doit pas être nul");
  }

  /* ==========
  Projets
  ========== */

  /**
   * Ajoute un projet puis l’affiche.
   *
   * @param id identifiant du projet
   * @param nom nom du projet
   * @param description description du projet
   */
  @Override
  public void ajouterProjet(String id, String nom, String description) {
    Projet p = new Projet(id, nom, description);
    // Lève IllegalArgumentException si id nul/dupliqué (géré dans ProjetImpl)
    projetImpl.ajouterProjet(p);
    vue.afficherProjet(p);
  }

  /**
   * Affiche un projet spécifique.
   *
   * @param id identifiant du projet
   */
  @Override
  public void afficherProjet(String id) {
    Projet p = projetImpl.getProjet(id);
    vue.afficherProjet(p); // la Vue gère le cas null
  }

  /**
   * Affiche tous les projets existants.
   */
  @Override
  public void afficherProjets() {
    vue.afficherProjets(projetImpl.getProjets());
  }

  /* ==========
  Sprints
  ========== */

  /**
   * Ajoute un sprint à un projet existant, puis l'affiche via la vue.
   *
   * @param projetId l'identifiant du projet auquel ajouter le sprint
   * @param sprintId l'identifiant du sprint à ajouter
   * @param numero le numéro du sprint
   * @param objectif l'objectif du sprint
   * @param dateDebut la date de début du sprint
   * @param dateFin la date de fin du sprint
   * @throws IllegalArgumentException si le projet n'existe pas
   */
  @Override
  public void ajouterSprint(
      String projetId,
      String sprintId,
      int numero,
      String objectif,
      LocalDate dateDebut,
      LocalDate dateFin) {
    Projet p = projetImpl.getProjet(projetId);
    if (p == null) {
      throw new IllegalArgumentException("Projet introuvable: " + projetId);
    }
    Sprint s = new Sprint(sprintId, numero, objectif, dateDebut, dateFin);
    sprintImpl.ajouterSprint(projetId, s);
    vue.afficherSprint(s);
  }

  /**
   * Affiche un sprint spécifique d'un projet donné via la vue.
   *
   * @param projetId l'identifiant du projet
   * @param sprintId l'identifiant du sprint à afficher
   */
  @Override
  public void afficherSprint(String projetId, String sprintId) {
    Sprint s = sprintImpl.getSprint(projetId, sprintId);
    vue.afficherSprint(s); // La vue gère le cas null
  }

  /**
   * Affiche tous les sprints associés à un projet donné via la vue.
   *
   * @param projetId l'identifiant du projet
   */
  @Override
  public void afficherSprints(String projetId) {
    vue.afficherSprints(sprintImpl.getSprintsParProjet(projetId));
  }

  /* ==========
  Tâches
  ========== */

  /**
   * Ajoute une nouvelle tâche à un sprint d’un projet donné, puis l’affiche. Cette méthode vérifie
   * d’abord l’existence du projet et du sprint. Si l’un des deux est introuvable, une exception est
   * levée. Une fois la tâche créée et ajoutée via tacheImpl, elle est immédiatement affichée à
   * l’aide de la vue.
   *
   * @param projetId identifiant du projet
   * @param sprintId identifiant du sprint
   * @param tacheId identifiant unique de la tâche
   * @param titre titre de la tâche
   * @param description description détaillée de la tâche
   * @param statut statut initial de la tâche
   * @param assigneA nom de l’utilisateur à qui la tâche est assignée
   * @throws IllegalArgumentException si le projet ou le sprint est introuvable
   */
  @Override
  public void ajouterTache(
      String projetId,
      String sprintId,
      String tacheId,
      String titre,
      String description,
      String statut,
      String assigneA) {
    if (projetImpl.getProjet(projetId) == null) {
      throw new IllegalArgumentException("Projet introuvable: " + projetId);
    }
    if (sprintImpl.getSprint(projetId, sprintId) == null) {
      throw new IllegalArgumentException(
          "Sprint introuvable: " + sprintId + " (projet " + projetId + ")");
    }

    Tache t = new Tache(tacheId, titre, description, statut, assigneA);
    tacheImpl.ajouterTache(projetId, sprintId, t);
    vue.afficherTache(t);
  }

  /**
   * Affiche une tâche précise identifiée par son ID dans un sprint et un projet. La vue prend en
   * charge le cas où la tâche est null, et affichera un message approprié si la tâche n’existe pas.
   *
   * @param projetId identifiant du projet
   * @param sprintId identifiant du sprint
   * @param tacheId identifiant de la tâche
   */
  @Override
  public void afficherTache(String projetId, String sprintId, String tacheId) {
    Tache t = tacheImpl.getTache(projetId, sprintId, tacheId);
    vue.afficherTache(t);
  }

  /**
   * Affiche toutes les tâches d’un sprint d’un projet donné. La récupération des tâches est
   * effectuée via tacheImpl, et l’affichage est confié à la vue.
   *
   * @param projetId identifiant du projet
   * @param sprintId identifiant du sprint
   */
  @Override
  public void afficherTaches(String projetId, String sprintId) {
    vue.afficherTaches(tacheImpl.getTachesParSprint(projetId, sprintId));
  }

  /**
   * Assigne une tâche à un utilisateur existant et l’affiche. Cette méthode vérifie que
   * l’utilisateur existe via {@code utilisateurImpl}. Si l’utilisateur est introuvable, une
   * exception est levée. Sinon, la tâche est mise à jour et réaffichée.
   *
   * @param projetId identifiant du projet
   * @param sprintId identifiant du sprint
   * @param tacheId identifiant de la tâche à assigner
   * @param utilisateurNom nom de l’utilisateur auquel assigner la tâche
   * @throws IllegalArgumentException si l’utilisateur est introuvable
   */
  @Override
  public void assignerTache(
      String projetId, String sprintId, String tacheId, String utilisateurNom) {
    Utilisateur u = utilisateurImpl.getUtilisateur(utilisateurNom);
    if (u == null) {
      // L'utilisateur n'existe pas encore : on le crée avec un rôle par défaut
      try {
        this.ajouterUtilisateur(utilisateurNom, "Membre");
      } catch (Exception e) {
        System.out.println("Erreur lors de l'assignation de la tâche : " + e.getMessage());
      }


      u = utilisateurImpl.getUtilisateur(utilisateurNom);
      if (u == null) {
        throw new IllegalStateException("Impossible de créer l'utilisateur: " + utilisateurNom);
      }
    }

    // Maintenant, on peut assigner la tâche
    tacheImpl.assignerTache(projetId, sprintId, tacheId, utilisateurNom);
    vue.afficherTache(tacheImpl.getTache(projetId, sprintId, tacheId));
  }

  /**
   * Modifie le statut d’une tâche existante et met à jour son affichage. La modification est
   * déléguée à tacheImpl, qui effectue le changement du statut. Ensuite, la tâche mise à jour est
   * récupérée et affichée via la vue. Si la tâche est introuvable, tacheImpl lèvera une
   * IllegalArgumentException.
   *
   * @param projetId identifiant du projet
   * @param sprintId identifiant du sprint
   * @param tacheId identifiant de la tâche dont le statut doit être modifié
   * @param nouveauStatut nouveau statut à appliquer (ex. "À faire", "En cours", "Terminée")
   * @throws IllegalArgumentException si la tâche n’existe pas
   */
  @Override
  public void modifierStatutTache(
      String projetId, String sprintId, String tacheId, String nouveauStatut) {
    tacheImpl.changerStatut(projetId, sprintId, tacheId, nouveauStatut);
    vue.afficherTache(tacheImpl.getTache(projetId, sprintId, tacheId));
  }

  @Override
  public void supprimerTache(String projetId, String sprintId, String tacheId) {
    tacheImpl.supprimerTache(projetId, sprintId, tacheId);
    // Après suppression, on ré-affiche la liste des tâches du sprint pour feedback
    vue.afficherTaches(tacheImpl.getTachesParSprint(projetId, sprintId));
  }

  /* ==========
  Utilisateurs
  ========== */

  /**
   * Ajoute un nouvel utilisateur puis l'affiche.
   *
   * @param nom nom de l'utilisateur
   * @param role rôle de l'utilisateur
   * @throws IllegalArgumentException si un utilisateur portant déjà ce nom existe
   */
  @Override
  public void ajouterUtilisateur(String nom, String role) {
    boolean ajoute = utilisateurImpl.ajouterUtilisateur(new Utilisateur(nom, role));
    if (!ajoute) {
      // à toi de voir : lever une exception, ou juste ré-afficher l'utilisateur existant
      throw new IllegalArgumentException("Un utilisateur avec ce nom existe déjà: " + nom);
    }
    vue.afficherUtilisateur(utilisateurImpl.getUtilisateur(nom));
  }

  /**
   * Affiche les informations d'un utilisateur en fonction de son nom.
   *
   * @param nom nom de l'utilisateur
   */
  @Override
  public void afficherUtilisateur(String nom) {
    vue.afficherUtilisateur(utilisateurImpl.getUtilisateur(nom));
  }

  /**
   * Affiche l'ensemble des utilisateurs existants.
   * Si aucun utilisateur n'est enregistré, la vue reçoit null.
   */
  @Override
  public void afficherUtilisateurs() {
    // Si tu as une méthode afficherListeUtilisateurs(List<Utilisateur>) dans la Vue, utilise-la.
    // Ici on affiche un par un (au besoin, ajoute une méthode dédiée dans la Vue).
    List<Utilisateur> users = utilisateurImpl.getUtilisateurs();
    if (users == null || users.isEmpty()) {
      vue.afficherUtilisateur(null);
      return;
    }
    for (Utilisateur u : users) {
      vue.afficherUtilisateur(u);
    }
  }

  /* ==========
  Utilitaires / Menu / Statistiques
  ========== */

  /**
   * Affiche le menu principal de l'application Sprindo.
   */
  @Override
  public void afficherMenu() {
    vue.afficherMenu();
  }

  /**
   * Affiche les statistiques détaillées d'un projet :
   * nombre de sprints, nombre total de tâches et répartition par statut.
   *
   * @param projetId identifiant du projet
   * @throws IllegalArgumentException si le projet n'existe pas
   */
  @Override
  public void afficherStatistiques(String projetId) {
    Projet p = projetImpl.getProjet(projetId);
    if (p == null) {
      throw new IllegalArgumentException("Projet introuvable: " + projetId);
    }

    List<Sprint> sprints = sprintImpl.getSprintsParProjet(projetId);
    int nbSprints = sprints.size();

    // Compter les tâches totales & par statut
    int totalTaches = 0;
    Map<String, Integer> parStatut = new LinkedHashMap<>();
    for (Sprint s : sprints) {
      List<Tache> taches = tacheImpl.getTachesParSprint(projetId, s.getId());
      totalTaches += taches.size();
      for (Tache t : taches) {
        String statut = t.getStatut() == null ? "(sans statut)" : t.getStatut();
        parStatut.merge(statut, 1, Integer::sum);
      }
    }

    // On affiche via la Vue : comme on n’a pas de méthode dédiée,
    vue.afficherStatistiques(p, nbSprints, totalTaches, parStatut);
  }

  /**
   * Affiche les statistiques globales de tous les projets. Comptabilise le nombre total de projets,
   * sprints, tâches et utilisateurs.
   */
  @Override
  public void afficherStatistiquesGlobales() {
    List<Projet> projets = projetImpl.getProjets();
    List<Utilisateur> utilisateurs = utilisateurImpl.getUtilisateurs();

    int totalProjets = projets.size();
    int totalSprints = 0;
    int totalTaches = 0;

    for (Projet p : projets) {
      List<Sprint> sprints = sprintImpl.getSprintsParProjet(p.getId());
      totalSprints += sprints.size();
      for (Sprint s : sprints) {
        totalTaches += tacheImpl.getTachesParSprint(p.getId(), s.getId()).size();
      }
    }

    vue.afficherStatistiquesGlobales(totalProjets, totalSprints, totalTaches, utilisateurs.size());
  }

  /**
   * Affiche les statistiques détaillées d’un sprint spécifique.
   *
   * @param projetId identifiant du projet
   * @param sprintId identifiant du sprint
   * @throws IllegalArgumentException si le sprint est introuvable
   */
  @Override
  public void afficherStatistiquesSprint(String projetId, String sprintId) {
    Sprint sprint = sprintImpl.getSprint(projetId, sprintId);
    if (sprint == null) {
      throw new IllegalArgumentException("Sprint introuvable : " + sprintId);
    }

    List<Tache> taches = tacheImpl.getTachesParSprint(projetId, sprintId);
    int nbTaches = taches.size();

    // Développeurs actifs (distincts)
    Set<String> developpeurs = new HashSet<>();
    Map<String, Integer> parStatut = new LinkedHashMap<>();

    for (Tache t : taches) {
      if (t.getAssigneA() != null && !t.getAssigneA().trim().isEmpty()) {
        developpeurs.add(t.getAssigneA());
      }

      String statut =
          (t.getStatut() == null || t.getStatut().trim().isEmpty())
              ? "(sans statut)"
              : t.getStatut();

      parStatut.merge(statut, 1, Integer::sum);
    }

    vue.afficherStatistiquesSprint(sprint, nbTaches, developpeurs.size(), parStatut);
  }
}
