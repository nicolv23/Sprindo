# Récits Utilisateurs (Sprint #3)

## Itération-26 : Créer le fichier .gitlab-ci.yml

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (le fichier `.gitlab-ci.yml` doit exister à la racine du dépôt et contenir les stages exigés par le Sprint 3 : analyse statique, compilation, unit-test, integration-test, mutation-test, construction, rapports, documentation, pages).
- Les éléments nécessaires au développement sont spécifiés et approuvés (documentation GitLab CI/CD, configuration des runners, définition des jobs et des stages).
- Le pipeline doit pouvoir s’exécuter sans erreur et déclencher automatiquement un pipeline lors d’un push.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **6 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-27 : Configurer l'image Docker de Maven et Java

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (l’image Docker `maven:3.9.8-amazoncorretto-21` doit être définie dans `.gitlab-ci.yml` et utilisée par tous les jobs).
- Les éléments nécessaires au développement sont spécifiés et approuvés (documentation GitLab CI/CD, configuration des runners, compatibilité Maven/Java).
- Le pipeline doit démarrer correctement sans erreur d’environnement.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **4 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-28 : Protéger la branche main afin de bien respecter les pratiques CI/CD

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (la branche `main` doit être protégée, aucun push direct n’est accepté, seules les Merge Requests validées déclenchent le pipeline).
- Les éléments nécessaires au développement sont spécifiés et approuvés (documentation GitLab sur la protection des branches, configuration dans `README-CI.md`).
- Le pipeline CI/CD doit se déclencher automatiquement lors d’une Merge Request vers `main`.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **9 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-29 : Déclencher automatiquement le pipeline sur push hors de la main

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (le pipeline doit se déclencher automatiquement sur chaque push dans une branche autre que `main`).
- Les éléments nécessaires au développement sont spécifiés et approuvés (documentation GitLab CI/CD, configuration du `.gitlab-ci.yml`).
- Le pipeline doit apparaître dans l’onglet CI/CD et démarrer sans intervention manuelle.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **4 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-30 : Déclencher automatiquement le pipeline sur Merge Request vers la branche main

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (un pipeline doit être déclenché automatiquement lors d’une Merge Request vers `main`).
- Les éléments nécessaires au développement sont spécifiés et approuvés (configuration GitLab CI/CD, `.gitlab-ci.yml`).
- Le pipeline doit exécuter tous les stages définis et afficher le statut CI dans la Merge Request.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **4 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-31 : Ajouter toutes les jobs de compilation du projet

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (un job de compilation utilisant `maven:3.9.8-amazoncorretto-21` doit exécuter `mvn compile` et générer les artefacts dans `target/`).
- Les éléments nécessaires au développement sont spécifiés et approuvés (documentation Maven, configuration GitLab CI/CD, README-CI.md).
- Le pipeline doit exécuter la compilation sans erreur.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **7 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-32 : Construire le JAR final

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (un job de construction doit exécuter `mvn package` et générer le JAR final dans `target/` avec le plugin Shade).
- Les éléments nécessaires au développement sont spécifiés et approuvés (documentation Maven, configuration GitLab CI/CD, README-CI.md).
- Le pipeline doit produire un JAR exécutable et distribuable sans erreurs.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **9 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-33 : Configurer le plugin Checkstyle

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (plugin `maven-checkstyle-plugin` configuré avec `google_checks.xml`, failsOnError activé).
- Les éléments nécessaires au développement sont spécifiés et approuvés (documentation Checkstyle, configuration Maven).
- Le pipeline doit échouer en cas d’erreurs de style et générer un rapport dans `target/`.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **4 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-34 : Configurer le plugin PMD

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (plugin `maven-pmd-plugin` configuré avec les règles `basic.xml`, `unusedcode.xml`, `codesize.xml`).
- Les éléments nécessaires au développement sont spécifiés et approuvés (documentation PMD, configuration Maven).
- Le pipeline doit générer un rapport PMD et échouer en cas de violations critiques.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **4 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-35 : Configurer le plugin SpotBugs

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (plugin `spotbugs-maven-plugin` configuré avec seuil Medium, rapports HTML/XML générés).
- Les éléments nécessaires au développement sont spécifiés et approuvés (documentation SpotBugs, configuration Maven).
- Le pipeline doit échouer en cas d’anomalies majeures et produire des rapports dans `target/spotbugs-reports/`.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **4 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-36 : Exécuter en parallèle les jobs CheckStyle, PMD et SpotBugs

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (jobs checkstyle, pmd et spotbugs doivent s’exécuter en parallèle et produire des rapports).
- Les éléments nécessaires au développement sont spécifiés et approuvés (documentation GitLab CI/CD, configuration `.gitlab-ci.yml`, README-CI.md).
- Le pipeline doit se terminer sans erreur avec les trois jobs lancés simultanément.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **6 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-37 : Corriger toutes les anomalies majeures détectées par SpotBugs

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (les anomalies majeures identifiées par SpotBugs doivent être corrigées et le pipeline CI/CD doit s’exécuter sans erreur).
- Les éléments nécessaires au développement sont spécifiés et approuvés (rapport SpotBugs HTML/XML, documentation dans README-CI.md ou notes de sprint).
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **5 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-38 : Configurer le plugin Surefire pour les tests unitaires

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (plugin `maven-surefire-plugin` configuré pour exécuter automatiquement les tests unitaires JUnit et échouer en cas d’erreur).
- Les éléments nécessaires au développement sont spécifiés et approuvés (documentation Maven Surefire, configuration pom.xml).
- Le pipeline CI/CD doit exécuter les tests unitaires et échouer si un test échoue.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **4 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-39 : Maintenir au moins 90% de la couverture des tests unitaires

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (rapport JaCoCo indiquant une couverture ≥ 90 %).
- Les éléments nécessaires au développement sont spécifiés et approuvés (configuration JaCoCo, documentation Maven).
- Le pipeline CI/CD doit compléter l’étape des tests sans erreur et générer le rapport de couverture.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **5 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-40 : Générer le rapport des tests unitaires

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (rapport Surefire généré automatiquement et collecté comme artifact dans GitLab).
- Les éléments nécessaires au développement sont spécifiés et approuvés (configuration Maven Surefire, documentation CI/CD).
- Le pipeline doit se terminer avec succès lorsque tous les tests unitaires passent.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **7 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-41 : Configurer le plugin Failsafe pour les tests d'intégration

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (plugin `maven-failsafe-plugin` configuré pour exécuter les tests d’intégration et générer un rapport).
- Les éléments nécessaires au développement sont spécifiés et approuvés (documentation Maven Failsafe, configuration pom.xml).
- Le pipeline CI/CD doit inclure un job dédié aux tests d’intégration.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **6 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-42 : Ajouter les classes de tests d'intégration *IT.java

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (au moins deux classes de tests d’intégration créées et situées dans `src/test/java/ca/uqam/sprindo/`).
- Les éléments nécessaires au développement sont spécifiés et approuvés (convention de nommage *IT.java, documentation Maven).
- Tous les tests d’intégration doivent passer avec succès.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **8 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-43 : Générer le rapport de tests d'intégration

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (rapport Failsafe généré automatiquement et collecté comme artifact dans GitLab).
- Les éléments nécessaires au développement sont spécifiés et approuvés (configuration Maven Failsafe, documentation CI/CD).
- Le pipeline doit se terminer avec succès lorsque tous les tests d’intégration passent.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **8 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-44 : Configurer le plugin PITest pour les tests de mutation

