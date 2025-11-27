# SPRINDO – Documentation du CI/CD (Sprint 3)

## Objectif
Ce pipeline CI/CD automatise l’intégration et la livraison du projet **SPRINDO**.  
Il garantit la qualité du code, l’exécution des tests (unitaires, intégration, mutation), la génération des rapports 
et la publication de la documentation JavaDoc sur **GitLab Pages**.
L’objectif est de fournir un processus reproductible, transparent et validé par l’équipe 
afin d’assurer la qualité logicielle et la continuité des livraisons.

---

## Image Maven + Java 21
Le pipeline s’exécute dans un environnement Docker standardisé afin de garantir la reproductibilité des builds.  
L’image utilisée est :

- `maven:3.9.8-amazoncorretto-21`

### Pourquoi cette image ?
- Cette image fournit **Maven 3.9.8** pour la gestion du cycle de vie du projet (analyse, compilation, tests, packaging...).
- Inclut **Amazon Corretto 21 (Java 21)**, une distribution LTS de Java, stable et sécurisée.
- Assure un environnement homogène et reproductible, évitant les différences locales entre développeurs.
- Permet d’exécuter les jobs CI/CD dans un environnement identique à celui utilisé par l’équipe en local.

---

## Répertoire d’exécution
Tous les jobs sont exécutés dans le répertoire du projet contenant le `pom.xml` :

```bash
cd sprindo
```

---

## Étapes de l'intégration CI/CD du Sprint 3

Le pipeline est organisé en plusieurs étapes 

| Étape                  | Description                                               | Jobs associés                                                                |
|------------------------|-----------------------------------------------------------|------------------------------------------------------------------------------|
| Analyse statique       | Vérifie la qualité et la conformité du code               | analyse-statique-checkstyle, analyse-statique-pmd, analyse-statique-spotbugs |
| Compilation            | Compile le projet Java                                    | compilation                                                                  |
| Tests unitaires        | Exécute les tests unitaires avec Surefire                 | unit-test                                                                    |
| Tests d’intégration    | Valide l’intégration des modules avec Failsafe            | integration-test                                                             |
| Mutation test (PiTest) | Évalue la robustesse des tests via mutations              | mutation-test                                                                |
| Construction           | Génère le JAR final exécutable avec dépendances (Shade)   | construction                                                                 |
| Rapports               | Collecte et génère les rapports de tests et de couverture | rapports-tests, rapports-couverture, documentation                           |
| Documentation          | Génère la JavaDoc du projet                               | documentation                                                                |
| Pages (GitLab Pages)   | Publie automatiquement la JavaDoc sur GitLab Pages        | pages                                                                        |

---

## 1) Analyse statique
**Jobs exécutés :**
- `analyse-statique-checkstyle` → Vérifie le style du code.
- `analyse-statique-pmd` → Détecte les problèmes potentiels.
- `analyse-statique-spotbugs` → Analyse les bugs possibles.

**Artefacts générés :**
- `target/checkstyle-result.xml`
- `target/pmd.xml`
- `target/spotbugsXml.xml`

Ces rapports permettent de détecter rapidement les problèmes de qualité avant la compilation et les tests.

---

## 2) Compilation

**Job :** `compilation`
- **Stage :** `compilation`

**Commande exécutée :**
```bash
mvn -B compile -Dcheckstyle.skip=true
```

**Artefacts générés :**
- `target/classes/`

**Règles d’exécution :**
- S’exécute sur toutes les branches sauf `main` (protégée).
- S’exécute aussi lors des **Merge Requests** vers `main`.

---

## 3) Tests unitaires

**Job :** `unit-test`
- **Stage :** `unit-test`

**Commande exécutée :**
```bash
mvn -B test -Dcheckstyle.skip=true
```

**Artefacts générés :**
- `target/surefire-reports/`

**Rapports JUnit :**
- `target/surefire-reports/*.xml`

Ces tests valident le bon fonctionnement des classes critiques et garantissent une couverture minimale.

---

## 4) Tests d’intégration

**Job :** `integration-test`
- **Stage :** `integration-test`

**Commande exécutée :**
```bash
mvn -B verify -DskipUnitTests
```

**Artefacts générés :**
- `target/failsafe-reports/`

**Rapports JUnit :**
- `target/failsafe-reports/*.xml`

Ces tests valident l’intégration des différents modules et leur interaction correcte.

---

## 5) Mutation test (PIT)

**Job :** `mutation-test`
- **Stage :** `mutation-test`

**Commande exécutée :**
```bash
mvn -B org.pitest:pitest-maven:mutationCoverage
```

**Artefacts générés :**
- `target/pit-reports/`

Les tests de mutation permettent de vérifier la robustesse des tests unitaires 
en introduisant des modifications artificielles dans le code.

---

## 6) Construction

**Job :** `construction`
- **Stage :** `construction`

**Commande exécutée :**
```bash
mvn -B clean package -DskipTests -Dcheckstyle.skip=true
```

**Artefacts générés :**
- `target/*.jar`

Ce JAR inclut toutes les dépendances nécessaires pour exécuter l’application.

---

## 7) Rapports

**Jobs exécutés :**
- `rapports-tests` : Collecte des rapports de tests
- `rapports-couverture` : Génère le rapport Jacoco
- `documentation` : Génère la Javadoc

**Artefacts générés :**
- `target/surefire-reports/`
- `target/failsafe-reports/`
- `target/site/jacoco/`
- `target/site/apidocs/`

Ces rapports permettent de suivre la qualité du code et la couverture des tests.

---

## 8) GitLab Pages (JavaDoc)

**Job :** `pages`
- **Stage :** `pages`

**Commande exécutée :**
```
mkdir -p public
cp -R target/site/apidocs/* public/
```

