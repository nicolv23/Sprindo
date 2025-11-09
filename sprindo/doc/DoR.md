# Récits Utilisateurs (Sprint #2)

## Itération-01 : Création du fichier `pom.xml`

### Description

En tant que développeur,  
Je veux créer un fichier `pom.xml` conforme aux standards Maven  
Afin d’automatiser la compilation, l’exécution, les tests et le contrôle qualité du projet Java

### Critères d’acceptation

- Le fichier `pom.xml` est placé à la racine du projet
- Il contient les métadonnées du projet : `groupId`, `artifactId`, `version`, `packaging`
- Il intègre les plugins Maven nécessaires : `compiler`, `exec`, `checkstyle` (profil Google)
- Les commandes `mvn compile`, `mvn exec:java`, `mvn test`, `mvn checkstyle:check` s’exécutent sans erreur
- La configuration est documentée dans le fichier `DoR.md`

### Story Points (estimation en jours)

**5**

### Definition of Ready (DoR)

- [x] Le récit est rédigé selon le format standard (rôle, besoin, objectif)
- [x] Les critères d’acceptation sont clairs et validés
- [x] Les plugins et dépendances nécessaires sont identifiés
- [x] Le fichier `google_checks.xml` est disponible ou prévu
- [x] L’équipe a estimé l’effort nécessaire
- [x] Le récit est approuvé par le Product Owner

---

## Itération-02 : Configuration de la structure du projet avec Maven

### Description

En tant que développeur,  
Je veux configurer la structure du projet avec Maven  
Afin de faciliter le développement, l’intégration continue et la maintenance du projet dans un environnement cohérent

### Critères d’acceptation

- Le projet suit l’arborescence standard Maven : `src/main/java` pour le code source et `src/test/java` pour les tests
- Le fichier `pom.xml` est présent à la racine du projet
- Il contient les métadonnées, propriétés de compilation, dépendances (JUnit 4) et plugins (`compiler`, `exec`, `checkstyle`)
- Les commandes `mvn compile`, `mvn exec:java`, `mvn test`, `mvn checkstyle:check` s’exécutent sans erreur
- La configuration est documentée dans le fichier `DoR.md`

### Story Points (estimation en jours)

**8**

### Definition of Ready (DoR)

- [x] Le récit est rédigé selon le format standard (rôle, besoin, objectif)
- [x] Les critères d’acceptation sont clairs et validés
- [x] Les plugins, dépendances et arborescence attendue sont identifiés
- [x] Le fichier `google_checks.xml` est disponible ou prévu
- [x] L’équipe a estimé l’effort nécessaire
- [x] Le récit est approuvé par le Product

---

## Itération-03 : Documentation du fichier `build.md`

### Description

En tant que développeur,  
Je veux documenter le fichier `build.md`  
Afin de faciliter la prise en main du projet, la compilation, l’exécution et l’accès aux modules techniques comme les statistiques

### Critères d’acceptation

- Le fichier `build.md` est présent dans le dossier `/doc`
- Il explique l’outil de build utilisé (Maven) et sa configuration
- Il décrit la structure du projet : `src/main/java` pour le code source, `src/test/java` pour les tests
- Il inclut les instructions pour compiler, exécuter, tester et vérifier le style de code avec Maven
- Il mentionne les plugins Maven utilisés et les dépendances principales (JUnit)

### Story Points (estimation en jours)

**3**

### Definition of Ready (DoR)

- [x] Le récit est rédigé selon le format standard (rôle, besoin, objectif)
- [x] Les critères d’acceptation sont clairs et validés
- [x] Les outils, plugins et dépendances à documenter sont identifiés
- [x] Le module de statistiques est intégré ou prévu
- [x] L’équipe a estimé l’effort nécessaire
- [x] Le récit est approuvé par le Product Owner

---

## Itération-04 : Implémentation des tests unitaires JUnit4 pour `ProjetImpl`

### Description

En tant que développeur,  
Je veux implémenter des tests unitaires JUnit4 pour la classe `ProjetImpl`  
Afin de garantir la fiabilité du code, détecter les régressions et valider les comportements attendus

### Critères d’acceptation

- Les tests sont écrits avec JUnit4 et placés dans le répertoire `src/test/java`
- Les cas d’ajout, de récupération et de gestion des erreurs sont couverts, y compris les doublons et les identifiants invalides
- Les assertions valident les comportements attendus et les exceptions levées
- Tous les tests s’exécutent avec succès via `mvn test`
- La documentation des tests est ajoutée dans le fichier `build.md`

### Story Points (estimation en jours)

**8**

### Definition of Ready (DoR)

- [x] Le récit est rédigé selon le format standard (rôle, besoin, objectif)
- [x] Les critères d’acceptation sont clairs et validés
- [x] Les cas de test à couvrir sont identifiés et validés
- [x] Le framework de test (JUnit4) est intégré au projet
- [x] L’équipe a estimé l’effort nécessaire
- [x] Le récit est approuvé par le Product

---

## Itération-05 : Implémentation des tests unitaires JUnit4 pour `SprintImpl`

### Description

En tant que développeur,  
Je veux implémenter des tests unitaires JUnit4 pour la classe `SprintImpl`  
Afin de garantir la fiabilité de la gestion des sprints par projet et détecter les erreurs ou régressions

### Critères d’acceptation

- Les tests sont écrits avec JUnit4 et placés dans le répertoire `src/test/java`
- Les cas d’ajout, de récupération et de validation de projet sont couverts, y compris les doublons et les identifiants invalides
- Les assertions valident les comportements attendus et les exceptions levées
- Tous les tests s’exécutent avec succès via `mvn test`
- La documentation des tests est ajoutée dans le fichier `build.md`

### Story Points (estimation en jours)

**6**

### Definition of Ready (DoR)

- [x] Le récit est rédigé selon le format standard (rôle, besoin, objectif)
- [x] Les critères d’acceptation sont clairs et validés
- [x] Les cas de test à couvrir sont identifiés et validés
- [x] Le framework de test (JUnit4) est intégré au projet
- [x] L’équipe a estimé l’effort nécessaire
- [x] Le récit est approuvé par le Product Owner

---

## Itération-06 : Implémentation des tests unitaires JUnit4 pour UtilisateurImpl

### Description

En tant que développeur,
je veux implémenter des tests unitaires complets pour la classe UtilisateurImpl
afin de garantir la fiabilité de la gestion des utilisateurs et détecter les régressions.

