# Récits Utilisateurs Complétés (Sprint 3)

## Itération 26 : Créer le fichier .gitlab-ci.yml

Le récit utilisateur est considéré comme terminé lorsque :

- Le fichier .gitlab-ci.yml a été créé à la racine du dépôt GitLab
- Le fichier contient tous les stages requis : analyse statique, compilation, unit-test, integration-test, mutation-test, construction, rapports, documentation, pages
- Le pipeline s'exécute sans erreur dans GitLab CI/CD
- Un pipeline est déclenché automatiquement lors d'un push sur une branche
- La configuration est validée par au moins un autre membre de l'équipe
- Le fichier est commité et poussé sur la branche principale du projet
- La documentation associée a été mise à jour

---

## Itération 27 : Configurer l'image Docker de Maven et Java

Le récit utilisateur est considéré comme terminé lorsque :

- L'image Docker maven:3.9.8-amazoncorretto-21 est spécifiée dans le fichier .gitlab-ci.yml
- Tous les jobs du pipeline utilisent la même image Docker
- Le pipeline démarre correctement sans erreur d'environnement
- La commande java -version dans le pipeline confirme l'utilisation de Java 21
- La commande mvn -version dans le pipeline confirme l'utilisation de Maven 3.9.8
- La configuration est documentée dans le fichier README-CI.md
- Le fonctionnement est validé par l'équipe

---

## Itération 28 : Protéger la branche main

Le récit utilisateur est considéré comme terminé lorsque :

- La branche main est configurée comme protégée dans les paramètres GitLab du projet
- Aucun git push direct sur la branche main n'est accepté
- Les modifications vers main passent obligatoirement par une Merge Request
- Le pipeline CI/CD se déclenche automatiquement lors d'une Merge Request vers main
- La configuration de protection est documentée dans README-CI.md
- Le paramétrage est validé par au moins un autre administrateur du projet
- Les règles de protection sont testées et fonctionnelles

---

## Itération 29 : Déclencher automatiquement le pipeline sur push hors de la main

Le récit utilisateur est considéré comme terminé lorsque :

- Un pipeline est automatiquement déclenché à chaque push sur une branche autre que main
- Le pipeline apparaît dans l'onglet "CI/CD → Pipelines" de GitLab
- Aucune intervention manuelle n'est nécessaire pour lancer le pipeline
- Le comportement est confirmé par au moins deux tests de push sur des branches différentes
- La configuration est documentée dans README-CI.md
- Le fonctionnement est validé par l'équipe

---

## Itération 30 : Déclencher automatiquement le pipeline sur Merge Request vers la branche main

Le récit utilisateur est considéré comme terminé lorsque :

- Un pipeline est automatiquement déclenché lors de la création d'une Merge Request vers main
- Le pipeline est visible directement dans l'onglet de la Merge Request
- Le statut CI ("passed"/"failed") est affiché sur la Merge Request
- Tous les stages du pipeline sont exécutés lors de la Merge Request
- Le comportement est testé avec au moins une Merge Request réelle
- La configuration est documentée dans README-CI.md
- Le fonctionnement est validé par l'équipe

---

## Itération 31 : Ajouter toutes les jobs de compilation du projet

Le récit utilisateur est considéré comme terminé lorsque :

- Un job compilation est défini dans .gitlab-ci.yml
- Le job utilise l'image Docker maven:3.9.8-amazoncorretto-21
- La commande mvn compile s'exécute sans erreur dans le pipeline
- Les artefacts compilés sont générés dans le dossier target/
- Le job est exécuté dans le stage approprié du pipeline
- Les artefacts sont conservés comme artifacts GitLab
- La configuration est documentée dans README-CI.md
- Le job est validé par l'équipe

---

## Itération 32 : Construire le JAR final

Le récit utilisateur est considéré comme terminé lorsque :

- Un job construction est défini dans .gitlab-ci.yml pour construire le JAR
- La commande mvn package s'exécute sans erreur dans le pipeline
- Le JAR final est généré dans target/sprindo-1.0-SNAPSHOT.jar
- Le plugin Maven Shade est configuré pour inclure toutes les dépendances
- Le JAR est exécutable avec la classe principale correctement définie
- Le JAR est conservé comme artifact GitLab
- La configuration est documentée dans README-CI.md
- Le JAR est testé localement et fonctionnel

---

## Itération 33 : Configurer le plugin Checkstyle

Le récit utilisateur est considéré comme terminé lorsque :

- Le plugin maven-checkstyle-plugin est configuré dans pom.xml
- Le plugin utilise le fichier de règles google_checks.xml
- La commande mvn checkstyle:check s'exécute sans erreur
- Le build échoue en cas de violations majeures (failsOnError = true)
- Un rapport Checkstyle est généré dans target/checkstyle-result.xml
- Le plugin s'exécute automatiquement à la phase validate
- La configuration est documentée dans README-CI.md
- Le fonctionnement est validé par l'équipe

---

## Itération 34 : Configurer le plugin PMD

Le récit utilisateur est considéré comme terminé lorsque :

- Le plugin maven-pmd-plugin est configuré dans pom.xml
- Les règles de base sont appliquées : basic.xml, unusedcode.xml, codesize.xml
- La commande mvn pmd:pmd pmd:check s'exécute sans erreur
- Un rapport PMD est généré dans target/pmd-reports/
- Les violations critiques font échouer la construction
- Le plugin s'exécute automatiquement à la phase verify
- La configuration est documentée dans README-CI.md
- Le fonctionnement est validé par l'équipe

---

## Itération 35 : Configurer le plugin SpotBugs

Le récit utilisateur est considéré comme terminé lorsque :

- Le plugin spotbugs-maven-plugin est configuré dans pom.xml
- Le seuil de détection est configuré à Medium
- Les rapports HTML et XML sont générés dans target/spotbugs-reports/
- La commande mvn spotbugs:spotbugs spotbugs:check s'exécute sans erreur
- Les anomalies majeures sont signalées et font échouer le build
- La configuration est documentée dans README-CI.md
- Les rapports sont accessibles via les artifacts GitLab
- Le fonctionnement est validé par l'équipe

---

## Itération 36 : Exécuter en parallèle les jobs CheckStyle, PMD et SpotBugs

Le récit utilisateur est considéré comme terminé lorsque :

- Les jobs analyse-statique-checkstyle, analyse-statique-pmd et analyse-statique-spotbugs sont définis dans .gitlab-ci.yml
- Les trois jobs s'exécutent en parallèle dans le même stage
- Chaque job génère son propre rapport accessible via artifacts
- Le pipeline se termine correctement lorsque les trois jobs sont terminés
- Le temps d'exécution total est réduit grâce au parallélisme
- La configuration est documentée dans README-CI.md
- Le fonctionnement est validé dans GitLab CI/CD

---

## Itération 37 : Corriger toutes les anomalies majeures détectées par SpotBugs

Le récit utilisateur est considéré comme terminé lorsque :

- Le rapport SpotBugs initial a été analysé et toutes les anomalies majeures identifiées
- Toutes les anomalies majeures ont été corrigées dans le code source
- Une nouvelle exécution de SpotBugs ne signale plus d'anomalies majeures
- Les corrections n'ont pas introduit de régressions fonctionnelles
- Le pipeline CI/CD s'exécute sans erreur après corrections
- Les corrections sont documentées dans les commits associés
- Le code corrigé est revu et validé par au moins un autre membre de l'équipe

---

## Itération 38 : Configurer le plugin Surefire pour les tests unitaires

Le récit utilisateur est considéré comme terminé lorsque :

- Le plugin maven-surefire-plugin est configuré dans pom.xml
- Le plugin cible tous les fichiers *Test.java
- La commande mvn test exécute tous les tests unitaires
- Le build échoue si un test unitaire échoue
- Un rapport Surefire est généré dans target/surefire-reports/
- Le plugin s'exécute automatiquement à la phase test
- La configuration est documentée dans README-CI.md
- Tous les tests unitaires passent avec succès

---

## Itération 39 : Maintenir au moins 90% de la couverture des tests unitaires

Le récit utilisateur est considéré comme terminé lorsque :

