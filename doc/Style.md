# Guide de Style de Codage - Projet Sprindo

Ce document définit les conventions de style de codage adoptées par l'équipe du projet **Sprindo**.  
L'objectif est d'assurer la cohérence, la lisibilité et la maintenabilité du code à travers l'ensemble de l'application.


## 1. Indentation et Espaces
- Utiliser **4 espaces** pour chaque niveau d'indentation (pas de tabulations).
- Ajouter une ligne vide entre deux méthodes pour améliorer la lisibilité.
- Éviter les espaces en fin de ligne.


## 2. Conventions de Nommage

### Classes et Interfaces
- Utiliser **PascalCase**.
- Exemple : `ProjetImpl`, `SprindoController`.

### Méthodes
- Utiliser **camelCase**.
- Exemple : `ajouterProjet`, `afficherTaches`.

### Variables et Attributs
- Utiliser **camelCase**.
- Exemple : `projetId`, `dateDebut`, `utilisateurNom`.

### Constantes
- Utiliser **MAJUSCULES** avec underscores.
- Exemple : `MAX_SPRINTS`, `DEFAULT_ROLE`.


## 3. Organisation des Classes
L'ordre recommandé dans une classe Java est le suivant :

1. Déclaration du package et des imports.
2. Déclaration de la classe.
3. Attributs privés.
4. Constructeurs.
5. Méthodes publiques.
6. Méthodes protégées.
7. Méthodes privées.
8. Redéfinition de `toString()`, `equals()` et `hashCode()` (si nécessaire).


## 4. Documentation
- Chaque classe doit être documentée avec **JavaDoc** pour décrire son rôle.
- Chaque méthode publique doit inclure une JavaDoc décrivant :
- Le rôle de la méthode.
- Les paramètres (`@param`).
- La valeur de retour (`@return`).
- Les exceptions éventuelles (`@throws`).


## 5. Bonnes Pratiques
- Toujours documenter les classes et méthodes avec JavaDoc.
- Limiter la longueur des lignes à **100 caractères maximum**.
- Utiliser des noms de variables explicites, éviter les abréviations obscures.
- Respecter le principe de responsabilité unique : une méthode doit faire **une seule chose**.

### Exemple
```java
/**
* Représente une tâche dans l'application Sprindo.
*/
public class Tache {
    private String id;
    private String titre;
    private String description;

    public Tache(String id, String titre, String description) {
        this.id = id;
        this.titre = titre;
        this.description = description;
    }

    public String getId() {
        return id;
    }

    public String getTitre() {
        return titre;
    }

    public String getDescription() {
        return description;
    }
}