### Critères d'acceptation

- Les tests sont implémentés dans le fichier `UtilisateurImplTest.java` dans `src/test/java/ca/uqam/sprindo/`
- Tous les cas d'utilisation sont couverts : ajout, récupération, gestion des doublons, cas d'erreur
- Les tests vérifient l'insensibilité à la casse pour les noms d'utilisateurs
- Les copies défensives de la liste des utilisateurs sont validées
- Les tests d'intégration avec le contrôleur sont inclus
- Tous les tests s'exécutent avec succès via `mvn test`
- La couverture de code est mesurée via JaCoCo

### Story Points (estimation en jours)

**6**

### Definition of Ready (DoR)

- [x] Le récit est rédigé selon le format standard (rôle, besoin, objectif)
- [x] Les critères d’acceptation sont clairs et validés
- [x] Les cas de test à couvrir sont identifiés et validés
- [x] Le framework JUnit4 est intégré au projet
- [x] L’environnement de test est prêt
- [x] L’équipe a estimé l’effort nécessaire
- [x] Le récit est approuvé par le Product Owner

---

## Itération-07 : Implémentation des tests unitaires JUnit4 pour TacheImpl

### Description

En tant que développeur,
je veux implémenter des tests unitaires complets pour la classe TacheImpl
afin de garantir la fiabilité de la gestion des tâches et valider tous les scénarios d'utilisation.

### Critères d'acceptation

- Les tests sont implémentés dans le fichier `TacheImplTest.java` dans `src/test/java/ca/uqam/sprindo/`
- Tous les cas d'utilisation sont couverts : ajout, récupération, assignation, changement de statut, suppression
- Les cas d'erreur sont testés : paramètres null, identifiants invalides, doublons
- Les tests d'intégration avec le contrôleur et la vue sont inclus
- Les copies défensives des listes de tâches sont validées
- Tous les tests s'exécutent avec succès via `mvn test`
- La couverture de code est mesurée via JaCoCo

### Story Points (estimation en jours)

**8**

### Definition of Ready (DoR)

- [x] Le récit est rédigé selon le format standard (rôle, besoin, objectif)
- [x] Les critères d’acceptation sont clairs et validés
- [x] Les cas de test à couvrir sont identifiés et validés
- [x] Le framework JUnit4 est intégré au projet
- [x] L’environnement de test est prêt
- [x] L’équipe a estimé l’effort nécessaire
- [x] Le récit est approuvé par le Product Owner

---

## Itération-08 : Fonctionnement des statistiques globales du projet

## Description

En tant que développeur,
Je veux implémenter une fonctionnalité permettant d’afficher les statistiques globales de tous les projets
Afin d’obtenir une vision d’ensemble de l’activité du système Sprindo (projets, sprints, tâches, utilisateurs).

## Critères d'acceptation

- La méthode afficherStatistiquesGlobales() du contrôleur calcule
- Le nombre total de projets (ProjetImpl)
- Le nombre total de sprints (SprintImpl)
- Le nombre total de tâches (TacheImpl)
- Le nombre total d’utilisateurs (UtilisateurImpl).
- Les résultats sont affichés dans la console via SprindoVueImpl.
- Les valeurs sont correctement comptabilisées même si certains projets n’ont pas encore de sprint.
- L’appel de la méthode est intégré au menu principal (option 11).
- Les tests unitaires de base passent avec succès (StatistiquesTest.java).

### Story Points (estimation en jours)

**5**

### Definition of Ready (DoR)

- [x] Le récit est rédigé selon le format standard (rôle, besoin, objectif)
- [x] Les critères d’acceptation sont clairs et validés
- [x] Les classes et méthodes concernées sont identifiées
- [x] Le contrôleur et la vue sont déjà fonctionnels
- [x] L’équipe a estimé l’effort nécessaire
- [x] Le récit est approuvé par le Product Owner

---

## Itération-09 : Fonctionnement des statistiques d’un sprint spécifique

## Description

En tant que développeur,
Je veux afficher les statistiques détaillées d’un sprint spécifique d’un projet,
Afin de suivre précisément la répartition des tâches et l’implication des développeurs dans ce sprint.

## Critères d'acceptation

- La méthode afficherStatistiquesSprint(String projetId, String sprintId) affiche
- Le nombre total de tâches du sprint
- Le nombre de développeurs actifs distincts
- La répartition des tâches par statut (À faire, En cours, Terminée, etc.).
- Si l’identifiant du projet ou du sprint est invalide, un message d’erreur est généré.
- Si le sprint n’a aucune tâche, un message “Aucune tâche” s’affiche.
- Les données s’affichent dans la console via SprindoVueImpl.
- L’appel de cette méthode est accessible via l’option 12 du menu principal.

### Story Points (estimation en jours)

**6**

### Definition of Ready (DoR)

- [x] Le récit est rédigé selon le format standard (rôle, besoin, objectif)
- [x] Les critères d’acceptation sont clairs et validés
- [x] Les identifiants projet et sprint sont gérés dans le contrôleur
- [x] Les cas d’erreur et de sprint vide sont prévus
- [x] L’équipe a estimé l’effort nécessaire
- [x] Le récit est approuvé par le Product Owner

---

## Itération-10 : Intégration de l’option statistiques dans le menu principal de l’application

## Description

En tant que développeur,
je veux ajouter de nouvelles options dans le menu principal de Sprindo
afin de permettre à l’utilisateur d’accéder facilement aux statistiques globales ou spécifiques à un sprint.

## Critères d'acceptation

Deux nouvelles options sont ajoutées dans SprindoVueImpl.afficherMenu() :

11. Afficher les statistiques globales
12. Afficher les statistiques d’un sprint spécifique
    Le switch dans Main.java traite les cas 11 et 12 pour appeler les méthodes du contrôleur correspondantes.
    Le menu s’affiche correctement après exécution de l’application.
    Aucun conflit ou duplication d’option avec les menus précédents.

### Story Points (estimation en jours)

**8**

### Definition of Ready (DoR)

- [x] Le récit est rédigé selon le format standard (rôle, besoin, objectif)
- [x] Les critères d’acceptation sont clairs et validés
- [x] Les nouvelles options sont définies et testées dans le menu principal
- [x] Les liens vers le contrôleur sont établis
- [x] L’équipe a estimé l’effort nécessaire
- [x] Le récit est approuvé par le Product Owner

---

## Itération-11 : Installation et configuration du plugin Checkstyle

