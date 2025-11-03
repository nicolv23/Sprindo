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

------

# Récits Utilisateurs (Sprint #2)

## Itération-38 : Création du fichier pom.xml

## Description

En tant que développeur, je veux créer un fichier pom.xml correctement configuré à la racine du projet
afin d’automatiser la construction du projet avec Maven et d’intégrer
les outils de qualité logicielle requis pour Sprindo.

## Critères d'acceptation

Le fichier pom.xml est présent à la racine du projet sprindo/.

Le fichier contient les balises essentielles : groupId, artifactId, version, packaging.

Les dépendances suivantes sont ajoutées :

- JUnit 4 pour les tests unitaires
- Checkstyle avec le profil Google
- JaCoCo pour la couverture de code

Les plugins Maven nécessaires sont configurés :

- maven-compiler-plugin pour la compilation
- checkstyle-maven-plugin pour l’analyse statique
- jacoco-maven-plugin pour la couverture de code

La structure du projet respecte le modèle Maven standard :

- `src/main/java/ca/uqam/sprindo/`
- `src/test/java/ca/uqam/sprindo/`

Les commandes suivantes s’exécutent sans erreur :

- mvn clean compile
- mvn test
- mvn checkstyle:checkstyle
- mvn jacoco:report

Le fichier pom.xml est documenté dans `doc/build.md` avec les instructions de compilation et d’exécution.

**Priorité** : Medium

**Story Points** : 5

---

## Itération-39 : Configuration de la structure du projet avec Maven

## Description

En tant que développeur, je veux configurer la structure standard du projet avec Maven
afin de garantir la compatibilité avec les outils de build,
de test et d’analyse de qualité utilisés dans Sprindo.

## Critères d'acceptation

La structure du projet respecte l’arborescence Maven attendue :

- `src/main/java/ca/uqam/sprindo/`
    - contient les sous-packages `modele/`, `vue/`, `controleur/`, ainsi que le fichier `Main.java`
- `src/test/java/ca/uqam/sprindo/`
    - contient les classes de test telles que `ProjetImplTest.java`, `SprintImplTest.java`, etc.
- Le fichier `pom.xml` est présent à la racine du projet.
- Le projet peut être compilé avec la commande: mvn clean compile.
- Les packages Java sont correctement nommés selon la convention `ca.uqam.sprindo`.
- Le projet est compatible avec les outils Maven suivants :
    - JUnit 4 pour les tests
    - Checkstyle (profil Google)
    - JaCoCo pour la couverture de code
- La structure est documentée dans le fichier `doc/build.md`.

**Priorité** : High

**Story Points** : 8

---

## Itération-40 : Documentation du fichier build.md

## Description

En tant que développeur,  
je veux documenter le fichier `build.md` dans le dossier `/doc/`,  
afin d’expliquer la configuration Maven du projet et faciliter la compilation, l’exécution et l’analyse de qualité du
code dans Sprindo.

## Critères d'acceptation

- Le fichier `build.md` est présent dans le dossier `doc/` du projet.
- Le fichier contient une description claire de l’outil de build utilisé (Maven).
- La structure du projet est décrite conformément à l’arborescence Maven et à l’architecture MVC.
- Les instructions suivantes sont incluses et testées comme mvn clean compile, mvn test, etc..
- Les emplacements des rapports générés (Checkstyle, JaCoCo) sont précisés.
- L’intégration des plugins Maven (`compiler`, `checkstyle`, `jacoco`) est expliquée.
- Le contenu est structuré, rédigé en français et compréhensible par tous les membres de l’équipe.
- Le fichier est mis à jour en fonction des évolutions du projet durant le sprint.

**Priorité** : Low

**Story Points** : 3

---

## Itération-41 – Installation et configuration du plugin Checkstyle

## Description

En tant que développeur,

Je veux installer et configurer le plugin Checkstyle avec le profil Google

Afin de garantir le respect des conventions de style et d’améliorer la qualité du code dans le projet Sprindo.

## Critères d'acceptation

- Le plugin Checkstyle est intégré dans le fichier pom.xml.
- Le profil Google est utilisé comme configuration (`google_checks.xml`).
- La commande (mvn checkstyle:checkstyle) exécute l’analyse statique sans erreur bloquante.
- Un rapport HTML est généré dans `target/site/checkstyle.html`.
- Les violations majeures sont identifiées et corrigées.
- Les captures d’écran avant/après correction sont incluses dans `doc/qualite.md`.
- La configuration est documentée dans le fichier `doc/qualite.md`.
- Le projet reste compatible avec Maven, JUnit 4 et JaCoCo.

**Priorité** : Medium

**Story Points** : 7

## ----------------------------------------------------------------------------------------------------------

# Récits Utilisateurs (Sprint #2)

## Itération-8 : Fonctionnement des statistiques globales du projet

## Description

En tant que développeur,
je veux implémenter une fonctionnalité permettant d’afficher les statistiques globales de tous les projets
afin d’obtenir une vision d’ensemble de l’activité du système Sprindo (projets, sprints, tâches, utilisateurs).

