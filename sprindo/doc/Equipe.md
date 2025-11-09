# Équipe Agile - Projet Sprindo 2

### Objectif du Sprint 2

Le Sprint 2 a pour objectif d’introduire les outils professionnels liés à la **qualité logicielle** et aux **tests
automatisés**.  
Les principales tâches réalisées sont :

- Intégration de **Maven** comme outil de build.
- Ajout des **tests unitaires JUnit 4** pour les classes du modèle et du contrôleur.
- Configuration de **Checkstyle** et correction des violations majeures.
- Intégration de **JaCoCo** pour la couverture de code.
- Développement des **fonctionnalités de statistiques** globales et par sprint.
- Mise à jour du menu principal pour afficher ces nouvelles fonctionnalités.
- Documentation du DoR, DoD et mise à jour du fichier Équipe.md.

---

## Membres et Rôles

### 1. **Nicolas David Lazarte Vela** - *Product Owner*

- **Contribution du projet** : **35%**
- **Responsabilités** :
    - Configuration complète du fichier `pom.xml` :
    - Ajout des métadonnées, dépendances et plugins (`compiler`, `exec`, `checkstyle`, `jacoco`)
    - Définition des propriétés de compilation (Java 1.8, UTF-8)

- Mise en place de la structure Maven standard :
    - Arborescence `src/main/java` et `src/test/java`
    - Vérification du bon fonctionnement des commandes Maven (`compile`, `exec:java`, `test`, `checkstyle:check`)

- Intégration du plugin **Checkstyle** :
    - Ajout du fichier `google_checks.xml`
    - Configuration dans `pom.xml` et IntelliJ
    - Détection et correction des violations de style

- Intégration du plugin **JaCoCo** :
    - Suivi de la couverture des tests unitaires
    - Génération et validation des rapports via la commande `mvn verify`

- Implémentation des tests unitaires :
    - `ProjetImplTest.java` et `SprintImplTest.java`
    - Couverture complète des cas métier et vérification des exceptions

- Rédaction de la documentation technique :
    - `build.md` pour les instructions de build et de test
    - `test.md` pour l’analyse de couverture
    - Mise à jour de `DoR.md` avec les critères de complétion

- Participation aux commits et validation sur la branche du sprint

### 2. **Yehi Audrey Stephy Datcha** - *Développeuse* 

- **Contribution du projet** : **35%**
- **Responsabilités** :
- Développement complet du **module de statistiques** (globales et par sprint spécifique) dans le contrôleur
  `SprindoControllerImpl` et la vue `SprindoVueImpl`.
    - Mise à jour du **menu principal (`Main.java`)** pour l’ajout des nouvelles options :
        - *11. Afficher les statistiques globales*
        - *12. Afficher les statistiques d’un sprint spécifique*
    - Implémentation des nouvelles interfaces et signatures dans `SprindoController.java` et `SprindoVue.java`.
    - Rédaction et exécution des **tests unitaires complets** (`StatistiquesTest.java`) couvrant :
        - projets sans sprint,
        - sprints sans tâche,
        - multiples statuts et développeurs,
        - statistiques globales multi-projets.
    - Intégration et configuration des outils de **qualité logicielle** :
        - Plugin **JaCoCo** pour la couverture de code,
        - Vérification complète du build avec `mvn clean test` et `mvn verify`.
    - Participation à la **correction des violations Checkstyle** et amélioration de la lisibilité du code.
    - Rédaction de la **documentation technique et agile** :
        - `DoR.md` (Definition of Ready),
        - `DoD.md` (Definition of Done),
        - mise à jour du fichier `Equipe.md`.
    - Validation des résultats finaux sur **Jira** : itérations 8 à 10 et 17 (statistiques et tests unitaires)
      complétées
      et passées avec succès.


### 3. **Fawzi Ouakkouche** - *Développeur*

- **Contribution du projet : 30%**
- **Responsibilités** :
  - Implémentation complète des tests unitaires** :
    - `UtilisateurImplTest.java` (14 tests) et `TacheImplTest.java` (20+ tests)
    - Couverture exhaustive : CRUD, erreurs, intégration contrôleur, copies défensives

  - Documentation qualité** :
    - Rédaction de `qualite.md` avec configuration outils et bonnes pratiques
    - Mise à jour de `DoR.md` et `DoD.md` pour les tests implémentés `UtilisateurImplTest.java` et `TacheImplTest.java`.

  - Rapport de synthèse** :
    - Rédaction du rapport Word complet du Sprint 2
    - Intégration et analyse des 19 captures d'écran

  - Validation qualité** :
    - Exécution `mvn test` (100% succès)
    - Contribution à la couverture 97% JaCoCo
    - Résolution violations Checkstyle      

