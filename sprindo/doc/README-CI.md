# SPRINDO – Documentation du CI/CD (Sprint 3)

## Image Maven + Java 21
Le pipeline utilise l’image Docker suivante :
- `maven:3.9.8-amazoncorretto-21`

---

## Exécution des jobs
Tous les jobs s’exécutent dans le dossier contenant le `pom.xml` :

```bash
cd sprindo
```

## Étapes de l'intégration CI/CD du Sprint 3

Le pipeline est organisé en plusieurs étapes 

- Analyse statique
- Compilation
- Tests unitaires
- Tests d’intégration
- Mutation test (PiTest)
- Construction
- Rapports
- Documentation
- Pages (GitLab Pages)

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