### Description

En tant que développeur,  
Je veux installer et configurer le plugin Checkstyle dans le projet Maven  
Afin d’automatiser le contrôle du style de code et garantir la conformité aux bonnes pratiques Java

### Critères d’acceptation

- Le plugin `maven-checkstyle-plugin` est ajouté au fichier `pom.xml`
- Le fichier `google_checks.xml` est présent dans le projet et correctement référencé
- La commande `mvn checkstyle:check` signale les violations de style sans bloquer la compilation
- Le plugin est compatible avec Java 1.8 et l’encodage UTF-8
- La configuration est documentée dans le fichier `build.md`

### Story Points (estimation en jours)

**7**

### Definition of Ready (DoR)

- [x] Le récit est rédigé selon le format standard (rôle, besoin, objectif)
- [x] Les critères d’acceptation sont clairs et validés
- [x] Le plugin Checkstyle et le fichier `google_checks.xml` sont identifiés
- [x] L’environnement Maven est prêt à intégrer le plugin
- [x] L’équipe a estimé l’effort nécessaire
- [x] Le récit est approuvé par le Product Owner

---

## Itération-12 : Intégration du Checkstyle dans IntelliJ

### Description

En tant que développeur,  
Je veux intégrer le plugin Checkstyle dans IntelliJ  
Afin de visualiser les erreurs de style en temps réel et améliorer la qualité du code dès l’écriture

### Critères d’acceptation

- Le plugin Checkstyle est installé dans IntelliJ via le marketplace ou les paramètres
- Le fichier `google_checks.xml` est référencé dans les paramètres du plugin
- Le plugin est configuré pour analyser automatiquement le code à l’ouverture ou à la sauvegarde des fichiers
- Les violations de style sont visibles dans l’éditeur (soulignement, panneau de problèmes)
- La documentation de l’intégration est ajoutée dans le fichier `build.md`

### Story Points (estimation en jours)

**4**

### Definition of Ready (DoR)

- [x] Le récit est rédigé selon le format standard (rôle, besoin, objectif)
- [x] Les critères d’acceptation sont clairs et validés
- [x] Le plugin Checkstyle et le fichier `google_checks.xml` sont identifiés
- [x] L’environnement IntelliJ est utilisé par l’équipe de développement
- [x] L’équipe a estimé l’effort nécessaire
- [x] Le récit est approuvé par le Product Owner

---

## Itération-13 : Configuration du fichier pom.xml avec l'intégration du Checkstyle

### Description

En tant que développeur,  
Je veux configurer le fichier `pom.xml` avec le plugin Checkstyle  
Afin d’automatiser le contrôle du style de code et assurer la conformité aux bonnes pratiques Java

### Critères d’acceptation

- Le plugin `maven-checkstyle-plugin` est ajouté dans le fichier `pom.xml`
- Le fichier `google_checks.xml` est référencé correctement dans la configuration du plugin
- Le plugin est compatible avec Java 1.8 et l’encodage UTF-8
- La commande `mvn checkstyle:check` signale les violations de style sans bloquer la compilation
- La documentation de cette configuration est ajoutée dans le fichier `build.md`

### Story Points (estimation en jours)

**6**

### Definition of Ready (DoR)

- [x] Le récit est rédigé selon le format standard (rôle, besoin, objectif)
- [x] Les critères d’acceptation sont clairs et validés
- [x] Le plugin Checkstyle et le fichier `google_checks.xml` sont identifiés
- [x] L’environnement Maven est prêt à intégrer le plugin
- [x] L’équipe a estimé l’effort nécessaire
- [x] Le récit est approuvé par le Product Owner

---

## Itération-14 : Documentation du fichier qualite.md

### Description

En tant que développeur,  
je veux documenter le fichier `qualite.md`  
afin de formaliser les pratiques de qualité du projet et garantir leur application tout au long du développement

### Critères d'acceptation

- Le fichier `qualite.md` est présent à la racine du projet ou dans le dossier `docs/`
- Il décrit les outils utilisés pour le contrôle qualité : Checkstyle, JaCoCo, JUnit4
- Il explique les règles de style appliquées (profil Google) et les seuils de couverture attendus
- Il précise les bonnes pratiques de nommage, de structuration du code et de gestion des exceptions
- Il est structuré en Markdown et validé par un membre de l’équipe

### Story Points (estimation en jours)

**5**

### Definition of Ready (DoR)

- [x] Le récit est rédigé selon le format standard (rôle, besoin, objectif)
- [x] Les critères d’acceptation sont clairs et validés
- [x] Les outils qualité à documenter sont identifiés (Checkstyle, JaCoCo, JUnit4)
- [x] Les règles de style et objectifs de couverture sont définis
- [x] L’équipe a estimé l’effort nécessaire
- [x] Le récit est approuvé par le Product Owner

---

## Itération-15 : Documentation du DoR des récits utilisateurs

## Description

En tant que membre de l’équipe,
Je veux rédiger et documenter le fichier DoR.md
Afin de formaliser les conditions d’acceptation initiales de chaque récit utilisateur du Sprint 2.

## Critères d'acceptation

- Le fichier DoR.md est mis à jour avec toutes les nouvelles itérations du Sprint 2.
- Chaque récit utilisateur contient les sections :
- Description, Critères d’acceptation, Priorité, et Story Points.
- Le format Markdown est respecté et lisible.
- Les récits sont numérotés et classés par ordre d’itération.
- Le fichier est ajouté au dépôt GitLab et relu par un membre de l’équipe.

### Story Points (estimation en jours)

**4**

### Definition of Ready (DoR)

- [x] Le récit est rédigé selon le format standard
- [x] Les critères d’acceptation sont validés
- [x] Le contenu à documenter est complet
- [x] L’équipe a estimé l’effort nécessaire
- [x] Le récit est approuvé par le Product Owner

---

## Itération-16 : Documentation du DoD des récits utilisateurs complétés (Definition of Done)

## Description

En tant que membre de l’équipe,
Je veux rédiger le fichier `DoD.md`
Afin de documenter les critères de complétion et de validation des récits utilisateurs réalisés dans le Sprint 2.

## Critères d'acceptation

- Le fichier DoD.md est créé ou mis à jour avec tous les récits terminés du Sprint 2.
- Chaque itération documentée indique les critères de validation, les tests passés, et les livrables associés.
- Le contenu est complet, sans erreur de syntaxe Markdown.
- Le fichier est versionné dans GitLab et validé par un membre du Scrum Master.
- Les sections “Fichiers modifiés”, “Tests associés”, et “Résultats observés” sont complétées.

