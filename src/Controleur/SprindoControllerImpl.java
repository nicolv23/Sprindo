package Controleur;

import Modele.Projet;
import Modele.Sprint;
import Modele.Tache;
import Modele.Utilisateur;
import Modele.impl.*;
import Vue.SprindoVue;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;

public class SprindoControllerImpl implements SprindoController {

    private SprindoVue vue;
    private ProjetImpl projetImpl;
    private SprintImpl sprintImpl;
    private TacheImpl tacheImpl;
    private UtilisateurImpl utilisateurImpl;

    public SprindoControllerImpl(SprindoVue vue) {
        this.vue = vue;
        this.sprintImpl = new SprintImpl(new HashMap<>());
        this.tacheImpl = new TacheImpl(projetImpl, sprintImpl);
    }

    public void afficherMenu() {
        // Appelle la méthode de la vue pour afficher le menu
        if (vue != null) {
            vue.afficherMenu();
        } else {
            System.out.println("Erreur : la vue n'est pas initialisée.");
        }
    }

    public void afficherStatistiques(String projetId) {
        try {
            Projet projet = projetImpl.getProjet(projetId);
            if (projet == null) {
                System.out.println("⚠️ Projet introuvable pour l'ID : " + projetId);
                return;
            }

            // 1️⃣ Récupérer les sprints de ce projet
            List<Sprint> sprints = sprintImpl.getSprintsParProjet(projetId);
            int nbSprints = sprints.size();

            // 2️⃣ Compter les tâches dans tous les sprints
            int nbTaches = 0;
            int nbTachesTerminees = 0;
            for (Sprint s : sprints) {
                List<Tache> taches = tacheImpl.getTachesParSprint(projetId, s.getId());
                nbTaches += taches.size();
                for (Tache t : taches) {
                    if ("TERMINEE".equalsIgnoreCase(t.getStatut())) {
                        nbTachesTerminees++;
                    }
                }
            }

            // 3️⃣ Affichage simple
            System.out.println("📊 Statistiques pour le projet '" + projet.getNom() + "':");
            System.out.println("- Nombre de sprints : " + nbSprints);
            System.out.println("- Nombre total de tâches : " + nbTaches);
            System.out.println("- Tâches terminées : " + nbTachesTerminees);
            System.out.println("- Tâches en cours : " + (nbTaches - nbTachesTerminees));

        } catch (Exception e) {
            System.out.println("❌ Erreur lors de l'affichage des statistiques : " + e.getMessage());
        }
    }

    public void ajouterProjet(String id, String nom, String description) {
        try {
            // 1️⃣ Créer l'objet Projet avec les infos fournies
            Projet projet = new Projet(id, nom, description);

            // 2️⃣ Ajouter le projet via la classe ProjetImpl
            projetImpl.ajouterProjet(projet);

            // 3️⃣ Message de confirmation
            System.out.println("✅ Projet '" + nom + "' ajouté avec succès !");
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("❌ Erreur inattendue lors de l'ajout du projet : " + e.getMessage());
        }
    }

    public void afficherProjet(String id) {
        try {
            // 1️⃣ Récupérer le projet
            Projet projet = projetImpl.getProjet(id);

            // 2️⃣ Vérifier s'il existe
            if (projet != null) {
                vue.afficherProjet(projet);
            } else {
                System.out.println("⚠️ Aucun projet trouvé avec l'ID : " + id);
            }
        } catch (Exception e) {
            System.out.println("❌ Erreur lors de l'affichage du projet : " + e.getMessage());
        }
    }

    public void afficherProjets() {
        try {
            // 1️⃣ Récupérer tous les projets
            List<Projet> projets = projetImpl.getProjets();

            // 2️⃣ Vérifier si la liste est vide
            if (projets.isEmpty()) {
                System.out.println("⚠️ Aucun projet disponible.");
            } else {
                System.out.println("📁 Liste des projets :");
                for (Projet p : projets) {
                    vue.afficherProjet(p);
                }
            }
        } catch (Exception e) {
            System.out.println("❌ Erreur lors de l'affichage des projets : " + e.getMessage());
        }
    }

    public void ajouterSprint(String projetId, String sprintId, int numero, String objectif,
                              LocalDate dateDebut, LocalDate dateFin) {
        try {
            Sprint sprint = new Sprint(sprintId, numero, objectif, dateDebut, dateFin);
            sprintImpl.ajouterSprint(projetId, sprint);

            System.out.println("Sprint '" + sprintId + "' ajouté avec succès au projet " + projetId);
        } catch (Exception e) {
            System.out.println("Erreur lors de l'ajout du sprint : " + e.getMessage());
        }
    }

