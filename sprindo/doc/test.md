# Tests unitaires du projet Sprindo

## 1. Stratégie de test

La stratégie de test adoptée pour le projet **Sprindo** vise à garantir :

- La **fiabilité** et le **fonctionnement correct** des fonctionnalités principales.
- La **robustesse** face aux entrées invalides ou nulles.
- La **cohérence des interactions** entre le contrôleur (`SprindoControllerImpl`) et les composants métier (`ProjetImpl`, `SprintImpl`, `TacheImpl`, `UtilisateurImpl`) ainsi que la vue (`SprindoVue`).
- La **traçabilité des comportements attendus**, notamment pour les modules de statistiques.

Tous les tests sont réalisés sur des objets réels, **sans utiliser Mockito**, afin de vérifier le **comportement concret** des méthodes.

---

## 2. Structure des tests

Les tests sont organisés selon l’arborescence Maven standard :

- Répertoire : `src/test/java`
- Organisation : un fichier de test par classe métier ou contrôleur
- Conventions : nommage en `NomClasseTest.java`, regroupement par fonctionnalité

Principaux fichiers de test :

- `SprindoControllerImplTest` : tests des opérations globales et des statistiques
- `ProjetImplTest`, `SprintImplTest`, `TacheImplTest`, `UtilisateurImplTest` : tests de la logique métier

---

## 3. Outils utilisés

| Outil                           | Usage                           |
|---------------------------------|---------------------------------|
| **JUnit 4.13.2**                | Framework de tests unitaires    |
| **JaCoCo Maven Plugin 0.8.14**  | Mesure de la couverture de code |
| **Maven Surefire Plugin 3.2.5** | Exécution des tests unitaires   |
| **Maven Compiler Plugin 3.8.1** | Compilation Java 25             |

---

## 4. Objectifs de couverture

- **Instructions couvertes** : ≥ 70 %
- **Branches couvertes** : ≥ 70 %
- **Méthodes critiques** : toutes les méthodes publiques du contrôleur et des classes métier
- **Statistiques** : couverture complète des méthodes `afficherStatistiquesGlobales`, `afficherStatistiquesSprint`, `afficherStatistiques`

---

## 5. Résultats de couverture JaCoCo

| Élément                        | Instructions | Couverture | Branches | Couverture | Méthodes | Classes |
|-------------------------------|--------------|------------|----------|------------|----------|---------|
| **Total**                     | 84 / 2070    | 95 %       | 17 / 179 | 90 %       | 100 %    | 11      |
| `ca.uqam.sprindo.controleur`  | 64534        | 89 %       | 933      | 78 %       | 21       | 1       |
| `ca.uqam.sprindo.vue`         | 12388        | 97 %       | 624      | 80 %       | 14       | 1       |
| `ca.uqam.sprindo`             | 8308         | 97 %       | 15       | 100 %      | 3        | 1       |
| `ca.uqam.sprindo.modele.impl`| 557          | 100 %      | 290      | 97 %       | 25       | 4       |
| `ca.uqam.sprindo.modele`     | 199          | 100 %      | n/a      | —          | 37       | 4       |

### Interprétation

- Les modules `modele` et `modele.impl` atteignent une couverture **totale**, ce qui garantit la fiabilité de la logique métier.
- Le contrôleur présente une couverture élevée mais perfectible sur les branches conditionnelles.
- Les vues sont bien couvertes, ce qui permet de valider les interactions avec l’interface.
- Les statistiques sont bien testées, avec des cas variés et réalistes.

---

## 6. Cas de tests dédiés aux statistiques

Les tests couvrent :

- Statistiques globales sur les projets
- Statistiques par sprint
- Projets sans sprint
- Sprints sans tâche
- Tâches avec statuts homogènes ou variés
- Utilisateurs multiples

Tous les tests sont réalisés sur des objets réels, sans mocks, pour garantir la validité fonctionnelle.

Exemples : voir `StatistiquesTest.java`

---

## 7. Documentation complémentaire

- [Documentation officielle JaCoCo](https://www.jacoco.org/jacoco/trunk/doc/)