**Artefacts générés :**
- `public/`

**Règles d’exécution :**
- S’exécute uniquement sur la branche `main`.

La documentation JavaDoc est publiée automatiquement sur GitLab Pages.

---

## 9) Règles d’exécution globales

**Principes appliqués à l’ensemble du pipeline :**
- Les jobs s’exécutent sur toutes les branches sauf `main` (protégée).
- Les jobs s’exécutent également lors des **Merge Requests** vers `main`.
- Le job `pages` est limité à la branche `main` afin d’éviter des publications non validées.
- Les artefacts générés par chaque job sont conservés et accessibles dans l’onglet **CI/CD → Jobs → Artifacts**.

---

## 10) Artefacts et rapports

**Résumé des artefacts produits par chaque étape :**

| Étape                  | Artefacts principaux                                                       |
|------------------------|----------------------------------------------------------------------------|
| Analyse statique       | `target/checkstyle-result.xml`, `target/pmd.xml`, `target/spotbugsXml.xml` |
| Compilation            | `target/classes/`                                                          |
| Tests unitaires        | `target/surefire-reports/` (rapports JUnit XML)                            |
| Tests d’intégration    | `target/failsafe-reports/` (rapports JUnit XML)                            |
| Mutation test (PiTest) | `target/pit-reports/`                                                      |
| Construction           | `target/*-shaded.jar`                                                      |
| Rapports couverture    | `target/site/jacoco/` (rapport JaCoCo HTML, XML, CSV)                      |
| Documentation          | `target/site/apidocs/` (JavaDoc générée)                                   |
| Pages                  | `public/` (JavaDoc publiée sur GitLab Pages)                               |

---

## 11) Validation et qualité

- Le pipeline doit passer en **succès** pour que la Merge Request puisse être fusionnée.  
  Cela inclut la réussite de toutes les étapes : analyse statique, compilation, tests unitaires, tests d’intégration, mutation tests, construction et génération des rapports.
- Les seuils de couverture JaCoCo sont configurés à **90% minimum** sur les lignes et les branches.
    - **Instructions ≥ 90%** : garantit que la majorité du code est exécuté par les tests.
    - **Branches ≥ 90%** : assure que les conditions et alternatives logiques sont correctement testées.
- Les rapports PiTest permettent de vérifier la robustesse des tests unitaires.
    - Un taux de survie des mutations trop élevé indique des tests insuffisants.
    - L’objectif est de maintenir un **mutation score ≥ 80%** pour valider la qualité des tests.
- Les résultats des jobs sont revus et validés par les pairs avant intégration dans `main`.
    - Chaque Merge Request doit être accompagnée d’une revue de code.
    - Les artefacts générés (rapports XML/HTML) doivent être consultés pour confirmer la qualité.
    - Les erreurs ou seuils non atteints bloquent la fusion.

---

## 12) Bonnes pratiques d’utilisation

- Lancer `mvn clean verify` en local avant de pousser du code pour détecter les erreurs de compilation, de style et de tests.
- Sur les branches de feature :
    - Vérifier que les jobs d’analyse statique (Checkstyle, PMD, SpotBugs) passent sans erreur.
    - S’assurer que les tests unitaires couvrent les nouvelles fonctionnalités.
- Sur les merge requests :
    - Confirmer que le pipeline complet s’exécute sans échec.
    - Vérifier les rapports JaCoCo et PiTest pour garantir la couverture et la robustesse des tests.
- Sur la branche `main` :
    - La documentation JavaDoc est automatiquement publiée sur GitLab Pages.
    - Les commits doivent être propres et validés par revue de code.
- Toujours écrire des tests pour chaque nouvelle fonctionnalité ou correction de bug.
- Respecter les conventions de code afin d’éviter les erreurs détectées par Checkstyle et PMD.

---

## 13) Accès aux résultats

- **Rapports JaCoCo** : disponibles dans `target/site/jacoco/index.html`.
    - Contient la couverture par package, classe et méthode.
    - Permet d’identifier les zones non couvertes par les tests.
- **Rapports PiTest** : disponibles dans `target/pit-reports/index.html`.
    - Fournit le taux de survie des mutations et les classes concernées.
    - Permet de renforcer les tests unitaires en ajoutant des assertions manquantes.
- **Rapports Surefire et Failsafe** :
    - `target/surefire-reports/` pour les tests unitaires.
    - `target/failsafe-reports/` pour les tests d’intégration.
    - Utilisés pour analyser les résultats JUnit XML.
- **JavaDoc publiée** : accessible via GitLab Pages à l’adresse :
    - `https://gitlab.info.uqam.ca/lazarte_vela.nicolas_david/inf2050-a2025.git`
    - Permet de consulter la documentation des classes et méthodes directement en ligne.

---

## 14) Améliorations futures

- Intégration de **SonarQube** pour une analyse de qualité plus poussée :
    - Détection des duplications de code, complexité cyclomatique, dette technique.
    - Rapports centralisés accessibles via une interface web.
- Ajout de **tests end-to-end** automatisés :
    - Vérifier le comportement global de l’application dans un environnement proche de la production.
    - Utiliser des frameworks comme Selenium ou Cypress.
- Déploiement automatique du JAR sur un environnement de staging :
    - Permet de tester l’application packagée avant la mise en production.
    - Intégration possible avec Docker ou Kubernetes.
- Mise en place de notifications CI/CD (Slack, email) :
    - Informer l’équipe en temps réel des résultats du pipeline.
    - Alerter en cas d’échec ou de seuils non atteints.
- Ajout d’un monitoring des performances des tests pour détecter les régressions de temps d’exécution.
- Automatisation de la mise à jour des dépendances Maven avec des outils comme Dependabot ou Renovate.
---