    public void afficherSprint(String projetId, String sprintId) {
        try {
            Sprint sprintTrouve = sprintImpl.getSprint(projetId, sprintId);

            if (sprintTrouve != null) {
                vue.afficherSprint(sprintTrouve);
            } else {
                System.out.println("Aucun sprint trouvé pour le projet " + projetId + " avec l'ID " + sprintId);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur dans les paramètres : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Erreur inattendue lors de l'affichage du sprint : " + e.getMessage());
        }
    }


    public void afficherSprints(String projetId) {
        try {
            List<Sprint> sprints = sprintImpl.getSprintsParProjet(projetId);

            if (sprints.isEmpty()) {
                System.out.println("Aucun sprint trouvé pour ce projet.");
            } else {
                System.out.println("==== Liste des sprints pour le projet " + projetId + " ====");
                for (Sprint sprint : sprints) {
                    vue.afficherSprint(sprint);
                }
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur dans les paramètres : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Erreur lors de l'affichage des sprints : " + e.getMessage());
        }
    }

    public void ajouterTache(String projetId, String sprintId,
                             String tacheId, String titre, String description,
                             String statut, String assigneA) {
        try {
            Tache t = new Tache(tacheId, titre, description, statut, assigneA);
            tacheImpl.ajouterTache(projetId, sprintId, t);
            System.out.print(" Tâche '" + titre + "' créée avec succès !\n");
        } catch (Exception e) {
            System.out.print(" Erreur lors de la création de la tâche : " + e.getMessage() + "\n");
        }
    }

    public void afficherTache(String projetId, String sprintId, String tacheId) {
        try {
            Tache t = tacheImpl.getTache(projetId, sprintId, tacheId);
            if (t != null) {
                vue.afficherTache(t);
            } else {
                System.out.print(" Tâche introuvable : " + tacheId + "\n");
            }
        } catch (Exception e) {
            System.out.print(" Erreur lors de l'affichage de la tâche : " + e.getMessage() + "\n");
        }
    }

    public void afficherTaches(String projetId, String sprintId) {
        try {
            List<Tache> taches = tacheImpl.getTachesParSprint(projetId, sprintId);
            System.out.print("=== Tâches du sprint " + sprintId + " (projet " + projetId + ") ===\n");
            vue.afficherTaches(taches);
        } catch (Exception e) {
            System.out.print(" Erreur lors de l'affichage des tâches : " + e.getMessage() + "\n");
        }
    }

    public void assignerTache(String projetId, String sprintId, String tacheId, String utilisateurNom) {
        try {
            tacheImpl.assignerTache(projetId, sprintId, tacheId, utilisateurNom);
            System.out.print(" Tâche " + tacheId + " assignée à " + utilisateurNom + " avec succès !\n");
        } catch (Exception e) {
            System.out.print(" Erreur lors de l'assignation : " + e.getMessage() + "\n");
        }
    }

    public void modifierStatutTache(String projetId, String sprintId, String tacheId, String nouveauStatut) {
        try {
            tacheImpl.changerStatut(projetId, sprintId, tacheId, nouveauStatut);
            System.out.print(" Statut de la tâche " + tacheId + " modifié vers '" + nouveauStatut + "' !\n");
        } catch (Exception e) {
            System.out.print(" Erreur lors de la modification du statut : " + e.getMessage() + "\n");
        }
    }

    public void supprimerTache(String projetId, String sprintId, String tacheId) {
        try {
            // Vérifier que la tâche existe avant de la supprimer
            Tache t = tacheImpl.getTache(projetId, sprintId, tacheId);
            if (t == null) {
                System.out.print(" Tâche introuvable : " + tacheId + "\n");
                return;
            }

            tacheImpl.supprimerTache(projetId, sprintId, tacheId);
            System.out.print(" Tâche " + tacheId + " supprimée avec succès !\n");
        } catch (Exception e) {
            System.out.print(" Erreur lors de la suppression : " + e.getMessage() + "\n");
        }
    }

@Override
 public void ajouterUtilisateur(String nom, String role) {
    try {
        // 1 Créer un nouvel utilisateur avec le nom et le rôle
        Utilisateur utilisateur = new Utilisateur(nom, role);
        
        // 2 Ajouter l'utilisateur via la classe UtilisateurImpl
        utilisateurImpl.ajouterUtilisateur(utilisateur);
        
        // 3️ Message de confirmation
        System.out.println("Utilisateur '" + nom + "' ajouté avec succès !");
    } catch (IllegalArgumentException e) {
        System.out.println("Erreur : " + e.getMessage());
    } catch (Exception e) {
        System.out.println("Erreur inattendue lors de l'ajout de l'utilisateur : " + e.getMessage());
    }
 }

@Override
 public void afficherUtilisateur(String nom) {
    try {
        // 1 Récupérer l'utilisateur par son nom
        Utilisateur utilisateur = utilisateurImpl.getUtilisateur(nom);
        
        // 2️ Vérifier s'il existe
        if (utilisateur != null) {
            vue.afficherUtilisateur(utilisateur);
        } else {
            System.out.println("Aucun utilisateur trouvé avec le nom : " + nom);
        }
    } catch (Exception e) {
        System.out.println("Erreur lors de l'affichage de l'utilisateur : " + e.getMessage());
    }
 }

@Override
 public void afficherUtilisateurs() {
    try {
        // 1️ Récupérer tous les utilisateurs
        List<Utilisateur> utilisateurs = utilisateurImpl.getUtilisateurs();
        
        // 2️ Vérifier si la liste est vide
        if (utilisateurs.isEmpty()) {
            System.out.println("Aucun utilisateur disponible.");
        } else {
            System.out.println("Liste des utilisateurs :");
            for (Utilisateur u : utilisateurs) {
                vue.afficherUtilisateur(u);
            }
        }
    } catch (Exception e) {
        System.out.println("Erreur lors de l'affichage des utilisateurs : " + e.getMessage());
    }
 }

}