## Description

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (plugin PITest configuré pour générer un rapport de mutation et intégré au pipeline CI/CD).
- Les éléments nécessaires au développement sont spécifiés et approuvés (documentation PITest, configuration pom.xml).
- Le pipeline CI/CD doit s’exécuter sans erreur après intégration de PITest.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **4 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-45 : Générer le rapport des tests de mutation

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (rapport PITest généré automatiquement et collecté comme artifact dans GitLab).
- Les éléments nécessaires au développement sont spécifiés et approuvés (configuration PITest, documentation CI/CD).
- Le pipeline CI/CD doit s’exécuter sans erreur après intégration de PITest.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **5 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-46 : Améliorer le score de mutation à au moins 80%

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (rapport PITest indiquant un score ≥ 80 %).
- Les éléments nécessaires au développement sont spécifiés et approuvés (configuration PITest, documentation CI/CD).
- Les mutations survivantes doivent être corrigées par l’ajout ou l’amélioration de tests unitaires.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **8 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-47 : Configurer le plugin JaCoCo pour la couverture de code

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (plugin JaCoCo configuré dans pom.xml, seuils de couverture définis et vérifiés automatiquement).
- Les éléments nécessaires au développement sont spécifiés et approuvés (documentation JaCoCo, configuration Maven).
- Le pipeline CI/CD doit échouer si les seuils de couverture ne sont pas atteints et générer un rapport HTML/XML.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **6 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**