- Le rapport JaCoCo montre une couverture globale ≥ 90%
- Les tests unitaires couvrent les chemins principaux et alternatifs
- Tous les tests unitaires passent localement et dans GitLab CI
- Le rapport JaCoCo est généré avec les détails de couverture par package et classe
- Le pipeline échoue si la couverture est inférieure à 90%
- Les zones non couvertes sont identifiées et justifiées
- La configuration est documentée dans tests.md
- Les résultats sont validé par l'équipe

---

## Itération 40 : Générer le rapport des tests unitaires

Le récit utilisateur est considéré comme terminé lorsque :

- Le rapport des tests unitaires est généré automatiquement par Maven Surefire
- Le répertoire target/surefire-reports/ est collecté comme artifact dans GitLab
- Le rapport est accessible dans GitLab CI (onglet Artifacts → JUnit reports)
- Les rapports XML sont analysables par GitLab pour afficher les résultats
- Le pipeline se termine avec succès lorsque tous les tests unitaires passent
- La configuration est documentée dans README-CI.md
- Le fonctionnement est validé par l'équipe

---

## Itération 41 : Configurer le plugin Failsafe pour les tests d'intégration

Le récit utilisateur est considéré comme terminé lorsque :

- Le plugin maven-failsafe-plugin est configuré dans pom.xml
- Le plugin cible tous les fichiers *IT.java
- Les tests d'intégration s'exécutent lors de la phase verify
- Un rapport Failsafe est généré dans target/failsafe-reports/
- La commande mvn verify exécute les tests d'intégration
- Le pipeline CI/CD inclut un job dédié aux tests d'intégration
- La configuration est documentée dans README-CI.md
- Tous les tests d'intégration passent avec succès

---

## Itération 42 : Ajouter les classes de tests d'intégration *IT.java

Le récit utilisateur est considéré comme terminé lorsque :

- Les fichiers ProjetIntegrationTest.java et SprintIntegrationTest.java sont créés
- Les fichiers respectent la convention *IT.java pour Failsafe
- Les tests vérifient l'interaction entre les composants (Projet ↔ Sprint, Sprint ↔ Tâches)
- Tous les tests d'intégration passent avec succès
- Les tests sont situés dans src/test/java/ca/uqam/sprindo/
- Les tests sont documentés avec des commentaires JavaDoc
- Le code est revu et validé par au moins un autre membre de l'équipe
- Les tests sont intégrés dans le pipeline CI/CD

---

## Itération 43 : Générer le rapport de tests d'intégration

Le récit utilisateur est considéré comme terminé lorsque :

- Le rapport des tests d'intégration est généré automatiquement par Maven Failsafe
- Le répertoire target/failsafe-reports/ est collecté comme artifact dans GitLab
- Le rapport est accessible dans GitLab CI (onglet Artifacts → JUnit reports)
- Les rapports XML sont analysables par GitLab pour afficher les résultats
- Le pipeline se termine avec succès lorsque tous les tests d'intégration passent
- La configuration est documentée dans README-CI.md
- Le fonctionnement est validé par l'équipe

---

## Itération 44 : Configurer le plugin PITest pour les tests de mutation

Le récit utilisateur est considéré comme terminé lorsque :

- Le plugin pitest-maven est configuré dans pom.xml
- Les classes cibles sont correctement définies (ca.uqam.sprindo.*)
- Les tests cibles sont correctement définis (ca.uqam.sprindo.*)
- Un rapport de mutation est généré dans target/pit-reports/
- Les formats HTML/XML/CSV sont générés
- Le plugin est intégré au pipeline CI/CD
- La configuration est documentée dans README-CI.md
- Le plugin s'exécute sans erreur dans le pipeline

---

## Itération 45 : Générer le rapport des tests de mutation

Le récit utilisateur est considéré comme terminé lorsque :

- Le rapport des tests de mutation est généré automatiquement par PITest
  -Le répertoire target/pit-reports/ est collecté comme artifact dans GitLab
- Le rapport est accessible via les artifacts du pipeline
- Les mutations survivantes sont identifiées et documentées
- Le score de mutation initial est mesuré
- La configuration est documentée dans README-CI.md
- Le fonctionnement est validé par l'équipe

---

## Itération 46 : Améliorer le score de mutation à au moins 80%

Le récit utilisateur est considéré comme terminé lorsque :

- Le rapport PITest montre un score de mutation ≥ 80%
- Les mutations survivantes ont été analysées
- Les tests unitaires ont été renforcés pour éliminer les mutations survivantes
- Le pipeline CI/CD s'exécute sans erreur après amélioration
- La documentation des améliorations est ajoutée dans README-CI.md
- Les corrections et améliorations de tests sont validées par revue de code
- Le score final est validé par l'équipe

---

## Itération 47 : Configurer le plugin JaCoCo pour la couverture de code

Le récit utilisateur est considéré comme terminé lorsque :

- Le plugin jacoco-maven-plugin est configuré dans pom.xml
- Les seuils de couverture sont définis : instructions ≥ 90%, branches ≥ 70%
- Le rapport JaCoCo est généré dans target/jacoco-reports/
- Les formats HTML, XML, CSV sont générés
- Le pipeline CI/CD échoue si les seuils ne sont pas atteints
- La configuration est documentée dans README-CI.md
- Le plugin s'exécute automatiquement aux phases prepare-agent et report
- Le fonctionnement est validé par l'équipe

---

## Itération 48 : Générer le rapport de couverture JaCoCo

Le récit utilisateur est considéré comme terminé lorsque :

- Le rapport de couverture JaCoCo est généré automatiquement
- Le répertoire target/jacoco-reports/ est collecté comme artifact dans GitLab
- Le rapport est accessible via les artifacts du pipeline
- Le rapport montre le taux de couverture par classe, méthode et ligne
- Le pipeline échoue si la couverture est inférieure à 90%
- Le rapport est accessible via GitLab Pages
- La configuration est documentée dans README-CI.md
- Les résultats sont validés par l'équipe

---

## Itération 49 : Exécuter en parallèle les jobs rapports-tests, couverture et documentation

Le récit utilisateur est considéré comme terminé lorsque :

- Les jobs rapports-tests, rapports-couverture et documentation sont définis dans .gitlab-ci.yml
- Les trois jobs s'exécutent en parallèle dans le stage rapport
- Chaque job génère ses propres artefacts
- Les artefacts sont conservés pendant 1 semaine
- Les jobs dépendent correctement des étapes de test antérieures
- Le temps total d'exécution du pipeline est réduit
- La configuration est documentée dans README-CI.md
- Le fonctionnement est validé dans GitLab CI/CD

---

## Itération 50 : Générer la JavaDoc du projet au complet

Le récit utilisateur est considéré comme terminé lorsque :

- La JavaDoc est générée automatiquement par le plugin maven-javadoc-plugin
- La documentation est générée dans target/site/apidocs/
- Toutes les classes publiques et méthodes sont documentées avec des commentaires JavaDoc
- La commande mvn javadoc:javadoc s'exécute sans erreur
- La JavaDoc est incluse comme artefact dans le pipeline CI/CD
- La configuration est documentée dans README-CI.md
- La documentation est complète et à jour
- Le fonctionnement est validé par l'équipe

---

## Itération 51 : Publier automatiquement la JavaDoc sur les pages GitLab

Le récit utilisateur est considéré comme terminé lorsque :

- Le job pages est configuré dans .gitlab-ci.yml pour déployer la JavaDoc
- La JavaDoc est automatiquement publiée sur GitLab Pages à chaque push sur main
- L'URL GitLab Pages est accessible et fonctionnelle (ex: https://username.gitlab.io/sprindo)
- Le contenu des pages est mis à jour automatiquement après chaque Merge Request réussie
- La configuration est documentée dans README-CI.md avec le lien GitLab Pages
- L'accès aux pages est validé par l'équipe et les enseignants
- Le fonctionnement est testé avec au moins un déploiement réel

---

## Itération 52 : Créer le fichier README-CI.md

Le récit utilisateur est considéré comme terminé lorsque :

- Le fichier README-CI.md est créé à la racine du projet
- Le document décrit toutes les étapes du pipeline CI/CD
- Les plugins Maven utilisés sont expliqués avec leur rôle
- Les artefacts générés par chaque job sont listés
- Les règles d'exécution sont précisées
- Les bonnes pratiques et améliorations futures sont incluses
- La documentation est rédigée en Markdown et bien structurée
- Le contenu est validé par l'équipe et approuvé par le Product Owner

---

## Itération 53 : Créer le fichier tests.md

