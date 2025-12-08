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