---

## Itération-48 : Générer le rapport de couverture JaCoCo

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (rapport JaCoCo généré automatiquement et collecté comme artifact dans GitLab).
- Les éléments nécessaires au développement sont spécifiés et approuvés (configuration Maven JaCoCo, documentation CI/CD).
- Le pipeline doit échouer si la couverture est inférieure à 90 % et afficher les détails par classe, méthode et ligne.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **5 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-49 : Exécuter en parallèle les jobs rapports-tests, couverture et documentation

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (jobs rapports-tests, couverture et documentation exécutés en parallèle et produisant leurs artefacts).
- Les éléments nécessaires au développement sont spécifiés et approuvés (configuration `.gitlab-ci.yml`, documentation CI/CD).
- Le pipeline doit se terminer sans erreur lorsque les trois jobs sont lancés simultanément.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **7 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-50 : Générer la JavaDoc du projet au complet

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (JavaDoc générée automatiquement par Maven et incluse comme artefact).
- Les éléments nécessaires au développement sont spécifiés et approuvés (plugin Maven Javadoc, documentation CI/CD).
- La commande `mvn javadoc:javadoc` doit s’exécuter sans erreur et produire la documentation dans `target/site/apidocs/`.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **8 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-51 : Publier automatiquement la JavaDoc sur les pages GitLab

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (job `pages` configuré dans `.gitlab-ci.yml` pour déployer la JavaDoc sur GitLab Pages).
- Les éléments nécessaires au développement sont spécifiés et approuvés (documentation GitLab Pages, configuration CI/CD).
- La JavaDoc doit être publiée automatiquement à chaque push sur `main` et accessible via une URL GitLab Pages.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **5 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-52 : Créer le fichier README-CI.md dans la racine du projet (documentation CI/CD et plugins Maven)

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (README-CI.md présent à la racine du projet et décrivant le pipeline CI/CD et les plugins Maven).
- Les éléments nécessaires au développement sont spécifiés et approuvés (documentation CI/CD, bonnes pratiques).
- Le fichier doit inclure les étapes du pipeline, les plugins utilisés, les artefacts générés et les règles d’exécution.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **6 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-53 : Créer le fichier tests.md (stratégie et résultats des tests)

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (tests.md créé à la racine du projet et décrivant la stratégie de test et les résultats).
- Les éléments nécessaires au développement sont spécifiés et approuvés (documentation sur les tests, outils utilisés).
- Le fichier doit présenter la stratégie complète, les résultats obtenus et les instructions pour exécuter les tests localement.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **5 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-54 : Configurer le fichier pom.xml pour inclure tous les plugins nécessaires

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (pom.xml configuré avec tous les plugins nécessaires : Surefire, Failsafe, PITest, JaCoCo, Checkstyle, PMD, SpotBugs, JavaDoc, Shade).
- Les éléments nécessaires au développement sont spécifiés et approuvés (documentation Maven, configuration CI/CD).
- La commande `mvn clean verify` doit exécuter tous les plugins sans erreur et générer les artefacts attendus.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **3 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-55 : Attribuer le rôle Developer à l'enseignant et au correcteur sur GitLab

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (enseignant et correcteur ajoutés comme membres GitLab avec rôle Developer).
- Les éléments nécessaires au développement sont spécifiés et approuvés (documentation GitLab sur les rôles, configuration des permissions).
- Les droits doivent permettre l’accès au dépôt, aux pipelines et aux artefacts, sans autoriser la modification des paramètres du projet.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **4 points**.
- Le récit utilisateur a été revu et approuvé

---

