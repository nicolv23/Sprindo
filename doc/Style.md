# Guide de Style de Codage - Gestionnaire de projets en Java (Sprindo)

Ce document définit les conventions de style adoptées par l'équipe 
pour garantir une lisibilité et une cohérence du code.

### Indentation
- Utiliser **4 espaces** pour l'indentation.
- Ne pas utiliser de tabulations (`\t`).

### Nommage
- **Classes** : PascalCase (ex. `ProjetImpl`, `SprindoController`).
- **Méthodes** : camelCase (ex. `ajouterProjet`, `afficherSprints`).
- **Variables** : camelCase (ex. `dateDebut`, `projetId`).
- **Constantes** : UPPER_CASE avec underscores (ex. `MAX_SPRINTS`).

### Organisation du Code
- Déclarer les **attributs** en haut de la classe.
- Les **constructeurs** viennent avant les méthodes publiques.
- Les **méthodes privées** sont placées à la fin de la classe.

### Bonnes Pratiques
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