Le récit utilisateur est considéré comme terminé lorsque :

- Le fichier tests.md est créé à la racine du projet
- Le document décrit la stratégie de test complète
- Les résultats obtenus sont présentés : couverture ≥ 90%, score de mutation ≥ 80%
- Les outils utilisés sont listés : JUnit, Failsafe, PITest, JaCoCo
- Des instructions pour exécuter les tests localement sont incluses
- Le document est rédigé en Markdown et bien structuré
- Le contenu est validé par l'équipe
- Le fichier est commité et poussé sur la branche principale

---

## Itération 54 : Configurer le fichier pom.xml pour inclure tous les plugins nécessaires

Le récit utilisateur est considéré comme terminé lorsque :

- Tous les plugins Maven requis sont configurés dans pom.xml
- Les plugins inclus sont : Surefire, Failsafe, PITest, JaCoCo, Checkstyle, PMD, SpotBugs, JavaDoc, Shade
- Chaque plugin est configuré avec ses paramètres appropriés
- Les phases d'exécution sont correctement définies
- La commande mvn clean verify exécute tous les plugins sans erreur
- La configuration est documentée dans README-CI.md
- Le fichier pom.xml est validé par au moins un autre membre de l'équipe
- Toutes les fonctionnalités CI/CD sont opérationnelles

---

## Itération 55 : Attribuer le rôle Developer à l'enseignant et au correcteur

Le récit utilisateur est considéré comme terminé lorsque :

- L'enseignant et le correcteur sont ajoutés comme membres du projet GitLab
- Leur rôle est configuré en Developer (et non Maintainer ou Guest)
- Ils peuvent cloner le dépôt et créer des branches
- Ils peuvent lancer des pipelines et consulter les résultats
- Ils ont accès aux artefacts et à la documentation générée
- Ils peuvent commenter et approuver les Merge Requests
- La configuration est validée par l'équipe et approuvée par le Product Owner
- Les droits d'accès sont testés et fonctionnels

---

## Itération 56 : Créer le fichier Contributions-Sprint3.md

Le récit utilisateur est considéré comme terminé lorsque :

- Le fichier Contributions-Sprint3.md est créé à la racine du projet
- Le fichier contient la liste complète des membres de l'équipe
- Pour chaque membre, le nom et la contribution spécifique au Sprint 3 sont indiqués
- Les contributions sont décrites de manière claire et concise
- Le fichier est rédigé en Markdown
- Le contenu est validé par les pairs via revue de code
- Le fichier est poussé sur une branche de sprint et fusionné via Merge Request
- Le contenu est disponible et lisible directement dans le dépôt GitLab

---

## Itération 57 : Vérifier que l'arborescence du projet est bien respectée

Le récit utilisateur est considéré comme terminé lorsque :

- La structure du projet correspond exactement à celle spécifiée dans l'énoncé
- Tous les répertoires requis existent : src/main/java/ca/uqam/sprindo/, src/test/java/ca/uqam/sprindo/, etc.
- Les fichiers de documentation sont présents à la racine : README-CI.md, tests.md, contributions-Sprint3.md
- Le répertoire doc/ contient tous les documents requis
- Les rapports générés sont dans les répertoires appropriés sous target/
- La structure est validée par au moins un autre membre de l'équipe
- Le respect de l'arborescence est confirmé dans la revue de code finale
- Toutes les validations sont documentées

---

## Itération 58 : Faire le DOR et DOD de chaque récit utilisateur

Le récit utilisateur est considéré comme terminé lorsque :

- Tous les récits utilisateurs du Sprint 3 (26 à 59) sont documentés dans les fichiers DoR.md et DoD.md
- Pour chaque itération, une section complète DoR et DoD est rédigée
- Les critères de validation sont spécifiques, mesurables et vérifiables
- Tous les livrables mentionnés dans les DoD existent réellement dans le projet
- Les documents sont structurés de manière cohérente avec les sprints précédents
- Le contenu est validé par le Scrum Master et le Product Owner
- Les fichiers sont commités et poussés sur la branche principale
- La documentation est complète et prête pour l'évaluation.

---

## Itération 59 : Faire le rapport final du Sprint 3

Le récit utilisateur est considéré comme terminé lorsque :

- Le fichier Rapport-Sprint3.pdf est créé et placé à la racine du projet
- Le rapport inclut tous les récits utilisateurs réalisés pendant le Sprint 3
- Les fonctionnalités développées et intégrées sont décrites
- La répartition des contributions de l'équipe est intégrée
- Les résultats obtenus sont présentés : score de mutation, couverture de code, corrections
- Les bonnes pratiques respectées sont mentionnées
- Les améliorations futures sont identifiées
- Le rapport est validé par les pairs via revue de code
- Le fichier PDF est poussé sur une branche de sprint et fusionné via Merge Request
- Le rapport est prêt pour l'évaluation finale

---

## Validation Finale du Sprint 3

- Toutes les itérations (26 à 59) sont complétées avec leurs DoR et DoD validés
- Le pipeline CI/CD complet est fonctionnel dans GitLab
- Tous les tests passent (unitaires, intégration, mutation)
- La couverture de code est ≥ 90%
- Le score de mutation est ≥ 80%
- Les analyses statiques ne présentent pas d'anomalies majeures
- Tous les documents requis sont créés et validés
- La JavaDoc est publiée sur GitLab Pages
- Les enseignants ont accès Developer au dépôt
- Le rapport final est livré en format PDF
- Le projet est livré dans les délais (7 décembre 2025)

## ----------------------------------------------------------------------------------------------------------

# Récits Utilisateurs Complétés (Sprint #2)

## Itération-01 : Création du fichier `pom.xml`

Le récit utilisateur est considéré comme terminé lorsque :

- Le fichier `pom.xml` est créé et placé à la racine du projet.
- Il contient les métadonnées du projet : `groupId`, `artifactId`, `version`, `packaging`.
- Les propriétés de compilation sont définies : Java 25 et encodage UTF-8.
- Les dépendances nécessaires sont intégrées, notamment JUnit4 pour les tests unitaires.
- Les plugins Maven requis sont configurés : `maven-compiler-plugin`, `exec-maven-plugin`,
  `maven-checkstyle-plugin` avec le profil Google.
- Les commandes suivantes s’exécutent sans erreur :
    - `mvn compile`
    - `mvn exec:java`
    - `mvn test`
    - `mvn checkstyle:check`
- Le fichier `google_checks.xml` est présent dans le projet et correctement référencé.
- La configuration est documentée dans le fichier `DoR.md`.
- Le code est validé par les pairs.
- Les commits sont poussés sur la branche du sprint.

---

## Itération-02 : Configuration de la structure du projet avec Maven

Le récit utilisateur est considéré comme terminé lorsque :

- Le fichier `pom.xml` est créé et placé à la racine du projet.
- L’arborescence Maven standard est mise en place : `src/main/java` pour le code source et
  `src/test/java` pour les tests.
- Le fichier `pom.xml` contient les métadonnées du projet (`groupId`, `artifactId`, `version`, `packaging`)
  ainsi que les propriétés de compilation (Java 25, UTF-8).
- Les dépendances nécessaires sont intégrées, notamment JUnit 4 pour les tests unitaires.
- Les plugins Maven requis sont configurés : `maven-compiler-plugin`, `exec-maven-plugin`, `maven-checkstyle-plugin`
  avec le profil Google.
- Les commandes suivantes s’exécutent sans erreur :
    - `mvn compile`
    - `mvn exec:java`
    - `mvn test`
    - `mvn checkstyle:check`
- Le fichier `google_checks.xml` est présent dans le projet et correctement référencé.
- La configuration est documentée dans le fichier `DoR.md`.
- Le code est validé par les pairs.
- Les commits sont poussés sur la branche du sprint.

---

## Itération-03 : Documentation du fichier `build.md`

Le récit utilisateur est considéré comme terminé lorsque :

- Le fichier `build.md` est créé et placé dans le dossier `/doc`.
- Il décrit l’outil de build utilisé (Maven) ainsi que sa configuration.
- Il présente la structure du projet : `src/main/java` pour le code source et `src/test/java` pour les tests.
- Il fournit des instructions claires pour compiler, exécuter, tester et vérifier le style de code avec Maven.
- Il mentionne les plugins Maven utilisés (comme `compiler`, `exec`, `checkstyle`) et les dépendances principales
  (notamment JUnit).