## Itération-56 : Créer le fichier Contributions-Sprint3.md contenant le nom et la contribution de chaque membre de l'équipe

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (fichier Contributions-Sprint3.md présent à la racine et listant les membres et leurs contributions).
- Les éléments nécessaires au développement sont spécifiés et approuvés (liste des membres, contributions individuelles).
- Le fichier doit être rédigé en Markdown, clair et lisible sur GitLab/GitHub.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **7 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-57 : Vérifier que l'arborescence du projet est bien respectée

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (structure du projet conforme à l’énoncé du Sprint 3).
- Les éléments nécessaires au développement sont spécifiés et approuvés (répertoires src/main/java, src/test/java, doc/, fichiers README-CI.md, tests.md, Contributions-Sprint3.md).
- La validation de la structure doit être effectuée par au moins un autre membre de l’équipe.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **8 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-58 : Faire le DOR et DOD de chaque récit utilisateur

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (tous les récits utilisateurs du Sprint 3 documentés avec DoR et DoD).
- Les éléments nécessaires au développement sont spécifiés et approuvés (format standard des DoR/DoD, critères mesurables et vérifiables).
- Le document doit être structuré de manière cohérente avec les sprints précédents.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **5 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-59 : Faire le rapport final du Sprint 3

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (rapport Sprint 3 en PDF incluant récits réalisés, fonctionnalités livrées, contributions, résultats et bonnes pratiques).
- Les éléments nécessaires au développement sont spécifiés et approuvés (contenu du rapport, format PDF, documentation des résultats).
- Le rapport doit être clair, structuré et exporté en PDF pour diffusion formelle.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **5 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

## ----------------------------------------------------------------------------------------------------------

# Récits Utilisateurs (Sprint #2)

## Itération-01 : Création du fichier `pom.xml`

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard 
- Les critères d’acceptation sont clairement définis (les commandes Maven s’exécutent sans erreur et le fichier contient les métadonnées et plugins requis).
- Les éléments nécessaires au développement sont spécifiés et approuvés (par exemple, la disponibilité du fichier `google_checks.xml` et la liste des plugins Maven).
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **5 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-02 : Configuration de la structure du projet avec Maven

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard 
- Les critères d’acceptation sont clairement définis (le projet suit l’arborescence standard Maven et les commandes `mvn compile`, `mvn exec:java`, `mvn test`, `mvn checkstyle:check` s’exécutent sans erreur).
- Les éléments nécessaires au développement sont spécifiés et approuvés (la présence du fichier `pom.xml`, les dépendances JUnit 4 et les plugins Maven requis).
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **8 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-03 : Documentation du fichier `build.md`