### Story Points (estimation en jours)

**4** 

### Definition of Ready (DoR)

- [x] Le récit est rédigé selon le format standard
- [x] Les critères d’acceptation sont clairs et validés
- [x] Les sections DoD sont définies et prêtes à être remplies
- [x] L’équipe a estimé l’effort nécessaire
- [x] Le récit est approuvé par le Product Owner

---

## Itération-17 : Intégration des tests unitaires pour les fonctionnalités de statistiques

## Description

En tant que développeur,
Je veux rédiger les tests unitaires JUnit 4 couvrant les fonctionnalités de statistiques globales et de sprint
spécifique,
Afin de garantir la fiabilité et la stabilité du module de statistiques.

## Critères d'acceptation

- Le fichier StatistiquesTest.java est créé dans src/test/java/ca/uqam/sprindo/.
- Les cas suivants sont testés:
    - Projet sans sprint
    - Sprint sans tâche
    - Plusieurs tâches d’un même statut
    - Sprint avec tâches de statuts variés
    - Statistiques globales avec plusieurs projets.
- Tous les tests passent avec succès (mvn test).
- La couverture JaCoCo est générée et visible dans target/site/jacoco/index.html.

### Story Points (estimation en jours)

**8** 

### Definition of Ready (DoR)

- [x] Le récit est rédigé selon le format standard (rôle, besoin, objectif)
- [x] Les critères d’acceptation sont clairs et validés
- [x] Les classes de test et cas de test sont identifiés
- [x] Le framework JUnit4 est intégré au projet
- [x] L’équipe a estimé l’effort nécessaire
- [x] Le récit est approuvé par le Product Owner

---

## Itération-18 : Intégration de l’outil JaCoCo pour suivre les états des tests unitaires

### Description

En tant que développeur,  
Je veux intégrer l’outil JaCoCo dans le projet Maven  
Afin de suivre la couverture des tests unitaires et améliorer la qualité du code

### Critères d’acceptation

- Le plugin `jacoco-maven-plugin` est ajouté au fichier `pom.xml`
- Le rapport de couverture est généré automatiquement après l’exécution des tests via `mvn test`
- Le rapport est accessible dans le répertoire `target/site/jacoco` et consultable via un navigateur (`index.html`)
- Il inclut les métriques de couverture par classe, méthode et ligne
- La documentation de l’intégration est ajoutée dans le fichier `build.md`

### Story Points (estimation en jours)

**7**

### Definition of Ready (DoR)

- [x] Le récit est rédigé selon le format standard (rôle, besoin, objectif)
- [x] Les critères d’acceptation sont clairs et validés
- [x] Le plugin JaCoCo est identifié et compatible avec le projet Maven
- [x] L’équipe a estimé l’effort nécessaire
- [x] Le récit est approuvé par le Product Owner

### Definition of Done (DoD)

- [x] Le plugin `jacoco-maven-plugin` est intégré dans le fichier `pom.xml`
- [x] Le rapport de couverture est généré sans erreur après `mvn test`
- [x] Le rapport est accessible via le fichier `index.html` dans `target/site/jacoco`
- [x] Les métriques de couverture sont visibles par classe, méthode et ligne
- [x] La documentation est ajoutée dans `build.md`
- [x] Le code est validé par les pairs
- [x] Les commits sont poussés sur la branche du sprint

---

## Itération-19 : Configuration du plugin JaCoCo dans `pom.xml`

### Description

En tant que développeur,  
Je veux configurer le plugin `JaCoCo` dans le fichier `pom.xml`  
Afin de suivre la couverture des tests unitaires et améliorer la qualité du code

### Critères d’acceptation

- Le plugin `jacoco-maven-plugin` est ajouté dans la section `<plugins>` du fichier `pom.xml`
- Il est configuré pour s’exécuter lors des phases `prepare-agent` et `report`
- Le rapport de couverture est généré automatiquement après l’exécution des tests via `mvn test`
- Le rapport est accessible dans le répertoire `target/site/jacoco/index.html`
- La documentation de cette configuration est ajoutée dans le fichier `build.md`

### Story Points (estimation en jours)

**4**

### Definition of Ready (DoR)

- [x] Le récit est rédigé selon le format standard (rôle, besoin, objectif)
- [x] Les critères d’acceptation sont clairs et validés
- [x] Le plugin JaCoCo et ses phases d’exécution sont identifiés
- [x] L’environnement Maven est prêt à intégrer le plugin
- [x] L’équipe a estimé l’effort nécessaire
- [x] Le récit est approuvé par le Product Owner

---

## Itération-20 : Documentation du fichier test.md pour l’analyse des tests unitaires

### Description

En tant que développeur,  
Je veux configurer le plugin `JaCoCo` dans le fichier `pom.xml`  
Afin de suivre la couverture des tests unitaires et améliorer la qualité du code

### Critères d’acceptation

- Le plugin `jacoco-maven-plugin` est ajouté dans la section `<plugins>` du fichier `pom.xml`
- Il est configuré pour s’exécuter lors des phases `prepare-agent` et `report`
- Le rapport de couverture est généré automatiquement après l’exécution des tests via `mvn test`
- Le rapport est accessible dans le répertoire `target/site/jacoco/index.html`
- La documentation de cette configuration est ajoutée dans le fichier `build.md`

### Story Points (estimation en jours)

**4**

### Definition of Ready (DoR)

- [x] Le récit est rédigé selon le format standard (rôle, besoin, objectif)
- [x] Les critères d’acceptation sont clairs et validés
- [x] Le plugin JaCoCo et ses phases d’exécution sont identifiés
- [x] L’environnement Maven est prêt à intégrer le plugin
- [x] L’équipe a estimé l’effort nécessaire
- [x] Le récit est approuvé par le Product Owner

---

## Itération-21 : Correction des erreurs majeures avec CheckStyle

### Description

En tant que développeur,  
Je veux corriger les erreurs majeures identifiées par Checkstyle  
Afin de garantir un code propre, cohérent et conforme aux standards définis par le profil Google

### Critères d’acceptation

- Les erreurs de style détectées par `mvn checkstyle:check` sont analysées et classées par gravité
- Les violations majeures (indentation, noms de classes, méthodes, variables, complexité, etc.) sont corrigées dans l’ensemble du projet
- Les fichiers modifiés sont revus pour garantir l’absence d’impact fonctionnel
- La commande `mvn checkstyle:check` s’exécute sans générer d’erreurs majeures
- Les modifications sont documentées dans `build.md` ou `test.md` selon les fichiers concernés