- Il inclut les instructions nécessaires pour accéder au module de statistiques.
- La documentation est testée, relue et validée par l’équipe.
- Le fichier est correctement structuré en Markdown.
- Les commits sont poussés sur la branche du sprint.

--- 

## Itération-04 : Implémentation des tests unitaires JUnit4 pour `ProjetImpl`

Le récit utilisateur est considéré comme terminé lorsque :

- Les tests unitaires sont implémentés dans le fichier `ProjetImplTest.java`, situé dans le répertoire `src/test/java`.
- Tous les cas définis sont couverts : ajout de projet, récupération, gestion des erreurs, doublons et
  identifiants invalides.
- Les assertions valident les comportements attendus ainsi que les exceptions levées.
- Tous les tests s’exécutent avec succès via la commande `mvn test`.
- La couverture des tests est visible dans le rapport JaCoCo (si celui-ci est configuré).
- La documentation des tests est ajoutée dans le fichier `build.md`.
- Le code est relu et validé par les pairs.
- Les commits sont poussés sur la branche du sprint.

---

## Itération-05 : Implémentation des tests unitaires JUnit4 pour `SprintImpl`

Le récit utilisateur est considéré comme terminé lorsque :

- Les tests unitaires sont implémentés dans le fichier `SprintImplTest.java`, situé dans le répertoire `src/test/java`.
- Tous les cas définis sont couverts : ajout de sprint, récupération, validation de projet, gestion des erreurs,
  doublons et identifiants invalides.
- Les assertions valident les comportements attendus ainsi que les exceptions levées.
- Tous les tests s’exécutent avec succès via la commande `mvn test`.
- La couverture des tests est visible dans le rapport JaCoCo (si celui-ci est configuré).
- La documentation des tests est ajoutée dans le fichier `build.md`.
- Le code est relu et validé par les pairs.
- Les commits sont poussés sur la branche du sprint.

---

## Itération-06 : Implémentation des tests unitaires JUnit4 pour UtilisateurImpl

Le récit utilisateur est considéré comme terminé lorsque :

- Le fichier `UtilisateurImplTest.java` est créé dans `src/test/java/ca/uqam/sprindo/` avec 14 tests complets
- Tous les tests suivants passent avec succès :
    - `testAjouterUtilisateur()` : ajout d'un utilisateur valide
    - `testAjouterUtilisateurDoublon()` : prévention des doublons insensibles à la casse
    - `testGetUtilisateur()` : récupération d'un utilisateur existant
    - `testGetUtilisateurInsensibleCasse()` : recherche insensible à la casse
    - `testGetUtilisateurInexistant()` : gestion des utilisateurs non trouvés
    - `testGetUtilisateurNomNull()` : gestion des paramètres null
    - `testGetUtilisateursVide()` : liste vide initiale
    - `testGetUtilisateurs()` : récupération de tous les utilisateurs
    - `testGetUtilisateursCopieIndependante()` : validation des copies défensives
    - `testAjouterUtilisateursNomsDifferentes()` : ajout multiple d'utilisateurs distincts
    - `testModifierRoleUtilisateur()` : modification du rôle après récupération
    - `testAfficherUtilisateurDepuisControleur()` : intégration avec le contrôleur
    - `testAfficherUtilisateursDepuisControleur()` : affichage de tous les utilisateurs via contrôleur
- La commande `mvn test` exécute tous les tests avec 100% de succès
- Le rapport JaCoCo montre une couverture complète des méthodes de UtilisateurImpl
- Le code est documenté avec des commentaires JavaDoc pour chaque méthode de test
- Les tests sont revus et validés par au moins un autre membre de l'équipe
- Les commits sont poussés sur la branche principale du projet

---

## Itération-07 : Implémentation des tests unitaires JUnit4 pour TacheImpl

Le récit utilisateur est considéré comme terminé lorsque :

- Le fichier `TacheImplTest.java` est créé dans `src/test/java/ca/uqam/sprindo/` avec 20 tests complets
- Tous les tests suivants passent avec succès :
    - **Tests TacheImpl directs :**
        - `testAjouterTache_NullTache()` : gestion des tâches null
        - `testAjouterTache_TacheSansId()` : validation des identifiants obligatoires
        - `testAjouterTache_ProjetInexistant()` : gestion des projets non trouvés
        - `testAjouterTache_SprintInexistant()` : gestion des sprints non trouvés
        - `testAjouterTache_Doublon()` : prévention des doublons d'identifiants
        - `testGetTache_Inexistante()` : gestion des tâches non trouvées
        - `testGetTache_NullId()` : gestion des identifiants null
        - `testAssignerTache_Inexistante()` : assignation sur tâche inexistante
        - `testAssignerTache_Valide()` : assignation réussie
        - `testChangerStatut_TacheInexistante()` : changement de statut sur tâche inexistante
        - `testChangerStatut_Valide()` : changement de statut réussi
        - `testSupprimerTache_TacheInexistante()` : suppression silencieuse sur tâche inexistante
        - `testSupprimerTache_Valide()` : suppression réussie
        - `testGetTachesParSprint_Vide()` : gestion des sprints sans tâches
        - `testGetTachesParSprint_CopieIndependante()` : validation des copies défensives
        - `testAjouterEtRecupererTache_Valide()` : scénario complet d'ajout et récupération

    - **Tests d'intégration avec contrôleur :**
        - `testControllerAfficherTacheExistante()` : affichage d'une tâche existante
        - `testControllerAfficherTacheInexistante()` : affichage d'une tâche inexistante
        - `testControllerAfficherTachesSprint()` : affichage de toutes les tâches d'un sprint
        - `testControllerAssignerTache_UtilisateurExistant()` : assignation avec utilisateur existant
        - `testControllerAssignerTache_UtilisateurInexistant_CreationAutomatique()` : création automatique d'utilisateur
        - `testControllerModifierStatutTache()` : modification de statut via contrôleur
        - `testControllerSupprimerTacheEtAfficherListe()` : suppression et mise à jour de l'affichage
- La commande `mvn test` exécute tous les tests avec 100% de succès
- Le rapport JaCoCo montre une couverture complète des méthodes de TacheImpl
- Les tests utilisent des mocks pour isoler les dépendances (vue, contrôleur)
- Le code est documenté avec des commentaires JavaDoc pour chaque méthode de test
- Les tests sont revus et validés par au moins un autre membre de l'équipe
- Les commits sont poussés sur la branche principale du projet

---

## Itération-08 : Fonctionnement des statistiques globales du projet

Le récit utilisateur est considéré comme terminé lorsque :

- Les méthodes `afficherStatistiquesGlobales()` sont implémentées et fonctionnelles dans `SprindoControllerImpl.java`.
- La vue `SprindoVueImpl` affiche correctement le total :des projets, des sprints, des tâches, des utilisateurs.
- Les résultats s’affichent proprement dans la console sans erreur d’exécution.
- Les tests unitaires associés passent avec succès (`StatistiquesTest.java`).
- La couverture JaCoCo montre que la méthode est testée.
- Le projet se compile sans erreur avec `mvn clean test` et `mvn verify`.
- Les commits correspondants sont poussés sur la branche du sprint.

---

## Itération-09 : Fonctionnement des statistiques d’un sprint spécifique

Le récit utilisateur est considéré comme terminé lorsque :

- La méthode `afficherStatistiquesSprint`(String projetId,String sprintId) est implémentée
  dans `SprindoControllerImpl.java`.
- Les statistiques d’un sprint spécifique affichent : le nombre total de tâches, le nombre de développeurs actifs
  distincts, la répartition par statut (`À faire`, `En cours`, `Terminée`).
- La méthode gère les cas particuliers : sprint vide, ID invalide, aucun statut attribué.
- L’affichage en console via `SprindoVueImpl` correspond au format prévu.
- Tous les tests JUnit liés à cette fonctionnalité passent avec succès.
- Les commits sont revus et validés dans la merge request du sprint.

---

## Itération-10 : Intégration de l’option statistiques dans le menu principal de l’application

Le récit utilisateur est considéré comme terminé lorsque :

- Les options 11 et 12 sont ajoutées dans `SprindoVueImpl.afficherMenu()`.
- Les cas correspondants sont gérés dans le `switch` de `Main.java`.
- Le menu principal s’affiche correctement avec les nouvelles options visibles.
- Les méthodes du contrôleur (`afficherStatistiquesGlobales`, `afficherStatistiquesSprint`) se lancent depuis le menu
  sans erreur.