## Charte de l'équipe

### **Valeurs**

- **Collaboration** : Nous valorisons le travail d’équipe, l’écoute active 
et le partage des connaissances pour atteindre nos objectifs communs.
- **Responsabilité** : Chaque membre s’engage à respecter ses tâches, ses délais et à contribuer
activement à la qualité du projet.
- **Transparence** : Nous favorisons une communication claire et honnête, que ce soit dans les points de blocage
ou les réussites.
- **Qualité** : Le respect des bonnes pratiques de développement, des standards de code et des outils 
de contrôle est au cœur de notre démarche.
- **Amélioration continue** : Nous accueillons les retours constructifs et cherchons constamment 
à améliorer nos méthodes, notre code et notre organisation.
- **Respect** : Nous cultivons un environnement bienveillant, inclusif et respectueux
des idées et des rythmes de chacun.
- **Engagement agile** : Nous appliquons les principes agiles avec rigueur, en adaptant notre travail 
aux besoins du produit demandé.

## ----------------------------------------------------------------------------------------------------------
# Équipe Agile - Projet Sprindo 1

## Informations sur le Projet

**Nom du projet** : Sprindo  
**Cours** : INF2050 – Outils et pratiques de développement logiciel  
**Session** : Automne 2025  
**Enseignants** :

- Moustapha Boulgoudan – Groupe 030
- Saida Khazri – Groupe 050

### Description du projet

Sprindo est une application de gestion de projets agile développée en Java, selon l'architecture **MVC** (
Modèle-Vue-Contrôleur). Le projet s'inscrit dans le cadre du cours INF2050 et repose sur la méthodologie **Scrum** pour
le développement agile. Il sera réalisé en trois sprints, chaque sprint introduisant des éléments clés du cycle de vie
logiciel que nous apprendrons durant le cours.

### Objectif du Sprint 1

Le premier sprint a pour objectif de poser les bases de l'application, en mettant en place les classes principales et
l'architecture du projet selon le modèle MVC. L'interface de l'application sera simple, basée sur la ligne de commande (
console), et permettra l'affichage des données de base.

---

## Membres et Rôles

### 1. **Nicolas David Lazarte Vela** - *Product Owner*

- **Responsabilités** :
    - Définir les exigences du produit et prioriser les fonctionnalités dans le backlog.
    - S'assurer que l'application répond aux besoins des utilisateurs et aux critères de succès.
    - Travailler avec l'équipe pour clarifier les user stories et ajuster les priorités au fur et à mesure du projet.

### 2. **El Hadji Djiby Ndione** - *Scrum Master*

- **Responsabilités** :
    - Assurer le bon déroulement du projet tout en maintenant un suivi avec tous les membres de l'équipe.
    - Aider l'équipe à surmonter les obstacles techniques et organisationnels.
    - Veiller à la bonne application des pratiques agiles et à la gestion du backlog.

### 3. **Yehi Audrey Stephy Datcha** - *Développeuse*

- **Responsabilités** :
    - Conception et développement des premières classes du projet selon l'architecture **MVC** (Modèle-Vue-Contrôleur).
    - Implémentation des fonctionnalités de base en Java pour l'affichage des données en ligne de commande (console).
    - Tester et valider les composants développés avant la fin du sprint.

### 4. **Fawzi Ouakkouche** - *Développeur*

- **Responsabilités** :
    - Développement des éléments liés au **modèle** dans le cadre de l'architecture MVC (gestion des données).
    - Mise en place de l'interaction avec l'utilisateur via la console et gestion de l'affichage des données.
    - Collaboration avec les autres membres pour assurer l'intégration des différents composants du système.

---

## Charte de l'équipe

### **Valeurs**

Nous sommes une équipe agile qui s'engage à respecter les valeurs suivantes pour réussir le projet **Sprindo** :

- **Collaboration** : Travailler ensemble de manière transparente et efficace pour atteindre nos objectifs.
- **Communication** : Partager régulièrement nos progrès, défis et idées pour avancer collectivement.
- **Responsabilité** : Assumer nos rôles et tâches, en respectant les délais et la qualité attendue.
- **Amélioration continue** : Rechercher constamment des moyens d'améliorer notre code et notre processus de travail.