### Story Points (estimation en jours)

**6**

### Definition of Ready (DoR)

- [x] Le récit est rédigé selon le format standard (rôle, besoin, objectif)
- [x] Les critères d’acceptation sont clairs et validés
- [x] Le profil Google (`google_checks.xml`) est disponible et intégré
- [x] Les erreurs majeures sont identifiées via `mvn checkstyle:check`
- [x] L’équipe a estimé l’effort nécessaire
- [x] Le récit est approuvé par le Product Owner

---

## Itération-22 : Mise à jour du fichier Equipe.md

## Description

En tant que membre de l’équipe,
Je veux mettre à jour le fichier `Equipe.md`,
Afin d’y préciser les rôles, responsabilités et contributions de d'un membre pour le Sprint 2 du projet `Sprindo`.

## Critères d'acceptation

- Le fichier Equipe.md du dossier `/doc/` contient :
    - La section Objectif du Sprint 2 ;
    - La section Rôles et Contributions – Sprint 2 pour chaque membre (PO, SM, développeurs) ;
    - La sous-section Collaboration et Validation résumant la fin du sprint.
- Le contenu reprend les informations validées sur Jira.
- Le format Markdown est clair, cohérent et conforme aux standards du projet.
- Le fichier est ajouté, commité et poussé dans la branche `sprindo2_statistique`.
- Le document est validé par le Scrum Master avant la revue de sprint.

### Story Points (estimation en jours)

**2**

### Definition of Ready (DoR)
- [x] Le récit est rédigé selon le format standard (rôle, besoin, objectif)
- [x] Les critères d’acceptation sont clairs et validés
- [x] Les sections et rôles à documenter sont identifiés
- [x] L’équipe a estimé l’effort nécessaire
- [x] Le récit est approuvé par le Product Owner

---

## Itération-23 : Garantir la mise à jour des statistiques après chaque modification

### Description

En tant que développeur,  
Je veux garantir que les statistiques sont automatiquement mises à jour après chaque modification des données  
Afin de fournir aux utilisateurs des indicateurs fiables, cohérents et toujours à jour

### Critères d’acceptation

- Les opérations sur les projets, sprints, tâches et utilisateurs déclenchent une mise à jour des statistiques
- Les méthodes `afficherStatistiquesGlobales()` et `afficherStatistiquesSprint(...)` reflètent les données actualisées immédiatement
- Les tests unitaires et d’intégration valident le recalcul des statistiques après chaque opération
- Les appels aux méthodes de calcul sont intégrés dans le contrôleur sans duplication ni impact sur les performances
- Les modifications sont documentées dans `build.md` ou `test.md` selon qu’elles concernent la logique ou les tests

### Story Points (estimation en jours)

**7**

### Definition of Ready (DoR)

- [x] Le récit est rédigé selon le format standard (rôle, besoin, objectif)
- [x] Les critères d’acceptation sont clairs et validés
- [x] Les opérations déclencheuses et les méthodes de calcul sont identifiées
- [x] L’environnement de test est prêt pour valider les mises à jour
- [x] L’équipe a estimé l’effort nécessaire
- [x] Le récit est approuvé par le Product

---

## Itération-24 : Écriture du rapport pour le Sprint 2

### Description

En tant que développeur,  
je veux rédiger le rapport du Sprint 2  
afin de synthétiser les actions réalisées, les difficultés rencontrées et les axes d’amélioration pour les prochains sprints

### Critères d'acceptation

- Le rapport du Sprint 2 est rédigé dans un fichier `Rapport_Sprint_2.pdf` placé dans le dossier `doc/`
- Il présente les objectifs du sprint, les tâches réalisées, les points bloquants et les solutions apportées
- Il inclut les métriques clés : couverture de test, conformité Checkstyle, avancement des récits utilisateurs
- Il propose des recommandations pour améliorer l’organisation ou les pratiques techniques
- Le rapport est relu et validé par au moins un membre de l’équipe

### Story Points (estimation en jours)

**5**

### Definition of Ready (DoR)

- [x] Le récit est rédigé selon le format standard (rôle, besoin, objectif)
- [x] Les critères d’acceptation sont clairs et validés
- [x] Les éléments à inclure dans le rapport sont identifiés
- [x] Les métriques du sprint sont disponibles ou en cours de collecte
- [x] L’équipe a estimé l’effort nécessaire
- [x] Le récit est approuvé par le Product Owner


## ----------------------------------------------------------------------------------------------------------

# Récits Utilisateurs (Sprint #1)

## Itération-01 : Créer la structure du projet selon le modèle MVC

### Description

En tant que développeur,
je veux créer la structure du projet selon le modèle MVC (Modèle-Vue-Contrôleur).
afin de faciliter l’organisation du code et la maintenance de l’application Sprindo.

### Critères d'acceptation

- Les dossiers principaux sont créés :
    - Modele pour les classes de données (`Projet`, `Sprint`, `Tache`, `Utilisateur`)
    - Vue pour les interfaces et classes d’affichage (`SprindoVue`, `SprindoVueImpl`)
    - Controleur pour la logique métier (`SprindoController`, `SprindoControllerImpl`)

- Chaque package contient au moins une classe vide correspondant à son rôle.
- Les classes et interfaces respectent les conventions de nommage Java.
- Le projet peut être compilé sans erreur avec cette structure.

**Priorité** : Medium

**Story Points** : 5

---

## Itération-18 : Création du modèle Projet.java

### Description

En tant que développeur,
je veux modéliser un projet avec ses attributs (id, nom, description)
afin de pouvoir démarrer la gestion des sprints et des tâches dans l’application.

### Critères d'acceptation

- La classe Projet contient uniquement les attributs spécifiés (`id`, `nom`,  `description`).
  -L’identifiant (id) doit être unique pour chaque projet.
- Un constructeur est disponible pour initialiser tous les attributs.
  -Des getters et setters permettent de lire et modifier les attributs.
- La méthode toString() affiche toutes les informations du projet de manière lisible.

**Priorité** : Medium

**Story Points** : 7

---

## Itération-2 : Implémentation de ProjetImpl

### Description

En tant que développeur,
je veux implémenter la classe ProjetImpl avec les méthodes pour ajouter, récupérer et lister les projets
afin de gérer efficacement les projets dans l’application Sprindo.