- Un test manuel de navigation a confirmé le bon comportement en exécution.
- Le commit final inclut les modifications de `Main.java` et `SprindoVueImpl.java`.

---

## Itération-11 : Installation et configuration du plugin Checkstyle

Le récit utilisateur est considéré comme terminé lorsque :

- Le plugin `maven-checkstyle-plugin` est intégré dans le fichier `pom.xml` du projet.
- Le fichier `google_checks.xml` est ajouté au projet et correctement référencé dans la configuration du plugin.
- La commande `mvn checkstyle:check` s’exécute sans bloquer la compilation et
  affiche les violations de style dans la console.
- Le plugin est compatible avec Java 25 et l’encodage UTF-8.
- La configuration est documentée dans le fichier `build.md`.
- Le code est relu et validé par les pairs.
- Les commits sont poussés sur la branche du sprint.

---

## Itération-12 : Intégration du Checkstyle dans IntelliJ

Le récit utilisateur est considéré comme terminé lorsque :

- Le plugin Checkstyle est installé dans IntelliJ via le marketplace ou les paramètres.
- Le fichier `google_checks.xml` est référencé dans les paramètres du plugin.
- Le plugin est configuré pour analyser automatiquement le code à l’ouverture ou à la sauvegarde des fichiers.
- Les violations de style sont visibles directement dans l’éditeur, via le soulignement
  du code et le panneau de problèmes.
- La configuration est testée sur au moins une classe pour valider son bon fonctionnement.
- La documentation de l’intégration est ajoutée dans le fichier `build.md`.
- Les commits sont poussés sur la branche du sprint.

---

## Itération-13 : Configuration du fichier pom.xml avec l'intégration du Checkstyle

Le récit utilisateur est considéré comme terminé lorsque :

- Le plugin `maven-checkstyle-plugin` est intégré dans le fichier `pom.xml` du projet.
- Le fichier `google_checks.xml` est ajouté au projet et correctement référencé dans la configuration du plugin.
- La commande `mvn checkstyle:check` s’exécute sans bloquer la compilation et détecte les violations de style.
- Le plugin est compatible avec Java 25 et l’encodage UTF-8.
- La configuration est testée sur au moins une classe pour valider son bon fonctionnement.
- La documentation de cette configuration est ajoutée dans le fichier `build.md`.
- Les commits sont poussés sur la branche du sprint.

---

## Itération-14 : Documentation du fichier qualite.md

Le récit utilisateur est considéré comme terminé lorsque :

- Le fichier `qualite.md` est présent à la racine du projet ou dans le dossier `docs/`.
- Le fichier est structuré en Markdown et respecte les conventions de documentation du projet.
- Il décrit les outils de qualité utilisés : Checkstyle, JaCoCo, JUnit4.
- Il explique les règles de style appliquées (profil Google) et les seuils de couverture attendus.
- Il formalise les bonnes pratiques de nommage, de structuration du code et de gestion des exceptions.
- Il est relu et validé par au moins un membre de l’équipe.
- Les commits sont poussés sur la branche du sprint.

---

## Itération-15 : Faire la documentation du DoR des récits utilisateurs (Definition of Ready)

Le récit utilisateur est considéré comme terminé lorsque :

- Le fichier `DoR.md` est complet et à jour avec toutes les itérations du Sprint 2 (8, 9, 10, 15, 16, 17, 22).
- Chaque récit comprend les sections : `Description`, `Critères d’acceptation`, `Story Points` et `Definition of Ready`.
- Le fichier est formaté en Markdown sans erreur de structure.
- Le contenu est validé par le Scrum Master avant le commit final.
- Le document est versionné et push sur GitLab.
  
---

## Itération-16 : Faire la documentation du DoD des récits utilisateurs complétés (Definition of Done)

Le récit utilisateur est considéré comme terminé lorsque :

- Le fichier `DoD.md` contient toutes les itérations terminées du Sprint 2.
- Chaque itération indique : les conditions de complétion, les tests exécutés, les validations réalisées,
  les fichiers modifiés.
- Les critères sont clairs, mesurables et conformes au format du Sprint 1.
- Le document est revu par un membre de l’équipe avant validation finale.
- Le commit final est intégré à la branche principale du sprint.

---

## Itération-17 : Intégration des tests unitaires pour les fonctionnalités de statistiques

Le récit utilisateur est considéré comme terminé lorsque :

- Le fichier `StatistiquesTest.java` est présent dans `src/test/java/ca/uqam/sprindo/`.
- Les cas suivants sont validés : projet sans sprint, sprint sans tâche, plusieurs tâches du même statut,
  sprint avec tâches de statuts variés, statistiques globales avec plusieurs projets.
- Tous les tests passent avec succès via `mvn test`.
- Le rapport de couverture JaCoCo est généré (`target/site/jacoco/index.html`).
- Le taux de couverture minimal attendu est atteint (≥ 80 % sur les classes statistiques).
- Les résultats sont documentés dans `test.md` du dossier `/doc/`.

---

## Itération-18 : Intégration de l’outil JaCoCo pour suivre les états des tests unitaires

Le récit utilisateur est considéré comme terminé lorsque :

- Le plugin `jacoco-maven-plugin` est intégré dans le fichier `pom.xml` du projet.
- Le rapport de couverture est généré automatiquement et sans erreur après l’exécution
  des tests via la commande `mvn test`.
- Le rapport est accessible via le fichier `index.html` situé dans le répertoire `target/site/jacoco`.
- Les métriques de couverture sont visibles et détaillées par classe, méthode et ligne.
- La documentation de l’intégration est ajoutée dans le fichier `build.md`.
- Le code est relu et validé par les pairs.
- Les commits sont poussés sur la branche du sprint.

---

## Itération-19 : Configuration du plugin JaCoCo dans `pom.xml`

Le récit utilisateur est considéré comme terminé lorsque :

- Le plugin `jacoco-maven-plugin` est intégré dans la section `<plugins>` du fichier `pom.xml`.
- Il est configuré pour s’exécuter automatiquement lors des phases `prepare-agent` et `report` du cycle de vie Maven.
- Le rapport de couverture est généré sans erreur après l’exécution des tests via la commande `mvn test`.
- Le rapport est accessible via le fichier `index.html` situé dans le répertoire `target/site/jacoco`.
- Les métriques de couverture sont visibles par classe, méthode et ligne.
- La configuration est compatible avec Java 25 et l’encodage UTF-8.
- La documentation de cette configuration est ajoutée dans le fichier `build.md`.
- Les commits sont poussés sur la branche du sprint.

---

## Itération-20 : Documentation du fichier `test.md` pour l’analyse des tests unitaires

Le récit utilisateur est considéré comme terminé lorsque :

- Le fichier `test.md` est créé et structuré en Markdown, placé à la racine du projet ou dans le dossier `docs/`.
- Il décrit la stratégie de test adoptée, incluant l’utilisation de JUnit4, la couverture ciblée et la validation des comportements attendus.
- Il explique la structure des tests : répertoire `src/test/java`, organisation par classe testée, conventions de nommage.
- Il liste les outils utilisés : JUnit4 pour les tests unitaires, JaCoCo pour la couverture.
- Il inclut un résumé des résultats de couverture générés par JaCoCo, avec une interprétation des zones bien couvertes et des zones à améliorer.
- Il documente les cas de test spécifiques au module de statistiques.
- Il contient un lien vers la documentation officielle de JaCoCo.
- La documentation est relue et validée par un membre de l’équipe.
- Les commits sont poussés sur la branche du sprint.

---

## Itération-21 : Correction des erreurs majeures avec CheckStyle

Le récit utilisateur est considéré comme terminé lorsque :

- Les erreurs de style majeures détectées par la commande `mvn checkstyle:check` sont analysées, classées par gravité et corrigées dans l’ensemble du projet.
- Les violations critiques telles que l’indentation, les conventions de nommage, la complexité du code et les duplications sont résolues conformément au profil Google (`google_checks.xml`).
- Les fichiers modifiés sont revus pour garantir qu’aucune régression fonctionnelle n’a été introduite.
- La commande `mvn checkstyle:check` s’exécute sans générer d’erreurs majeures.
- La documentation des corrections est ajoutée dans le fichier `build.md` ou `test.md`, selon les fichiers concernés.
- Le code est relu et validé par les pairs.
- Les commits sont poussés sur la branche du sprint.

