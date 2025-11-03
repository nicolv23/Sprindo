# Équipe Agile - Projet Sprindo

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

## ----------------------------------------------------------------------------------------------------------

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

### 3. **Yehi Audrey Stephy Datcha** - *Développeuse*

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