### Critères d'acceptation

- La classe ProjetImpl existe dans le package `Modele.impl`.
- Méthodes implémentées :
    - void ajouterProjet(Projet p) : ajoute un projet dans la liste.
    - Projet getProjet(String projetId) : retourne un projet par son identifiant.
    - List<Projet> getProjets() : retourne la liste complète des projets.
- Vérification des entrées faite: p et p.getId() ne doivent pas être null.
- Aucun projet avec un id déjà existant ne doit être ajouté.
- Les méthodes ne provoquent pas d’erreurs si aucun projet n’existe.
- ProjetImpl peut être utilisée par le contrôleur (SprindoControllerImpl) pour manipuler les projets.

**Priorité** : Medium

**Story Points** : 8

---

## Itération-4 : Ajouter un projet

### Description

En tant que développeur,
je veux ajouter un projet
afin de planifier le travail sur une période donnée.

### Critères d'acceptation

- Lorsqu’on saisit les informations du projet (id, nom, description) et qu’on les valide, le projet est enregistré et
  ajouté à la liste.
- Si l’ID du projet existe déjà, un message d’erreur s’affiche.
- Le projet ne peut pas être ajouté si :
- Son id existe déjà
    - Le nom est vide
    - La description est vide
      -Le nouveau projet est immédiatement visible dans la liste des projets via afficherProjets()

**Priorité** : High

**Story Points** : 9

---

## Itération-5 : Afficher la liste des projets

### Description

En tant que développeur,
je veux afficher la liste de tous les projets,
afin d’avoir une vue globale sur l’ensemble des projets créés.

### Critères d'acceptation

- La méthode afficherProjets() affiche correctement tous les projets enregistrés.
- L’affichage comprend au minimum : l’identifiant, le nom et la description de chaque projet.
- Si aucun projet n’existe, un message explicite informe l’utilisateur.
- Chaque projet peut aussi être affiché individuellement via afficherProjet(String id).

**Priorité** : Medium

**Story Points** : 8

---

## Itération-22 : Développement de la classe SprindoVue

### Description

En tant que développeur,
je veux créer la classe SprindoVue (interface et implémentation)
afin de gérer l’affichage des projets, sprints et tâches dans l’application Sprindo (partie Vue du modèle MVC).

### Critères d'acceptation

- L’interface `SprindoVue` est définie avec les méthodes :
    - `void afficherMenu()` : affiche le menu principal de l’application.
    - `void afficherProjet(Projet projet)` / `void afficherProjets(List<Projet> projets)`
    - `void afficherSprint(Sprint sprint)` / `void afficherSprints(List<Sprint> sprints)`
    - `void afficherTache(Tache tache)` / `void afficherTaches(List<Tache> taches)`
    - `void afficherUtilisateur(Utilisateur utilisateur)`

- La classe `SprindoVueImpl` implémente cette interface.
- Les méthodes affichent les informations de manière claire et lisible dans la console.
- L’interface peut être utilisée par le contrôleur (`SprindoControllerImpl`) pour l’affichage.
- Pas de logique métier dans la Vue, uniquement affichage.

**Priorité** : Medium

**Story Points** : 7

---

## Itération-19 : Création du modèle Sprint.java

### Description

En tant que développeur,
je veux modéliser un sprint avec ses attributs (id, numéro, objectif, date de début et date de fin)
afin de pouvoir le gérer dans les projets et sprints de l’application Sprindo.

### Critères d'acceptation

- La classe modèle Sprint contient uniquement les attributs spécifiés (`id`, `numero`, `objectif`, `dateDebut`,
  `dateFin`).
- Les getters et setters sont générés pour chaque attribut.
- Un constructeur est disponible pour initialiser tous les attributs.
- La méthode toString() doit afficher toutes les informations du sprint.

**Priorité** : Low

**Story Points** : 3

---

## Itération-15 : Implémentation de SprintImpl

### Description

En tant que développeur,
je veux implémenter la classe SprintImpl avec les méthodes pour ajouter un sprint à un projet, récupérer un sprint et
lister les sprints d’un projet
afin de gérer efficacement les sprints dans l’application Sprindo.

### Critères d'acceptation

- La classe SprintImpl existe dans le package `Modele.impl`.
- Méthodes implémentées :
    - `void ajouterSprint(String projetId, Sprint s)` : ajoute un sprint à un projet donné.
    - `Sprint getSprint(String projetId, String sprintId)` : retourne un sprint spécifique à partir de l’identifiant du
      projet et du sprint.
    - `List<Sprint> getSprintsParProjet(String projetId)` : retourne tous les sprints d’un projet.
- Vérification des entrées : `projetId` et `Sprint` non nuls pour `ajouterSprint`.
- Les méthodes ne provoquent pas d’erreurs lorsqu’un projet n’existe pas ou n’a pas de sprint.
- La classe peut être utilisée par le contrôleur (`SprindoControllerImpl`) pour manipuler les sprints.

**Priorité** : Medium

**Story Points** : 6

---

## Itération-29 : Documenter le fichier Équipe.md

### Description

En tant que propriétaire du produit (PO),
je veux documenter le fichier Équipe.md avec les rôles, les membres et la charte de l’équipe
Afin de partager clairement les responsabilités et les règles de fonctionnement de l’équipe.

### Critères d'acceptation

- Le fichier **Équipe.md** existe à la racine du projet.
- Le fichier contient :
    - La liste des membres de l’équipe avec leur rôle (ex : développeur, scrum master, etc.).
    - La charte de l’équipe décrivant les bonnes pratiques et les règles de collaboration.
- Le contenu est clair, lisible et structuré avec des titres et des sections.
- Les informations peuvent être utilisées pour référence par tous les membres du projet.

**Priorité** : Low

**Story Points** : 4

---

## Itération-11 : Développer le programme principal (menu interactif)

### Description

En tant que utilisateur de l'application en ligne de commande,
je veux un menu interactif dans Main.java avec un système de choix via switch,
afin de pouvoir naviguer facilement entre les fonctionnalités principales du projet (ajouter, afficher, modifier,
supprimer…).

### Fonctionnalités attendues dans le menu

Le menu doit permettre à l'utilisateur de :