---

## Itération-22 : Mise à jour du fichier Equipe.md

Le récit utilisateur est considéré comme terminé lorsque :

- Le fichier `/doc/Equipe.md` est mis à jour avec toutes les sections du Sprint 2 (Objectif, Rôles et Contributions,
  Collaboration et Validation).
- Les responsabilités de chaque membre (`Product Owner`, `Scrum Master`, `Développeurs`) sont décrites avec exactitude.
- Le format Markdown est valide et la mise en page est uniforme.
- Le contenu a été revu et approuvé par le Scrum Master.
- Le fichier a été ajouté, commité et poussé sur GitLab (git add sprindo/doc/Equipe.md → git commit → git push origin
  sprindo2_statistique).
- L’itération 22 est marquée comme terminée dans Jira.

---

## Itération-23 : Garantir la mise à jour des statistiques après chaque modification

Le récit utilisateur est considéré comme terminé lorsque :

- Les statistiques sont automatiquement recalculées après chaque modification des données liées aux projets, sprints, tâches et utilisateurs.
- Les méthodes `afficherStatistiquesGlobales()` et `afficherStatistiquesSprint(...)` reflètent immédiatement les données actualisées.
- Les tests unitaires et d’intégration valident le bon fonctionnement du recalcul des statistiques après chaque opération.
- Les appels aux méthodes de calcul sont intégrés dans les contrôleurs de manière optimisée, sans duplication ni impact significatif sur les performances.
- La documentation des modifications est ajoutée dans le fichier `build.md` ou `test.md`, selon qu’elles concernent la logique métier ou les tests.
- Le code est relu et validé par les pairs.
- Les commits sont poussés sur la branche du sprint.

---

## Itération-24 : Écriture du rapport pour le Sprint 2

Le récit utilisateur est considéré comme terminé lorsque :

- Le fichier `Rapport_Sprint_2.pdf` est créé et placé dans le dossier `doc/`.
- Le rapport présente les objectifs du sprint, les tâches réalisées, les blocages rencontrés et les solutions apportées.
- Il inclut les métriques clés : couverture de test, conformité Checkstyle, avancement des récits utilisateurs.
- Il propose des recommandations concrètes pour améliorer l’organisation ou les pratiques techniques.
- Le contenu est structuré en Markdown, clair et lisible.
- Le rapport est relu et validé par au moins un membre de l’équipe.
- Les commits sont poussés sur la branche du sprint.

## ----------------------------------------------------------------------------------------------------------

# Récits Utilisateurs Complétés (Sprint 1)

## Iteration-01 : Création de la structure du projet selon le modèle MVC

Le récit utilisateur est considéré comme terminé lorsque :

- Les dossiers principaux `Modele`, `Vue` et `Controleur` ont été créés à l'intérieur du projet.
- Chaque package contient au moins une classe ou interface correspondant à son rôle
- (Exemple : `Projet`, `Sprint` dans `Modele`, `SprindoVue` dans `Vue` et `SprindoController` dans `Controleur`).
- Les conventions de nommage Java sont respectées pour les classes, interfaces et packages.
- Le projet peut être compilé sans erreur avec cette structure de packages.
- La structure du projet a été intégrée à la branche principale de l’application.
- La structure a été vérifiée manuellement et répond à tous les critères d’acceptation.
- La mise en place a été évaluée par les pairs et approuvée.
- La documentation expliquant la structure et le rôle de chaque package a été ajoutée.

---

## Itération-18 : Création du modèle Projet.java

Le récit utilisateur est considéré comme terminé lorsque :

- Le code de la classe Projet a été écrit avec les attributs id, nom, description.
- Tous les getters, setters et un constructeur complet ont été implémentés.
- La méthode toString() affiche toutes les informations du projet de façon claire.
- L’unicité de l’identifiant est garantie au niveau de la création de l’objet.
- Le code compile sans erreur et passe les tests unitaires (constructeur, getters/setters, toString).
- La fonctionnalité a été intégrée à la branche principale du projet.
- La fonctionnalité a été testée manuellement et répond à tous les critères d’acceptation.
- Le code a été relu, évalué par les pairs et approuvé.
- La documentation et les commentaires nécessaires ont été ajoutés au code.

---

## Itération-2 : Implémentation de ProjetImpl

Le récit utilisateur est considéré comme terminé lorsque :

- La classe ProjetImpl a été créée dans le package Modele.impl.
- Les méthodes ajouterProjet(Projet p), getProjet(String projetId) et getProjets() ont été implémentées.
- Chaque méthode a été testée avec des cas normaux et des cas d’erreur (ID déjà existant, projet null, etc.).
- Les validations sont effectuées : projet non null, id non null, unicité respectée.
- Les tests unitaires couvrent les scénarios d’ajout, de récupération et de liste des projets.
- Le code compile sans erreur et la couverture de test est satisfaisante.
- La fonctionnalité a été intégrée à la branche principale.
- La fonctionnalité a été testée manuellement et répond aux critères d’acceptation.
- Le code a été évalué par les pairs et approuvé.
- La documentation et les commentaires nécessaires ont été ajoutés.

---

## Itération-4 : Ajouter un projet

Le récit utilisateur est considéré comme terminé lorsque :

- Le code permettant d’ajouter un projet via saisie utilisateur a été écrit.
- Les champs obligatoires (id, nom, description) sont validés.
- Si l’id existe déjà, un message d’erreur s’affiche.
- Si le nom ou la description sont vides, un message d’erreur s’affiche.
- Le projet est correctement enregistré dans la liste après validation.
- Après ajout, le projet apparaît immédiatement dans la liste des projets.
- Tous les tests unitaires (cas normal, ID existant, champs manquants) ont été créés et réussis.
- La fonctionnalité a été testée manuellement et intégrée à la branche principale.
- Le code a été évalué par les pairs et approuvé.
- La documentation et les commentaires nécessaires ont été ajoutés.

---

## Itération-5 : Afficher les projets

Le récit utilisateur est considéré comme terminé lorsque :

- Le code permettant d’afficher tous les projets a été écrit.
- Chaque projet affiche au minimum : id, nom, description.
- Si aucun projet n’existe, un message clair est affiché.
- La méthode afficherProjet(String id) permet d’afficher un projet individuel.
- Tous les tests unitaires (liste vide, liste remplie, projet inexistant) ont été créés et réussis.
- La fonctionnalité a été intégrée à la branche principale.
- Le code a été testé manuellement et répond aux critères d’acceptation.
- Le code a été évalué par les pairs et approuvé.
- La documentation et les commentaires nécessaires ont été ajoutés.

---

## Iteration-22 : Développement de la classe SprindoVue

Le récit utilisateur est considéré comme terminé lorsque :

- L’interface `SprindoVue` a été créée avec toutes les méthodes nécessaires pour l’affichage :
    - `void afficherMenu()`
    - `void afficherProjet(Projet projet)` / `void afficherProjets(List<Projet> projets)`
    - `void afficherSprint(Sprint sprint)` / `void afficherSprints(List<Sprint> sprints)`
    - `void afficherTache(Tache tache)` / `void afficherTaches(List<Tache> taches)`
    - `void afficherUtilisateur(Utilisateur utilisateur)`
- La classe `SprindoVueImpl` implémente correctement l’interface `SprindoVue`.
- Toutes les méthodes d’affichage présentent les informations de manière claire et lisible dans la console.
- La Vue ne contient aucune logique métier, uniquement l’affichage des informations.
- La classe et l’interface peuvent être utilisées par le contrôleur (`SprindoControllerImpl`) pour l’affichage des
  données.
- Le code compile sans erreur et a été intégré à la branche principale de l’application.
- Les fonctionnalités ont été testées manuellement pour s’assurer que les informations s’affichent correctement.
- La documentation et les commentaires nécessaires ont été ajoutés au code.

---

## Itération 19 : Création du modèle Sprint.java

Le récit utilisateur est considéré comme terminé lorsque :

