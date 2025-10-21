# build.md – Configuration du Build avec Maven

## Outil de build utilisé

Le projet Sprindo utilise Maven comme outil de construction pour automatiser le cycle de vie du projet Java. 
Maven permet de compiler, tester, analyser et packager le projet de manière cohérente et reproductible.

## Structure du projet (conforme à Maven + MVC)

Le projet respecte l'arborescence standard recommandée par Maven et l'architecture MVC,
Cette structure permet une séparation claire des responsabilités entre les composants du modèle, de la vue et 
du contrôleur, tout en facilitant l'intégration des outils Maven, JUnit, Checkstyle et JaCoCo.

## Configuration du fichier pom.xml

Le fichier `pom.xml` contient les dépendances et plugins nécessaires pour :

- Compiler le projet en Java 
- Exécuter les tests unitaires avec JUnit 4
- Vérifier la qualité du code avec Checkstyle (profil Google)
- Générer un rapport de couverture de code avec JaCoCo

### Exemple de configuration minimale

```xml
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <groupId>ca.uqam.sprindo</groupId>
    <artifactId>sprindo</artifactId>
    <version>1.0</version>

    <properties>
        <maven.compiler.source>1.8</maven.compiler.source>
        <maven.compiler.target>1.8</maven.compiler.target>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <dependencies>
        <!-- JUnit 4 -->
        <dependency>
            <groupId>junit</groupId>
            <artifactId>junit</artifactId>
            <version>4.13.2</version>
            <scope>test</scope>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <!-- Plugin Compiler -->
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-compiler-plugin</artifactId>
                <version>3.8.1</version>
            </plugin>

            <!-- Plugin Checkstyle -->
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
                            <goal>checkstyle</goal>
                        </goals>
                    </execution>
                </executions>
            </plugin>

            <!-- Plugin JaCoCo -->
            <plugin>
                <groupId>org.jacoco</groupId>
                <artifactId>jacoco-maven-plugin</artifactId>
                <version>0.8.8</version>
                <executions>
                    <execution>
                        <goals>
                            <goal>prepare-agent</goal>
                        </goals>
                    </execution>
                    <execution>
                        <phase>test</phase>
                        <goals>
                            <goal>report</goal>
                        </goals>
                    </execution>
                </executions>
            </plugin>
        </plugins>
    </build>
</project>
```

## Commandes Maven pour compiler et analyser le projet

### Nettoyer et compiler le projet
- mvn clean compile

### Exécuter les tests unitaires
- mvn test

### Vérifier la qualité du code avec Checkstyle
- mvn checkstyle:checkstyle

### Générer le rapport de couverture de code avec JaCoCo
- mvn jacoco:report