## Critères d'acceptation

-La méthode afficherStatistiquesGlobales() du contrôleur calcule :
-le nombre total de projets (ProjetImpl) ;
-le nombre total de sprints (SprintImpl) ;
-le nombre total de tâches (TacheImpl) ;
-le nombre total d’utilisateurs (UtilisateurImpl).
-Les résultats sont affichés dans la console via SprindoVueImpl.
-Les valeurs sont correctement comptabilisées même si certains projets n’ont pas encore de sprint.
-L’appel de la méthode est intégré au menu principal (option 11).
-Les tests unitaires de base passent avec succès (StatistiquesTest.java).

**Priorité** : Medium

**Story Points** : 5

---

## Itération-9 : Fonctionnement des statistiques d’un sprint spécifique

## Description

En tant que développeur,
je veux afficher les statistiques détaillées d’un sprint spécifique d’un projet,
afin de suivre précisément la répartition des tâches et l’implication des développeurs dans ce sprint.

## Critères d'acceptation

-La méthode afficherStatistiquesSprint(String projetId, String sprintId) affiche :
-le nombre total de tâches du sprint ;
-le nombre de développeurs actifs distincts ;
-la répartition des tâches par statut (À faire, En cours, Terminée, etc.).
-Si l’identifiant du projet ou du sprint est invalide, un message d’erreur est généré.
-Si le sprint n’a aucune tâche, un message “Aucune tâche” s’affiche.
-Les données s’affichent dans la console via SprindoVueImpl.
-L’appel de cette méthode est accessible via l’option 12 du menu principal.

**Priorité** : Medium

**Story Points** : 6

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

**Priorité** : Low

**Story Points** : 3

---

## Itération-15 : Faire la documentation du DoR des récits utilisateurs

## Description

En tant que membre de l’équipe,
je veux rédiger et documenter le fichier DoR.md
afin de formaliser les conditions d’acceptation initiales de chaque récit utilisateur du Sprint 2.

## Critères d'acceptation

-Le fichier DoR.md est mis à jour avec toutes les nouvelles itérations du Sprint 2.
-Chaque récit utilisateur contient les sections :
-Description, Critères d’acceptation, Priorité, et Story Points.
-Le format Markdown est respecté et lisible.
-Les récits sont numérotés et classés par ordre d’itération.
-Le fichier est ajouté au dépôt GitLab et relu par un membre de l’équipe.

**Priorité** : Low

**Story Points** :3

---

## Itération-16 : Faire la documentation du DoD des récits utilisateurs complétés (Definition of Done)

## Description

En tant que membre de l’équipe,
je veux rédiger le fichier DoD.md
afin de documenter les critères de complétion et de validation des récits utilisateurs réalisés dans le Sprint 2.

## Critères d'acceptation

-Le fichier DoD.md est créé ou mis à jour avec tous les récits terminés du Sprint 2.
-Chaque itération documentée indique les critères de validation, les tests passés, et les livrables associés.
-Le contenu est complet, sans erreur de syntaxe Markdown.
-Le fichier est versionné dans GitLab et validé par un membre du Scrum Master.
-Les sections “Fichiers modifiés”, “Tests associés”, et “Résultats observés” sont complétées.

**Priorité** : low

**Story Points** : 3

---

## Itération-17 : Intégration des tests unitaires pour les fonctionnalités de statistiques

## Description

En tant que développeur,
je veux rédiger les tests unitaires JUnit 4 couvrant les fonctionnalités de statistiques globales et de sprint
spécifique,
afin de garantir la fiabilité et la stabilité du module de statistiques.

## Critères d'acceptation

-Le fichier StatistiquesTest.java est créé dans src/test/java/ca/uqam/sprindo/.
-Les cas suivants sont testés :
-Projet sans sprint ;
-Sprint sans tâche ;
-Plusieurs tâches d’un même statut ;
-Sprint avec tâches de statuts variés ;
-Statistiques globales avec plusieurs projets.
-Tous les tests passent avec succès (mvn test).
-La couverture JaCoCo est générée et visible dans target/site/jacoco/index.html.

**Priorité** : High

**Story Points** : 8

---

Itération-22 : Mise à jour du fichier Equipe.md

## Description

En tant que membre de l’équipe,
je veux mettre à jour le fichier Equipe.md,
afin d’y préciser les rôles, responsabilités et contributions de d'un membre pour le Sprint 2 du projet Sprindo.

## Critères d'acceptation

-Le fichier Equipe.md du dossier /doc/ contient :
-la section Objectif du Sprint 2 ;
-la section Rôles et Contributions – Sprint 2 pour chaque membre (PO, SM, développeurs) ;
-la sous-section Collaboration et Validation résumant la fin du sprint.
-Le contenu reprend les informations validées sur Jira.
-Le format Markdown est clair, cohérent et conforme aux standards du projet.
-Le fichier est ajouté, commité et poussé dans la branche sprindo2_statistique.
-Le document est validé par le Scrum Master avant la revue de sprint.

**Priorité** : low

**Story Points** : 3