- Le code de la classe `Sprint` est écrit avec les attributs : `id`, `numero`, `objectif`, `dateDebut`, `dateFin`.
- Tous les getters et setters pour chaque attribut sont implémentés.
- Un constructeur complet est disponible pour initialiser tous les attributs.
- La méthode `toString()` affiche toutes les informations du sprint de manière lisible.
- Le code compile sans erreur et passe les tests unitaires (`constructeur`, `getters/setters`, `toString`).
- La classe `Sprint` est intégrée à la branche principale de l’application.
- La fonctionnalité a été testée manuellement pour vérifier l’affichage et l’intégrité des données.
- Le code a été évalué par les pairs et approuvé.
- La documentation et les commentaires nécessaires ont été ajoutés au code.

---

## Itération 15 : Implémentation de SprintImpl

Le récit utilisateur est considéré comme terminé lorsque :

- La classe `SprintImpl` est créée dans le package `Modele.impl`.
- Les méthodes suivantes sont implémentées correctement :
    - `ajouterSprint(String projetId, Sprint s)` : ajoute un sprint à un projet donné.
    - `getSprint(String projetId, String sprintId)` : récupère un sprint spécifique.
    - `getSprintsParProjet(String projetId)` : retourne la liste de tous les sprints d’un projet.
- Les entrées sont vérifiées pour garantir que `projetId` et `Sprint` ne sont pas nuls lors de l’ajout d’un sprint.
- Les méthodes gèrent correctement les cas où un projet n’existe pas ou n’a pas de sprints.
- La classe peut être utilisée par le contrôleur (`SprindoControllerImpl`) pour manipuler les sprints.
- Le code compile sans erreur et passe les tests unitaires pour toutes les méthodes.
- Le code a été intégré à la branche principale de l’application.
- La fonctionnalité a été testée manuellement et répond à tous les critères d’acceptation.
- Le code a été évalué par les pairs et approuvé.
- La documentation et les commentaires nécessaires ont été ajoutés au code.

---

## Itération 29 : Documenter le fichier Équipe.md (Rôles, membres et charte de l'équipe)

Le récit utilisateur est considéré comme terminé lorsque :

- Le fichier `Équipe.md` existe à la racine du projet.
- Le fichier contient la liste des membres de l’équipe avec leur rôle (ex. : `développeur`, `scrum master`, etc.).
- La charte de l’équipe est clairement décrite, incluant les bonnes pratiques et les règles de collaboration.
- Le contenu est structuré avec des titres et sous-titres pour faciliter la lecture.
- Les informations sont lisibles et compréhensibles par tous les membres du projet.
- Le fichier a été validé par les membres de l’équipe et répond aux critères d’acceptation.
- La documentation peut être utilisée comme référence par tous les membres du projet.

---

## Itération 11 : Développer le programme principal (menu interactif)

Le récit utilisateur est considéré comme terminé lorsque :

- Le menu principal est affiché à l’exécution de l’application (`Main.java`).
- Toutes les options spécifiées dans les critères d’acceptation sont présentes et fonctionnelles :
    - Ajouter un projet
    - Afficher la liste des projets
    - Ajouter un sprint à un projet
    - Afficher les sprints d’un projet
    - Ajouter une tâche à un sprint
    - Afficher les tâches d’un sprint
    - Assigner une tâche à un utilisateur
    - Modifier le statut d’une tâche
    - Supprimer une tâche
    - Quitter l’application
- La saisie utilisateur est correctement gérée avec validation et gestion des erreurs.
- Les choix du menu déclenchent les appels appropriés vers le contrôleur (`SprindoControllerImpl`).
- Les boucles et conditions (switch/case) fonctionnent correctement et permettent de répéter le menu jusqu’à ce que
  l’utilisateur quitte.
- Le code compile sans erreur.
- Le comportement a été testé manuellement pour chaque option.
- Le code est lisible, respecte les conventions de nommage et la structure du projet.
- La documentation ou les commentaires nécessaires pour comprendre le menu sont ajoutés dans le code.

---

## Itération 6 : Ajouter un sprint à un projet

Le récit utilisateur est considéré comme terminé lorsque :

- La classe `SprintImpl` contient la méthode `ajouterSprint(String projetId, Sprint s)`.
- La méthode vérifie que `projetId` et le `Sprint` ne sont pas nuls avant l’ajout.
- Si le projet n’existe pas, une nouvelle liste de sprints est créée automatiquement.
- Le sprint est ajouté correctement à la liste du projet.
- La fonctionnalité a été testée pour différents cas (`projet existant`, `projet inexistant`, `entrée invalide`).
- Le code compile sans erreur et passe tous les tests unitaires.
- La fonctionnalité est intégrée dans la branche principale et testée manuellement via le `contrôleur`.
- La documentation et les commentaires nécessaires ont été ajoutés au code.

---

## Itération 7 : Afficher les sprints d'un projet

Le récit utilisateur est considéré comme terminé lorsque :

- La classe `SprintImpl` contient la méthode `getSprintsParProjet(String projetId)`.
- La méthode retourne correctement tous les sprints associés au projet spécifié.
- Si le projet n’existe pas ou ne contient aucun sprint, une liste vide est retournée ou un message approprié est
  affiché.
- La méthode est utilisée par le contrôleur (`SprindoControllerImpl`) pour l’affichage via la vue (`SprindoVueImpl`).
- Les sprints sont affichés de manière lisible avec toutes les informations principales (`id`, `numéro`, `objectif`,
  `dates`).
- Le code compile sans erreur et passe tous les tests unitaires.
- La fonctionnalité a été testée manuellement et validée dans le menu interactif.
- La documentation et les commentaires nécessaires ont été ajoutés au code.

---

## Itération 14 : Quitter l'application

Le récit utilisateur est considéré comme terminé lorsque :

- L’option de menu `"Quitter"` ferme correctement l’application.
- Toutes les ressources (`scanners`, `flux`) sont fermées ou libérées.
- Aucune action ou processus ne reste actif après la fermeture.
- En cas d’erreur lors de la fermeture, un message explicite est affiché à l’utilisateur.
- Le code compile sans erreur et a été testé manuellement.
- La fonctionnalité a été intégrée à la branche principale de l’application.
- La documentation et les commentaires nécessaires ont été ajoutés au code.

---

## Itération 36 : Faire la documentation du fichier Style.md (Guide de style de codage)

Le récit utilisateur est considéré comme terminé lorsque :

- Le fichier `Style.md` est présent à la racine du projet.
- Le fichier contient les sections suivantes clairement structurées :
    - Indentation et gestion des espaces
    - Conventions de nommage (`classes`, `méthodes`, `variables`, `constantes`)
    - Organisation des classes
    - Règles de documentation `JavaDo`c
    - Bonnes pratiques générales (noms explicites, lignes limitées à 100 caractères, etc.)
- Le contenu est clair, lisible et cohérent avec les autres fichiers `Markdown` du projet.
- Le fichier peut être utilisé comme référence par tous les membres de l’équipe technique.
- Le document a été relu et validé par l’équipe pour cohérence et clarté.

---

## Itération 37 : Compléter le rapport de synthèse en intégrant les captures d’écran des fonctionnalités

Le récit utilisateur est considéré comme terminé lorsque :

- Le rapport de synthèse contient toutes les sections obligatoires : informations générales, objectifs du sprint,
  captures d’écran avec descriptions et conclusion.
- Chaque fonctionnalité implémentée (ajout projet, affichage projets, ajout sprint, affichage sprints, ajout tâche,
  affichage tâches, assignation, modification de statut, suppression de tâche, quitter l’application) est illustrée par
  au moins une capture d’écran.
- Chaque capture d’écran est accompagnée d’une description expliquant ce que fait la fonctionnalité.
- Les captures d’écran sont lisibles et correctement intégrées dans le rapport.
- Le rapport est structuré et cohérent avec le reste de la documentation du projet.
- Le rapport a été validé par l’équipe et relu pour correction des fautes et cohérence des descriptions.
- Le rapport de synthèse est converti en PDF et prêt à être compressé avec le code source pour dépôt sur Moodle.

---

## Iteration-20 : Création du modèle Tache.java

Le récit utilisateur est considéré comme terminé lorsque :

- Le code de la classe Tache a été écrit avec les attributs id, titre, description, statut, assigneA.
- Tous les getters, setters et le constructeur complet sont implémentés.
- La méthode toString() affiche toutes les informations de la tâche.
- Le code compile sans erreur et passe les tests unitaires (constructeur, getters/setters, toString).
- La fonctionnalité a été intégrée à la branche principale de l’application.
- La fonctionnalité a été testée manuellement et répond à tous les critères d’acceptation.
- Le code a été évalué par les pairs et approuvé.
- La documentation et les commentaires nécessaires ont été ajoutés au code.