1. Ajouter un projet
2. Afficher la liste des projets
3. Ajouter un sprint à un projet
4. Afficher les sprints d'un projet
5. Ajouter une tâche à un sprint
6. Afficher les tâches d'un sprint
7. Assigner une tâche à un utilisateur
8. Modifier le statut d'une tâche
9. Supprimer une tâche
10. Quitter l'application

### Critères d'acceptation

- Un menu s’affiche à l’exécution de l’application (dans Main.java), listant les options disponibles.
- L’utilisateur peut entrer un numéro ou une commande correspondant à une action.
- L’implémentation utilise une structure **switch** pour gérer les choix.
- Chaque action déclenche l’appel de la méthode ou du service correspondant.
- Le menu se répète (boucle) jusqu’à ce que l’utilisateur choisisse de quitter.
- Les entrées invalides sont gérées proprement avec un message d’erreur.
- Le code est structuré, lisible, et respecte les conventions du projet.

**Priorité** : Highest

**Story Points** : 10

---

## Itération-6 : Ajouter un sprint à un projet

### Description

En tant que développeur,
je veux ajouter un sprint à un projet,
afin de planifier le travail sur une période donnée.

### Critères d'acceptation

- Lorsqu’on saisit les informations du sprint (nom, date de début, date de fin) et qu’on le valide, le sprint est
  enregistré et affiché dans la liste des sprints du projet.
- Si l’ID du projet n’existe pas, un message d’erreur s’affiche.
- Le sprint ne peut pas être créé si :
    - Le nom est vide
    - Les dates sont invalides (ex. : date de fin antérieure à la date de début)
- Le nouveau sprint est immédiatement visible dans la liste des sprints du projet.

**Priorité** : High

**Story Points** : 8

---

## Itération-7 : Afficher les sprints d'un projet

### Description

En tant que développeur,
je veux afficher la liste des sprints d’un projet,
afin de visualiser les périodes de travail planifiées et leur état dans les délais respectés.

### Critères d'acceptation

- Lorsqu’on accède à un projet, la liste des sprints associés est affichée avec leurs informations principales :
    - Nom
    - Date de début
    - Date de fin
    - Statut
- Si le projet ne contient aucun sprint, un message indiquant "Aucun sprint disponible" s’affiche.
- Si l’ID du projet n’existe pas, un message d’erreur s’affiche.
- Les sprints sont affichés dans l’ordre chronologique (par date de début croissante).

**Priorité** : Medium

**Story Points** : 7

---

## Itération-14 : Quitter l'application

### Description

En tant que développeur,
je veux pouvoir quitter l’application,
afin de mettre fin à ma session de travail en toute sécurité.

### Critères d'acceptation

- Lorsqu’on sélectionne l’option 10 : "Quitter", l’application ferme et le programme se termine.
- Aucune action ne doit rester en cours ou en mémoire après la fermeture.
- En cas d’échec, un message d’erreur explicite s’affiche.

**Priorité** : Lowest

**Story Points** : 2

---

## Itération-36 : Faire la documentation du fichier Style.md (Guide de style de codage)

### Description

En tant que propriétaire du produit (PO),
je veux documenter le fichier Style.md avec les conventions de codage,
afin de garantir la cohérence, la lisibilité et la maintenabilité du code dans tout le projet.

### Critères d'acceptation

Le fichier `Style.md` doit :

- Être présent à la racine du projet.
- Contenir les sections suivantes :
    - Indentation et gestion des espaces.
    - Conventions de nommage (classes, méthodes, variables, constantes).
    - Organisation des classes.
    - Règles de documentation JavaDoc.
    - Bonnes pratiques générales (noms explicites, lignes limitées à 100 caractères, etc.).
- Être clair, lisible et structuré avec des titres et sous-titres.
- Être utilisable comme référence par tous les membres de l’équipe technique.
- Être cohérent dans la forme avec les autres fichiers Markdown du projet.

**Priorité** : Low

**Story Points** : 3

---

## Itération-37 : Documenter le rapport de synthèse avec des captures d’écran dans un fichier Markdown

### Description

En tant que membre de l’équipe projet,  
je veux compléter le rapport de synthèse dans un fichier `Rapport.md`  
en y intégrant les captures d’écran des fonctionnalités clés de l’application Sprindo,  
afin d’illustrer visuellement le fonctionnement de l’outil et de faciliter sa compréhension par toutes les parties
prenantes.

### Critères d'acceptation

Le rapport synthèse doit :

- Être présent à la racine du projet.
- Contenir les captures d’écran illustrant les **fonctionnalités suivantes** :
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
- Intégrer chaque capture d’écran dans une section dédiée, avec :
    - Un **titre clair** (ex. "1. Ajouter un projet")
    - Une **description concise** de la fonctionnalité
- Être lisible et structuré avec des **titres** et **sous-titres**.
- Être utilisable comme **support de démonstration** ou documentation interne.

**Priorité** : Medium

**Story Points** : 6

---

## Iteration-20 : Création du modèle Tache.java

### Description

En tant que développeur,
je veux modéliser une tâche avec ses attributs (id, titre, description, statut, assigné) afin de pouvoir la gérer dans
les sprints.

### Critères d'acceptation

- La classe contient uniquement les attributs spécifiés dans l’énoncé (id, titre, description, statut, assigneA).
- Getters et setters générés pour chaque attribut.
- Constructeur complet disponible.
- La méthode toString affiche toutes les informations d’une tâche.

**Priorité** : Low

**Story Points** : 2

---

## Iteration-16 : Implémentation de TacheImpl

### Description

En tant que développeur,
je veux pouvoir ajouter afficher, assigner, modifier et supprimer des tâches dans un sprint afin de suivre l’avancement
du projet.

### Critères d'acceptation

- ajouterTache ajoute une tâche si l’ID est unique.
- getTache retourne une tâche précise ou null.
- getTachesParSprint retourne toutes les tâches d’un sprint.
- assignerTache associe un utilisateur à la tâche (erreur si utilisateur inexistant).
- changerStatut modifie le statut de la tâche.
- supprimerTache retire une tâche définitivement.
- Chaque action est testée avec cas normal + cas d’erreur.

**Priorité** : High

**Story Points** : 8

---

## Iteration-8 : Ajouter une tâche à un sprint

### Description

En tant que développeur,
je veux ajouter une tâche dans un sprint existant,
afin de détailler le travail à accomplir et de suivre son avancement.

### Critères d'acceptation

