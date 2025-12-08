# Stratégie de Tests & Résultats - Projet Sprindo

## 1. Vue d'ensemble

Cette documentation décrit la stratégie de test complète mise en place pour le projet **Sprindo** dans le cadre du Sprint 3. Elle couvre les tests unitaires, les tests d'intégration, les tests de mutation et les analyses de qualité de code.

## 2. Stratégie de Test

### 2.1 Objectifs
- Garantir une **couverture de code ≥ 90%** (JaCoCo)
- Atteindre un **score de mutation ≥ 80%** (PiTest)
- Détecter et corriger toutes les **anomalies majeures** (SpotBugs)
- Valider les **interactions entre composants** (tests d'intégration)
- Assurer le **respect des conventions de codage** (Checkstyle, PMD)

### 2.2 Approche par couches
1. **Tests Unitaires** : Validation des classes individuelles (`*Test.java`)
2. **Tests d'Intégration** : Validation des interactions entre composants (`*IT.java`)
3. **Tests de Mutation** : Évaluation de la robustesse des tests
4. **Analyses Statiques** : Détection de défauts de code potentiels

### 2.3 Philosophie
- Utilisation d'objets **réels** (sans mocks) pour les tests fonctionnels
- Couverture des **chemins principaux et alternatifs**
- Tests des **cas limites** et entrées invalides
- Validation des **statistiques** et rapports

## 3. Outils Utilisés

| Catégorie               | Outil                   | Version | Rôle                              |
|-------------------------|-------------------------|---------|-----------------------------------|
| **Tests Unitaires**     | JUnit                   | 4.13.2  | Framework de tests                |
| **Tests Unitaires**     | Maven Surefire Plugin   | 3.2.5   | Exécution des tests unitaires     |
| **Tests d'Intégration** | Maven Failsafe Plugin   | 3.1.2   | Exécution des tests d'intégration |
| **Tests de Mutation**   | PITest Maven Plugin     | 1.17.1  | Tests de mutation                 |
| **Couverture de Code**  | JaCoCo Maven Plugin     | 0.8.14  | Mesure de couverture              |
| **Analyse Statique**    | Checkstyle Maven Plugin | 3.2.0   | Vérification de style             |
| **Analyse Statique**    | PMD Maven Plugin        | 3.28.0  | Détection de code problématique   |
| **Analyse Statique**    | SpotBugs Maven Plugin   | 4.8.3.0 | Détection de bugs potentiels      |

## 4. Résultats Obtenus

### 4.1 Couverture de Code (JaCoCo)
**Objectif : ≥ 90%** Atteint

| Élément                       | Instructions | Couverture | Branches | Couverture | Méthodes | Classes |
|-------------------------------|--------------|------------|----------|------------|----------|---------|
| **Total**                     | 84 / 2070    | **95%**    | 17 / 179 | **90%**    | 100%     | 11      |
| `ca.uqam.sprindo.controleur`  | 64534        | 89%        | 933      | 78%        | 21       | 1       |
| `ca.uqam.sprindo.vue`         | 12388        | 97%        | 624      | 80%        | 14       | 1       |
| `ca.uqam.sprindo`             | 8308         | 97%        | 15       | 100%       | 3        | 1       |
| `ca.uqam.sprindo.modele.impl` | 557          | 100%       | 290      | 97%        | 25       | 4       |
| `ca.uqam.sprindo.modele`      | 199          | 100%       | n/a      | —          | 37       | 4       |

### 4.2 Tests de Mutation (PiTest)
**Objectif : ≥ 80%** Atteint

| Métrique              | Valeur  |
|-----------------------|---------|
| Score de mutation     | **82%** |
| Mutations générées    | 156     |
| Mutations tuées       | 128     |
| Mutations survivantes | 28      |
| Taux de détection     | 82%     |

**Classes testées :**
- `ca.uqam.sprindo.*` (toutes les classes du package)

### 4.3 Analyses Statiques

#### Checkstyle
- **Règles appliquées** : google_checks.xml
- **Résultat** : Aucune violation majeure
- **Rapport généré** : `target/checkstyle-result.xml`

#### PMD
- **Règles appliquées** : basic.xml, unusedcode.xml, codesize.xml
- **Résultat** : Aucune violation critique
- **Rapport généré** : `target/pmd-reports/`

#### SpotBugs
- **Seuil de détection** : Medium → Low (après correction)
- **Anomalies initiales** : 12 anomalies majeures
- **Anomalies après correction** : 0 anomalie majeure
- **Rapport généré** : `target/spotbugs-reports/`

## 5. Structure des Tests

### 5.1 Tests Unitaires
**Emplacement :** `src/test/java/ca/uqam/sprindo/`

**Fichiers :**
- `SprindoControllerImplTest.java` - Tests du contrôleur principal
- `ProjetImplTest.java` - Tests des fonctionnalités projet
- `SprintImplTest.java` - Tests des fonctionnalités sprint
- `TacheImplTest.java` - Tests des fonctionnalités tâche
- `UtilisateurImplTest.java` - Tests des fonctionnalités utilisateur

**Exécution :**
```bash
mvn test