---

## Iteration-16 : Implémentation de TacheImpl

Le récit utilisateur est considéré comme terminé lorsque :

- Le code de la classe TacheImpl a été écrit avec les méthodes ajouterTache, getTache, getTachesParSprint,
  assignerTache, changerStatut, supprimerTache.
- Chaque méthode a été testée avec un cas normal et un cas d’erreur.
- Les tests unitaires couvrent les cas d’ajout, de suppression, de modification et d’assignation.
- La fonctionnalité a été intégrée à la branche principale de l’application.
- La fonctionnalité a été testée manuellement et répond à tous les critères d’acceptation.
- Le code a été évalué par les pairs et approuvé.
- La documentation et les commentaires nécessaires ont été ajoutés au code.

---

## Iteration-8 : Ajouter une tâche à un sprint

Le récit utilisateur est considéré comme terminé lorsque :

- Le code permettant d’ajouter une tâche à un sprint a été écrit.
- Les champs obligatoires (id, titre, description, statut initial) sont validés.
- Si l’id existe déjà dans le sprint, un message d’erreur est affiché.
- La tâche est correctement enregistrée et rattachée au sprint choisi.
- Après ajout, la tâche apparaît dans la liste des tâches du sprint.
- La fonctionnalité a été intégrée à la branche principale de l’application.
- Tous les tests unitaires (cas normal, id existant, champs manquants) ont été créés et réussis.
- Le code a été évalué par les pairs et approuvé.
- La documentation et les commentaires nécessaires ont été ajoutés au code.

---

## Iteration-9 : Afficher les tâches d’un sprint

Le récit utilisateur est considéré comme terminé lorsque :

- Le code permettant d’afficher la liste des tâches d’un sprint a été écrit.
- Les informations affichées pour chaque tâche sont : id, titre, description, statut, assigné.
- Si le sprint n’a aucune tâche, le message « Aucune tâche trouvée » est affiché.
- Si l’ID du projet ou du sprint est invalide, un message d’erreur s’affiche.
- Tous les tests unitaires (sprint avec tâches, sprint vide, id invalide) ont été créés et réussis.
- La fonctionnalité a été intégrée à la branche principale de l’application.
- Le code a été évalué par les pairs et approuvé.
- La documentation et les commentaires nécessaires ont été ajoutés au code.

---

## Iteration-12 Modifier le statut d’une tâche

Le récit utilisateur est considéré comme terminé lorsque :

- Le code permettant de modifier le statut d’une tâche a été écrit.
- Le statut ne peut prendre que les valeurs TODO, EN_COURS, TERMINE.
- Si l’ID de la tâche n’existe pas, un message d’erreur s’affiche.
- Si une valeur vide ou invalide est fournie, un message d’erreur s’affiche.
- Le changement de statut est immédiatement visible dans l’affichage de la liste des tâches.
- Tous les tests unitaires (changement valide, tâche inexistante, statut invalide) ont été créés et réussis.
- La fonctionnalité a été intégrée à la branche principale de l’application.
- Le code a été évalué par les pairs et approuvé.
- La documentation et les commentaires nécessaires ont été ajoutés au code.

---

## Itération-21 : Création du modèle Utilisateur.java

Le récit utilisateur est considéré comme terminé lorsque :

- Le code de la classe Utilisateur a été écrit avec les attributs nom et rôle.
- Tous les getters et setters pour chaque attribut sont implémentés.
- Un constructeur complet est disponible pour initialiser tous les attributs.
- La méthode toString() affiche toutes les informations de l'utilisateur de manière lisible.
- Le code compile sans erreur et passe les tests unitaires (constructeur, getters/setters, toString).
- La classe Utilisateur est intégrée à la branche principale de l'application.
- La fonctionnalité a été testée manuellement pour vérifier l'affichage et l'intégrité des données.
- Le code a été évalué par les pairs et approuvé.
- La documentation et les commentaires nécessaires ont été ajoutés au code.

---

## Itération-17 : Implémentation de UtilisateurImpl

Le récit utilisateur est considéré comme terminé lorsque :

- La classe UtilisateurImpl est créée dans le package Modele.impl.
- Les méthodes suivantes sont implémentées correctement :
- ajouterUtilisateur(Utilisateur u) : ajoute un utilisateur s'il n'existe pas déjà.
- getUtilisateur(String nom) : récupère un utilisateur spécifique.
- getUtilisateurs() : retourne la liste de tous les utilisateurs.
- Les entrées sont vérifiées pour garantir qu'un utilisateur avec le même nom n'est pas ajouté deux fois.
- Les méthodes gèrent correctement les cas où un utilisateur n'existe pas.
- La classe peut être utilisée par le contrôleur (SprindoControllerImpl) pour manipuler les utilisateurs.
- Le code compile sans erreur et passe les tests unitaires pour toutes les méthodes.
- Le code a été intégré à la branche principale de l'application.
- La fonctionnalité a été testée manuellement et répond à tous les critères d'acceptation.
- Le code a été évalué par les pairs et approuvé.
- La documentation et les commentaires nécessaires ont été ajoutés au code.

---

## Itération-10 : Assigner une tâche à un utilisateur

Le récit utilisateur est considéré comme terminé lorsque :

- Le code permettant d'assigner une tâche à un utilisateur a été écrit.
- La méthode vérifie que l'utilisateur existe avant l'assignation.
- La méthode vérifie que la tâche existe avant l'assignation.
- Si l'utilisateur n'existe pas, un message d'erreur approprié est affiché.
- Si la tâche n'existe pas, un message d'erreur approprié est affiché.
- L'assignation est correctement enregistrée et visible lors de l'affichage de la tâche.
- Tous les tests unitaires (assignation valide, utilisateur inexistant, tâche inexistante) ont été créés et réussis.
- La fonctionnalité a été intégrée à la branche principale de l'application.
- Le code a été évalué par les pairs et approuvé.
- La documentation et les commentaires nécessaires ont été ajoutés au code.

---

## Itération-13 : Supprimer une tâche

Le récit utilisateur est considéré comme terminé lorsque :

- Le code permettant de supprimer une tâche d'un sprint a été écrit.
- La méthode vérifie que la tâche existe avant la suppression.
- Si la tâche n'existe pas, un message d'erreur approprié est affiché.
- La suppression est confirmée par un message de succès.
- Après suppression, la tâche n'apparaît plus dans la liste des tâches du sprint.
- La suppression est définitive et irréversible.
- Tous les tests unitaires (suppression valide, tâche inexistante) ont été créés et réussis.
- La fonctionnalité a été intégrée à la branche principale de l'application.
- Le code a été évalué par les pairs et approuvé.
- La documentation et les commentaires nécessaires ont été ajoutés au code.

---

## Itération-24 : Documenter le fichier DoR.md (Definition of Ready)

Le récit utilisateur est considéré comme terminé lorsque :

- Le fichier `DoR.md` est créé à la racine du projet avec tous les récits utilisateurs des itérations 1 à 37.
- Chaque récit utilisateur documenté contient les sections : `Description`, `Critères d'acceptation`,
  `Priorité et Points d'histoire`.
- La structure du document est claire avec des titres et sections organisés de manière cohérente.
- Le contenu est vérifié et sans erreur de syntaxe Markdown.
- Toutes les informations des récits utilisateurs sont exactes et à jour.
- Le fichier est commit et push dans le dépôt principal du projet.
- La documentation a été relue et validée par au moins un autre membre de l'équipe.
- Le fichier peut être consulté et utilisé comme référence par tous les membres de l'équipe.

---

## Itération-25 : Documenter le fichier DoD.md (Definition of Done)

Le récit utilisateur est considéré comme terminé lorsque :

- Le fichier `DoD.md` est créé à la racine du projet avec la Definition of Done standard.
- Les DoD spécifiques pour au moins 5 itérations clés sont documentés.
- Tous les critères de validation sont spécifiques, mesurables et testables.
- Le fichier est commit et push dans le dépôt principal du projet.
- La documentation a été relue et validée par au moins un autre membre de l'équipe.
- Le fichier peut être consulté et utilisé comme référence pour les validations futures.

