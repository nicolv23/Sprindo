# qualite.md – Assurance Qualité du Projet Sprindo

## Outils de Qualité Utilisés

Le projet Sprindo utilise plusieurs outils pour garantir la qualité du code :

- **Maven** : Gestion des dépendances et automatisation du build
- **JUnit 4** : Tests unitaires
- **Checkstyle** : Vérification du respect des conventions de codage
- **JaCoCo** : Rapport de couverture de code

## Configuration Checkstyle

### Profil Google
Le projet utilise le profil Google Checkstyle pour la vérification des conventions de codage. Ce profil vérifie :

- **Indentation** : 2 espaces par niveau
- **Longueur des lignes** : Maximum 100 caractères
- **Conventions de nommage** :
  - Classes en PascalCase
  - Méthodes et variables en camelCase
  - Constantes en MAJUSCULES_AVEC_UNDERSCORES
- **Espacement** : Espaces autour des opérateurs, après les virgules, etc.
- **Importations** : Organisation et interdiction des importations avec wildcard

### Configuration dans pom.xml
```xml
<plugin>
    <groupId>org.apache.maven.plugins</groupId>
    <artifactId>maven-checkstyle-plugin</artifactId>
    <version>3.1.2</version>
    <configuration>
        <configLocation>google_checks.xml</configLocation>
        <encoding>UTF-8</encoding>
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