### Description

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (le fichier `build.md` est présent dans le dossier `/doc` et décrit la compilation, l’exécution, les tests et la vérification du style de code avec Maven).
- Les éléments nécessaires au développement sont spécifiés et approuvés (la documentation de l’outil de build Maven, la structure du projet, les plugins et dépendances principales comme JUnit).
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **3 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-04 : Implémentation des tests unitaires JUnit4 pour `ProjetImpl`

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (les tests unitaires JUnit4 couvrent les cas d’ajout, de récupération et de gestion des erreurs pour la classe `ProjetImpl`, et s’exécutent avec succès via `mvn test`).
- Les éléments nécessaires au développement sont spécifiés et approuvés (le framework **JUnit4** est intégré au projet et les cas de test à couvrir ont été identifiés et validés).
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **8 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-05 : Implémentation des tests unitaires JUnit4 pour `SprintImpl`

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (les tests unitaires JUnit4 pour la classe `SprintImpl` couvrent les cas d’ajout, de récupération et de validation de projet, y compris les doublons et les identifiants invalides, et s’exécutent avec succès via `mvn test`).
- Les éléments nécessaires au développement sont spécifiés et approuvés (le framework **JUnit4** est intégré au projet et les cas de test à couvrir ont été identifiés et validés).
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **6 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-06 : Implémentation des tests unitaires JUnit4 pour UtilisateurImpl

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (tests unitaires JUnit4 couvrant tous les cas d’utilisation pour `UtilisateurImpl`, y compris doublons, erreurs et insensibilité à la casse).
- Les éléments nécessaires au développement sont spécifiés et approuvés (framework JUnit4 intégré, environnement de test prêt, cas de test identifiés).
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **6 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-07 : Implémentation des tests unitaires JUnit4 pour TacheImpl

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (tests unitaires JUnit4 pour `TacheImpl`, couvrant ajout, récupération, assignation, changement de statut, suppression, cas d’erreur et intégration avec contrôleur et vue).
- Les éléments nécessaires au développement sont spécifiés et approuvés (framework JUnit4 intégré, copies défensives vérifiées, environnement de test prêt, cas de test identifiés).
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **8 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-08 : Fonctionnement des statistiques globales du projet

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (méthode `afficherStatistiquesGlobales()` calcule et affiche nombre total de projets, sprints, tâches et utilisateurs via la console, même si certains projets n’ont pas de sprint).
- Les éléments nécessaires au développement sont spécifiés et approuvés (classes concernées identifiées, contrôleur et vue fonctionnels, tests unitaires de base existants).
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **5 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-09 : Fonctionnement des statistiques d’un sprint spécifique

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (méthode `afficherStatistiquesSprint(String projetId, String sprintId)` affiche nombre de tâches, développeurs actifs, répartition par statut, gère les erreurs et sprint vide, données affichées via la console).
- Les éléments nécessaires au développement sont spécifiés et approuvés (identifiants projet et sprint gérés dans le contrôleur, cas d’erreur prévus).
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **6 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-10 : Intégration de l’option statistiques dans le menu principal de l’application

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (options 11 et 12 ajoutées dans le menu principal, switch dans Main.java appelle correctement les méthodes correspondantes, menu affiché correctement, pas de conflit).
- Les éléments nécessaires au développement sont spécifiés et approuvés (nouvelles options définies et testées, liens vers le contrôleur établis).
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **8 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-11 : Installation et configuration du plugin Checkstyle

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (plugin `maven-checkstyle-plugin` ajouté au `pom.xml`, fichier `google_checks.xml` présent, commande `mvn checkstyle:check` signale les violations, compatible Java 1.8 et UTF-8, configuration documentée dans `build.md`).
- Les éléments nécessaires au développement sont spécifiés et approuvés (plugin et fichier `google_checks.xml` identifiés, environnement Maven prêt).
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **7 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-12 : Intégration du Checkstyle dans IntelliJ

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (plugin Checkstyle installé et configuré dans IntelliJ, `google_checks.xml` référencé, analyse automatique à l’ouverture ou sauvegarde, violations visibles dans l’éditeur, documentation ajoutée dans `build.md`).
- Les éléments nécessaires au développement sont spécifiés et approuvés (plugin et fichier identifiés, environnement IntelliJ utilisé).
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **4 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-13 : Configuration du fichier pom.xml avec l'intégration du Checkstyle

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis (plugin `maven-checkstyle-plugin` ajouté au `pom.xml`, fichier `google_checks.xml` correctement référencé, compatible Java 1.8 et UTF-8, `mvn checkstyle:check` signale les violations, documentation dans `build.md`).
- Les éléments nécessaires au développement sont spécifiés et approuvés (plugin et fichier identifiés, environnement Maven prêt).
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **6 points**.
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-14 : Documentation du fichier qualite.md

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis : le fichier `qualite.md` doit être présent à la racine ou dans `docs/`, documenter les outils de qualité (Checkstyle, JaCoCo, JUnit4), décrire les règles de style (profil Google), les seuils de couverture, les bonnes pratiques de nommage et structuration du code, et être validé par un membre de l’équipe.
- Les éléments nécessaires au développement sont spécifiés et approuvés : le contenu à documenter est identifié, le format Markdown est défini et l’équipe a estimé l’effort.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **5 points**.  
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-15 : Documentation du DoR des récits utilisateurs

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis : le fichier `DoR.md` doit être mis à jour avec toutes les nouvelles itérations du Sprint 2, chaque récit doit contenir les sections Description, Critères d’acceptation, Priorité, Story Points, les récits doivent être numérotés et classés, le format Markdown doit être respecté, et le fichier doit être ajouté au dépôt GitLab et relu.
- Les éléments nécessaires au développement sont spécifiés et approuvés : tout le contenu à documenter est complet et l’équipe a estimé l’effort.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **4 points**.  
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-16 : Documentation du DoD des récits utilisateurs complétés (Definition of Done)

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis : le fichier `DoD.md` doit être créé ou mis à jour avec tous les récits terminés du Sprint 2, chaque itération doit indiquer les critères de validation, tests passés, livrables associés, sections “Fichiers modifiés”, “Tests associés”, “Résultats observés”, contenu complet et sans erreur Markdown, versionné dans GitLab et validé par un membre du Scrum Master.
- Les éléments nécessaires au développement sont spécifiés et approuvés : les sections DoD sont définies et prêtes à être remplies et l’équipe a estimé l’effort.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **6 points**.  
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-17 : Intégration des tests unitaires pour les fonctionnalités de statistiques

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.  
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis : le fichier `StatistiquesTest.java` est créé dans `src/test/java/ca/uqam/sprindo/` et couvre les cas : projet sans sprint, sprint sans tâche, plusieurs tâches d’un même statut, sprint avec tâches de statuts variés, statistiques globales avec plusieurs projets. Tous les tests passent (`mvn test`) et la couverture JaCoCo est générée et visible.
- Les éléments nécessaires au développement sont spécifiés et approuvés : les classes de test et cas de test sont identifiés, le framework JUnit4 est intégré, et l’équipe a estimé l’effort.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **8 points**.  
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-18 : Intégration de l’outil JaCoCo pour suivre les états des tests unitaires

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis : le plugin `jacoco-maven-plugin` doit être ajouté au `pom.xml`, le rapport généré après `mvn test` doit être accessible dans `target/site/jacoco/index.html`, inclure les métriques par classe, méthode et ligne, et la documentation ajoutée dans `build.md`.
- Les éléments nécessaires au développement sont spécifiés et approuvés : le plugin JaCoCo est identifié et compatible avec Maven, et l’équipe a estimé l’effort.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **7 points**.  
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-19 : Configuration du plugin JaCoCo dans `pom.xml`

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis : le plugin `jacoco-maven-plugin` est ajouté et configuré dans `<plugins>` pour les phases `prepare-agent` et `report`, le rapport est généré après `mvn test` et accessible dans `target/site/jacoco/index.html`, documentation mise à jour dans `build.md`.
- Les éléments nécessaires au développement sont spécifiés et approuvés : le plugin et ses phases sont identifiés, l’environnement Maven est prêt, et l’équipe a estimé l’effort.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **4 points**.  
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-20 : Documentation du fichier test.md pour l’analyse des tests unitaires

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis : documenter l’intégration de `jacoco-maven-plugin` dans `pom.xml`, phases d’exécution `prepare-agent` et `report`, génération du rapport et consultation via `target/site/jacoco/index.html`, documentation ajoutée dans `build.md`.
- Les éléments nécessaires au développement sont spécifiés et approuvés : le plugin JaCoCo et ses phases sont identifiés, l’environnement Maven est prêt, et l’équipe a estimé l’effort.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **4 points**.  
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-21 : Correction des erreurs majeures avec CheckStyle

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis : toutes les erreurs majeures détectées par `mvn checkstyle:check` doivent être corrigées, les fichiers modifiés relus, et les modifications documentées dans `build.md` ou `test.md`.
- Les éléments nécessaires au développement sont spécifiés et approuvés : profil Google intégré, erreurs majeures identifiées, et l’équipe a estimé l’effort.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **6 points**.  
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-22 : Mise à jour du fichier Equipe.md

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis : le fichier `Equipe.md` doit inclure les objectifs du Sprint 2, les rôles et contributions de chaque membre, et la sous-section Collaboration et Validation. Le contenu doit être conforme aux informations validées sur Jira et ajouté à la branche `sprindo2_statistique`.
- Les éléments nécessaires au développement sont spécifiés et approuvés : sections et rôles à documenter identifiés, et l’équipe a estimé l’effort.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **2 points**.  
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-23 : Garantir la mise à jour des statistiques après chaque modification

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis : les opérations sur projets, sprints, tâches et utilisateurs doivent déclencher la mise à jour des statistiques, les méthodes `afficherStatistiquesGlobales()` et `afficherStatistiquesSprint(...)` doivent refléter les données actualisées, les tests unitaires et d’intégration doivent valider le recalcul, les appels aux méthodes de calcul intégrés dans le contrôleur, et les modifications documentées.
- Les éléments nécessaires au développement sont spécifiés et approuvés : opérations déclencheuses et méthodes de calcul identifiées, environnement de test prêt, et l’équipe a estimé l’effort.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **7 points**.  
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.

---

## Itération-24 : Écriture du rapport pour le Sprint 2

Le **DoR** de ce récit utilisateur garantit que l’équipe dispose de toutes les informations nécessaires pour commencer à travailler.
Avant le début du développement, les éléments suivants doivent être en place :

- Le récit utilisateur est rédigé selon le format standard.
- Les critères d’acceptation sont clairement définis : le rapport du Sprint 2 doit être rédigé dans `Rapport_Sprint_2.pdf` dans `doc/`, présenter objectifs, tâches, points bloquants et solutions, inclure les métriques clés (couverture tests, conformité Checkstyle, avancement des récits), proposer des recommandations, et validé par au moins un membre de l’équipe.
- Les éléments nécessaires au développement sont spécifiés et approuvés : éléments du rapport identifiés, métriques disponibles, et l’équipe a estimé l’effort.
- L’équipe a estimé l’effort nécessaire pour terminer ce récit utilisateur à **5 points**.  
- Le récit utilisateur a été revu et approuvé par le **Product Owner (PO)**.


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
