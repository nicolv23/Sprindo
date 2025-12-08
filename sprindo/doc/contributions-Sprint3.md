# Contributions – Sprint 3

Déclaration de contribution de chaque membre de l’équipe.  
La somme des contributions est égale à **100 %** et 
chaque étudiant a une contribution supérieure ou égale à la moyenne.

| Code permanent | Nom           | Prénom        | Contribution (%) |
|----------------|---------------|---------------|------------------|
| LAZN80120000   | Lazarte Vela  | Nicolas David | 33.34 %          |
| DATY65290304   | Stephy Datcha | Yehi Audrey   | 33.33 %          |
| OUAF73280300   | Ouakkouche    | Fawzi         | 33.33 %          |

---

## Règles respectées

- La somme des contributions est **100 %**.
- Chaque membre a une contribution ≥ moyenne (moyenne = 25 %).
- Les rôles et responsabilités sont clairement identifiés.  
- Les contributions sont alignées avec les objectifs du Sprint 3 (CI/CD, qualité du code, documentation, livraison).
- Les récits utilisateurs rédigés et les fonctionnalités implémentées sont directement reliés aux besoins du projet.
- La validation des contributions a été effectuée par revue de code et approbation du Product Owner.

---

## Détails des contributions

### Nicolas David Lazarte Vela (33.34 %)
- **Récits utilisateurs rédigés et documentés :**
    - Création du fichier `README-CI.md` pour documenter le pipeline CI/CD et les plugins Maven.
    - Ajout du récit utilisateur pour la configuration du plugin **JaCoCo** avec seuils de couverture à 90 %.
    - Rédaction du récit utilisateur pour l’attribution du rôle **Developer** à 
    - l’enseignant et au correcteur sur GitLab.
    - Rédaction du récit utilisateur pour la création du fichier `Contributions-Sprint3.md`.
    - Rédaction du récit utilisateur pour protéger la branche `main` afin de respecter les pratiques CI/CD.
    - Rédaction du récit utilisateur pour ajouter toutes les jobs de compilation du projet.
    - Rédaction du récit utilisateur pour construire le JAR final.
    - Rédaction du récit utilisateur pour exécuter en parallèle les jobs CheckStyle, PMD et SpotBugs.
    - Rédaction du récit utilisateur pour corriger toutes les anomalies majeures détectées par SpotBugs.
    - Rédaction du récit utilisateur pour configurer le plugin **PiTest** pour les tests de mutation.
    - Rédaction du récit utilisateur pour générer le rapport des tests de mutation 
    - et améliorer le score à au moins 80 %.

- **Fonctionnalités et tâches réalisées :**
    - Configuration et correction du fichier `.gitlab-ci.yml` (jobs `pages`, règles d’exécution, artefacts).
    - Mise en place et documentation des jobs d’analyse statique (Checkstyle, PMD, SpotBugs).
    - Ajout et configuration des tests de mutation avec **PiTest**.
    - Amélioration du score des tests de mutation à 80%.
    - Rédaction détaillée de la documentation CI/CD (Sprint 3) avec
    - explication des étapes, artefacts et bonnes pratiques.
    - Définition des règles de validation et qualité (seuils JaCoCo, robustesse PiTest, revue de code).
    - Participation active aux revues de code et validation des demandes de fusion (Merge Requests).

---

### Stephy Datcha Yehi Audrey (33.33 %)
- **Récits utilisateurs rédigés et documentés :**
    - Rédaction de la User Story pour la création du fichier .gitlab-ci.yml incluant les stages obligatoires du Sprint 3.
    -  Élaboration du récit utilisateur pour la configuration de l’image Docker Maven + Java 21 utilisée dans tous les 
jobs CI. 
    - Rédaction du récit utilisateur documentant le déclenchement automatique du pipeline lors d’un push sur une branche 
de développement.
    -  Création de la User Story pour l’exécution automatique du pipeline lors de la création d’une Merge Request vers 
la branche main.
    -  Rédaction du récit utilisateur portant sur la configuration du plugin Checkstyle, incluant règles Google et étape
validate.
    -  Rédaction de la User Story pour l’ajout et la configuration du plugin Surefire, garantissant l’exécution fiable
des tests unitaires.
    -  Rédaction du récit utilisateur concernant l’objectif de couverture minimale de 90 % via JaCoCo.
    -  Rédaction du récit utilisateur pour la génération automatique du rapport des tests unitaires dans GitLab CI.
    -  Création de la User Story détaillée pour la génération complète de la JavaDoc du projet.
    -  Rédaction de la User Story complète portant sur la publication automatique de la JavaDoc via GitLab Pages.
    -  Rédaction de la User Story portant sur la vérification et la correction de l’arborescence Maven du projet 
conformément aux exigences du cours.

- **Fonctionnalités et tâches réalisées :**
    - Création complète du fichier .gitlab-ci.yml, incluant tous les stages nécessaires : analyse statique, compilation,
tests unitaires, tests d'intégration, mutation, couverture, JAR, documentation et pages. 
    - Configuration de l’image Docker standardisée maven:3.9.8-amazoncorretto-21, utilisée dans l’ensemble du pipeline.
    - Mise en place du comportement CI permettant le déclenchement automatique du pipeline lors des pushs sur les 