- Lors de la création, il est obligatoire de saisir : ID de la tâche, titre, description, et statut initial.
- La tâche est correctement enregistrée et rattachée au sprint choisi.
- Si l’ID de la tâche existe déjà dans ce sprint, un message d’erreur s’affiche et la tâche n’est pas ajoutée.
- Une fois ajoutée, la tâche apparaît dans la liste des tâches du sprint.
- La tâche peut être créée avec ou sans utilisateur assigné (optionnel).

**Priorité** : Medium

**Story Points** : 7

---

## Iteration-9 : Afficher les tâches d’un sprint

### Description

En tant que développeur,
je veux consulter la liste des tâches d’un sprint,
afin de suivre l’avancement du travail et visualiser les responsabilités.

### Critères d'acceptation

- Lorsque je saisis l’ID du projet et de son sprint, la liste des tâches de ce sprint est affichée en console.
- Pour chaque tâche, les informations suivantes sont visibles : ID, titre, description, statut, et utilisateur assigné(
  s’il y en a un).
- Si le sprint n’a aucune tâche, un message « Aucune tâche trouvée » s’affiche.
- Si l’ID du projet ou du sprint est invalide, un message d’erreur s’affiche.

**Priorité** : Medium

**Story Points** : 5

---

## Iteration-12 : Modifier le statut d’une tâche

### Description

En tant que développeur,
je veux modifier le statut d’une tâche (par ex. TODO, EN_COURS, TERMINE),
afin de mettre à jour son avancement dans le sprint.

### Critères d'acceptation

- Lorsqu’on choisit une tâche et qu’on modifie son statut, le nouveau statut est enregistré et affiché.
- Si l’ID de la tâche n’existe pas, un message d’erreur s’affiche.
- Le statut n’accepte pas une valeur vide ou invalide.
- Le changement est immédiatement visible lors de l’affichage de la liste des tâches.

**Priorité** : Low

**Story Points** : 4

---

## Itération-21 : Création du modèle Utilisateur.java

### Description

En tant que développeur,
je veux modéliser un utilisateur avec ses attributs (nom, rôle)
afin de pouvoir assigner des tâches à des utilisateurs spécifiques dans l'application Sprindo.

### Critères d'acceptation

- La classe modèle Utilisateur contient uniquement les attributs spécifiés (nom, rôle).
- Les getters et setters sont générés pour chaque attribut.
- Un constructeur est disponible pour initialiser tous les attributs.
- La méthode toString() doit afficher toutes les informations de l'utilisateur.

**Priorité** : Medium

**Story Points** : 7

---

## Itération-17 : Implémentation de UtilisateurImpl

### Description

En tant que développeur,
je veux implémenter la classe UtilisateurImpl avec les méthodes pour ajouter, récupérer et lister les utilisateurs
afin de gérer efficacement les utilisateurs dans l'application Sprindo.

### Critères d'acceptation

- La classe UtilisateurImpl existe dans le package Modele.impl.
- Méthodes implémentées :
  boolean ajouterUtilisateur(Utilisateur u) : ajoute un utilisateur s'il n'existe pas déjà.
  Utilisateur getUtilisateur(String nom) : retourne un utilisateur spécifique à partir de son nom.
  List<Utilisateur> getUtilisateurs() : retourne tous les utilisateurs.
- Vérification des doublons : un utilisateur ne peut pas être ajouté s'il existe déjà avec le même nom.
- Les méthodes ne provoquent pas d'erreurs lorsqu'un utilisateur n'existe pas.
- La classe peut être utilisée par le contrôleur (SprindoControllerImpl) pour manipuler les utilisateurs.

**Priorité** : High

**Story Points** : 8

---

## Itération-10 : Assigner une tâche à un utilisateur

### Description

En tant que développeur,
je veux assigner une tâche à un utilisateur existant,
afin de répartir le travail et clarifier les responsabilités dans l'équipe.

### Critères d'acceptation

- Lorsqu'on sélectionne une tâche et un utilisateur, la tâche est assignée à cet utilisateur.
- Si l'utilisateur n'existe pas, un message d'erreur s'affiche et l'assignation n'est pas effectuée.
- Si la tâche n'existe pas, un message d'erreur s'affiche.
- L'assignation est immédiatement visible lors de l'affichage de la tâche
- L'utilisateur assigné peut être modifié ultérieurement.

**Priorité** : Medium

**Story Points** : 7

---

## Itération-13 : Supprimer une tâche

### Description

En tant que développeur,
je veux supprimer une tâche d'un sprint,
afin de maintenir la liste des tâches à jour et supprimer les entrées obsolètes.

### Critères d'acceptation

- Lorsqu'on sélectionne une tâche à supprimer, elle est retirée définitivement du sprint.
- Si la tâche n'existe pas, un message d'erreur s'affiche.
- La suppression est confirmée par un message de succès.
- Après suppression, la tâche n'apparaît plus dans la liste des tâches du sprint.
- La suppression est irréversible.

**Priorité** : Medium

**Story Points** : 5

---

## Itération-24 : Faire la documentation du fichier DoR.md (Definition of Ready)

### Description

En tant que développeur,
je veux documenter le fichier avec la Definition of Ready,
afin de garantir que chaque récit utilisateur est suffisamment défini et peut être pris en charge par l'équipe pour une
itération.

### Critères d'acceptation

- Le fichier DoR.md existe à la racine du projet.
- Le fichier contient tous les récits utilisateurs des itérations précédentes avec leur description complète.
- Chaque récit utilisateur suit le format standard (Description, Critères d'acceptation, Priorité, Points d'histoire).
- La documentation est structurée avec des titres et sections clairs.
- Les informations sont à jour et reflètent l'état actuel du backlog.
- Le fichier peut être utilisé comme référence par tous les membres de l'équipe.

**Priorité** : Moyenne

**Story Points** : 3

---

## Itération-25 : Faire la documentation du fichier DoD.md (Definition of Done)

## Description

En tant que développeur,
je veux documenter le fichier DoD.md avec la Definition of Done,
afin de garantir que chaque récit utilisateur terminé respecte les critères de qualité et est prêt pour la livraison.

## Critères d'acceptation

- Le fichier DoD.md existe à la racine du projet.
- Le fichier contient la Definition of Done standard pour tous les récits utilisateurs.
- Des DoD spécifiques sont documentés pour les itérations clés.
- La documentation est structurée avec des titres et sections clairs.
- Les critères de validation sont spécifiques, mesurables et testables.
- Le fichier peut être utilisé comme référence par tous les membres de l'équipe.

**Priorité** : Moyenne

**Story Points** : 3
