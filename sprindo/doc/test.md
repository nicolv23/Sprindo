# Tests unitaires du projet Sprindo

## 1. Stratégie de test

La stratégie de test adoptée pour le projet **Sprindo** vise à garantir :

- La **fiabilité** et le **fonctionnement correct** des fonctionnalités principales.
- La **robustesse** face aux entrées invalides ou nulles.
- La **cohérence des interactions** entre le contrôleur (`SprindoControllerImpl`) et les composants métier (`ProjetImpl`, `SprintImpl`, `TacheImpl`, `UtilisateurImpl`) ainsi que la vue (`SprindoVue`).

Tous les tests sont réalisés sur des objets réels, **sans utiliser Mockito**, afin de vérifier le **comportement concret** des méthodes.

---

## 2. Structure des tests

Le projet contient deux ensembles principaux de tests unitaires :

1. **SprindoControllerImplTest**
    - Tests des méthodes du contrôleur :
        - Ajout et affichage de projets
        - Ajout et gestion de sprints et tâches
        - Statistiques globales et par sprint
        - Vérification de l’état interne après chaque opération

2. **SprintImplTest / ProjetImplTest / TacheImplTest**
    - Tests de la logique métier :
        - Ajout, récupération et suppression d’éléments
        - Gestion des doublons et des entrées invalides
        - Calcul et mise à jour des statistiques

---

## 3. Outils de test (en accord avec le POM)

| Outil                           | Usage                           |
|---------------------------------|---------------------------------|
| **JUnit 4.13.2**                | Framework de tests unitaires    |
| **JaCoCo Maven Plugin 0.8.14**  | Mesure de la couverture de code |
| **Maven Surefire Plugin 3.2.5** | Exécution des tests unitaires   |
| **Maven Compiler Plugin 3.8.1** | Compilation Java 25             |

---

## 4. Objectifs de couverture

- **Couverture des instructions** : ≥ 70 %
- **Couverture des branches** : ≥ 70 %
- **Tests des méthodes critiques** : toutes les méthodes publiques du contrôleur et des classes métier
- **Tests dédiés aux statistiques** : `afficherStatistiquesSprint`, `afficherStatistiquesGlobales`, `afficherStatistiques`

---

## 5. Cas de tests dédiés aux statistiques (sans Mockito)

Exemples de tests unitaires sur objets réels :

```java
@Test
public void testAfficherStatistiquesSprint() {
    ProjetImpl projetImpl = new ProjetImpl();
    projetImpl.ajouterProjet(new Projet("p1", "Projet Test", "Desc"));
    
    SprintImpl sprintImpl = new SprintImpl();
    sprintImpl.ajouterSprint("p1", new Sprint("s1", 1, "Objectif", null, null));
    
    SprindoVue vue = new SprindoVue();
    SprindoControllerImpl controller = new SprindoControllerImpl(vue, projetImpl, sprintImpl, new TacheImpl(), new UtilisateurImpl());

    controller.afficherStatistiquesSprint("p1", "s1");

    assertEquals(1, sprintImpl.getSprints("p1").size());
}

@Test
public void testAfficherStatistiquesGlobales() {
    ProjetImpl projetImpl = new ProjetImpl();
    projetImpl.ajouterProjet(new Projet("p1", "Projet A", "Desc A"));
    projetImpl.ajouterProjet(new Projet("p2", "Projet B", "Desc B"));

    SprindoControllerImpl controller = new SprindoControllerImpl(new SprindoVue(), projetImpl, new SprintImpl(), new TacheImpl(), new UtilisateurImpl());

    controller.afficherStatistiquesGlobales();

    assertEquals(2, projetImpl.getProjets().size());
}