branches de développement.
    - Configuration permettant l’exécution automatique du pipeline à chaque Merge Request vers main. 
    - Ajout et configuration du plugin Checkstyle dans pom.xml (phase validate, règles Google, failsOnError). 
    - Mise en place du plugin Surefire pour l’exécution des tests unitaires dans le pipeline CI. 
    - Exécution, validation et documentation de l’objectif de couverture JaCoCo ≥ 90 % (atteint 96 %). 
    - Configuration des artefacts CI permettant de récupérer automatiquement les rapports Surefire et Failsafe. 
    - Génération locale et CI de la JavaDoc via mvn javadoc:javadoc. 
    - Ajout et configuration du job documentation et du job pages, permettant la publication automatique de la JavaDoc
sur GitLab Pages. 
    - Correction du pipeline pour s’assurer que le job Pages copie correctement target/site/apidocs dans public/. 
    - Vérification et correction complète de l’arborescence Maven du projet (main, test, integration-test, doc/). 
    - Vérification que l’ensemble du pipeline est fonctionnel, reproductible et conforme aux attentes du Sprint 3. 
    - Participation à la validation des Merge Requests et au maintien de la qualité CI/CD.

---

### Fawzi Ouakkouche (33.33 %)
- **Récits utilisateurs rédigés et documentés :**
    - Rédaction du récit utilisateur pour la configuration du plugin PMD avec règles de base (basic.xml, unusedcode.xml, codesize.xml).
    - Élaboration du récit utilisateur pour la configuration du plugin SpotBugs avec seuil Medium et génération de rapports HTML/XML.
    - Création de la User Story pour la configuration du plugin Failsafe afin d'exécuter les tests d'intégration.
    - Rédaction du récit utilisateur pour l'ajout des classes de tests d'intégration *IT.java (ProjetIntegrationTest.java, SprintIntegrationTest.java).
    - Rédaction de la User Story pour la génération du rapport de tests d'intégration dans le pipeline CI/CD.
    - Élaboration du récit utilisateur pour l'exécution en parallèle des jobs rapports-tests, couverture et documentation.
    - Création de la User Story pour la création du fichier tests.md décrivant la stratégie et résultats des tests.
    - Rédaction du récit utilisateur pour la configuration complète du fichier pom.xml incluant tous les plugins nécessaires.
    - Rédaction du récit utilisateur pour la réalisation du DoR et DoD de chaque récit utilisateur du Sprint 3.
    - Rédaction du récit utilisateur pour faire le rapport final du Sprint 3.


- **Fonctionnalités et tâches réalisées :**
    - Configuration complète du plugin maven-pmd-plugin dans pom.xml avec règles de base et génération de rapports dans target/pmd-reports/.
    - Configuration détaillée du plugin spotbugs-maven-plugin avec seuil Medium, effort Default et génération de rapports HTML/XML.
    - Implémentation du plugin maven-failsafe-plugin pour exécution automatique des tests d'intégration à la phase verify.
    - Création des classes de tests d'intégration ProjetIntegrationTest.java et SprintIntegrationTest.java avec tests d'interaction entre composants.
    - Configuration de la génération des rapports Failsafe dans target/failsafe-reports/ avec collecte comme artefacts GitLab.
    - Mise en place de l'exécution parallèle des jobs rapports-tests, rapports-couverture et documentation dans .gitlab-ci.yml.
    - Création du fichier tests.md documentant la stratégie de test, outils utilisés et résultats obtenus (couverture ≥90%, mutation ≥80%).
    - Configuration complète du fichier pom.xml incluant tous les plugins Maven requis (Surefire, Failsafe, PITest, JaCoCo, Checkstyle, PMD, SpotBugs, JavaDoc, Shade).
    - Rédaction exhaustive des DoR et DoD pour toutes les itérations du Sprint 3 (26 à 59) dans les fichiers DoR.md et DoD.md.
    - Validation et tests des configurations de plugins Maven pour garantir leur bon fonctionnement dans le pipeline CI/CD.
    - Participation active aux revues de code et validation des configurations techniques des autres membres de l'équipe.
    - Documentation technique détaillée des configurations Maven dans README-CI.md et tests.md.
    - Rédaction du rapport final du Sprint 3 incluant la synthèse des contributions et des résultats obtenus.

---

## Conclusion
Chaque membre a contribué de manière significative au Sprint 3.  
La répartition des contributions respecte les règles établies : somme totale de 100 %, contributions supérieures ou égales à la moyenne, et responsabilités clairement identifiées.

Cette organisation a permis :
- Une meilleure traçabilité des tâches réalisées par l’équipe.
- Une répartition équilibrée des efforts, garantissant que chacun a joué un rôle essentiel.
- La validation collective des livrables, assurant la qualité et la conformité aux objectifs du sprint.
- La mise en place d’un environnement collaboratif où les contributions individuelles se complètent pour atteindre 
un résultat global cohérent.

En conclusion, le Sprint 3 du Projet Sprindo a démontré une collaboration efficace et structurée, permettant de livrer 
un projet conforme aux attentes, avec un pipeline CI/CD robuste, des tests fiables et une documentation claire.