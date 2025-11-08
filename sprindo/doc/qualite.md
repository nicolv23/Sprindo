# qualite.md – Assurance Qualité du Projet Sprindo

## Outils d’analyse statique utilisés

Le projet **Sprindo** s’appuie sur plusieurs outils pour garantir la qualité du code :

- **Checkstyle 9.3** : vérification du style de code selon les conventions du profil Google
- **JaCoCo 0.8.14** : mesure de la couverture de code
- **JUnit 4.13.2** : framework de tests unitaires
- **Maven** : gestion du cycle de vie du projet et intégration des plugins de qualité

---

## Configuration de Checkstyle

### Profil Google

Le fichier `google_checks.xml` est utilisé pour appliquer les règles suivantes :

- **Indentation** : 2 espaces par niveau
- **Longueur des lignes** : maximum 100 caractères
- **Conventions de nommage** :
    - Classes en `PascalCase`
    - Méthodes et variables en `camelCase`
    - Constantes en `MAJUSCULES_AVEC_UNDERSCORES`
- **Espacement** : autour des opérateurs, après les virgules, etc.
- **Importations** : organisation stricte, interdiction des `import *`

### Intégration dans `pom.xml`

```xml
<plugin>
    <groupId>org.apache.maven.plugins</groupId>
    <artifactId>maven-checkstyle-plugin</artifactId>
    <version>3.2.0</version>
    <configuration>
        <configLocation>google_checks.xml</configLocation>
        <consoleOutput>true</consoleOutput>
        <failsOnError>true</failsOnError>
    </configuration>
    <executions>
        <execution>
            <phase>validate</phase>
            <goals>
                <goal>check</goal>
            </goals>
        </execution>
    </executions>
</plugin>
```

## Commandes Maven associées

- `mvn checkstyle:check` : exécute l’analyse statique et affiche les violations
- `mvn validate` : déclenche automatiquement Checkstyle si configuré dans cette phase
- `mvn site` : génère un rapport HTML dans `target/site/checkstyle.html`

---

## Résultats de l’analyse Checkstyle

Analyse réalisée avec Checkstyle 9.3 et le profil Google.

### Résumé global

| Fichiers analysés | Infos | Avertissements | Erreurs |
|-------------------|-------|----------------|---------|
| 13                | 0     | 0              | 0       |

### Détail par fichier

| Fichier           | I | A | E |
|------------------|---|---|---|
| Tous les fichiers | 0 | 0 | 0 |

### Détail par règle

| Catégorie   | Règle appliquée     | Violations | Sévérité |
|-------------|---------------------|------------|----------|
| Indentation | 2 espaces           | 0          | Haute    |
| Nommage     | camelCase           | 0          | Moyenne  |
| Importation | Pas de wildcard     | 0          | Haute    |

Aucune violation détectée. Le code respecte intégralement les règles définies dans `google_checks.xml`.

---

## Exemples de règles appliquées et corrections

| Catégorie       | Règle appliquée                         | Exemple de correction                          |
|-----------------|-----------------------------------------|------------------------------------------------|
| Indentation     | 2 espaces par niveau                    | Remplacement des tabulations par 2 espaces     |
| Longueur ligne  | max 100 caractères                      | Découpage des appels de méthode trop longs     |
| Nommage         | camelCase / PascalCase / MAJUSCULES     | Renommage de `NOM_UTILISATEUR` → `nomUtilisateur` |
| Espacement      | Espaces autour des opérateurs           | Ajout d’espaces autour de `=` ou `+`           |
| Importations    | Pas de wildcard                         | Remplacement de `import java.util.*;` par `import java.util.List;` |

---

## Résolution des violations

Les violations détectées lors des premières analyses ont été corrigées manuellement. Chaque fichier modifié a été revu pour garantir l’absence d’impact fonctionnel. La commande `mvn checkstyle:check` s’exécute désormais sans erreur.

---

## Documentation officielle

- [Profil Google Checkstyle – Documentation officielle](https://checkstyle.sourceforge.io/google_style.html)
