# SPRINDO – Documentation du CI/CD (Sprint 3)

## Image Maven + Java 21
Le pipeline CI/CD s’exécute dans un environnement Docker standardisé afin de garantir la reproductibilité des builds.  
L’image utilisée est :

- `maven:3.9.8-amazoncorretto-21`

### Pourquoi cette image ?
- Elle fournit **Maven 3.9.8** pour la gestion du cycle de vie du projet (compilation, tests, packaging).
- Elle inclut **Amazon Corretto 21 (Java 21)**, une distribution LTS de Java, assurant compatibilité et stabilité.
- Elle permet d’éviter les différences de configuration locales entre développeurs et assure un environnement homogène dans le pipeline.

---

## Exécution des jobs
Tous les jobs du pipeline sont exécutés dans le répertoire racine du projet, là où se trouve le fichier `pom.xml`.  
Cela garantit que Maven peut accéder directement à la configuration du projet et aux dépendances.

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

---

## 8) GitLab Pages (JavaDoc)

**Job :** `pages`
- **Stage :** `pages`

**Commande exécutée :**
```bash
mkdir -p public
cp -R target/site/apidocs/* public/
```

**Artefacts générés :**
- `public/`

**Règles d’exécution :**
- S’exécute uniquement sur la branche `main`.

---

## Validation

- Le pipeline doit passer en **succès** pour que la Merge Request puisse être fusionnée.
- Les artefacts doivent être disponibles dans l’onglet **CI/CD vers Jobs et vers Artifacts**.
- La configuration est revue et validée par les pairs avant intégration dans `main`.
