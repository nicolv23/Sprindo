# inf2050-a2025

# Sprindo – Gestionnaire de projets en Java

Intégration Continue et Tests Avancés  

---

## Équipe

- **Nicolas David Lazarte Vela** – LAZN80120000  
- **Yehi Audrey Stephy Datcha**   
- **Fawzi Ouakkouche**  

---

## Objectifs du projet

- Mise en place du pipeline CI/CD avec Github  
- Tests de mutation avec PITest  
- Analyses statiques (Checkstyle, PMD, SpotBugs)  
- Tests unitaires et d’intégration (Surefire & Failsafe)  
- Publication automatique de la JavaDoc  
- Protection de la branche principale et validation via Merge Request  

---

## Structure du Projet

- Code source : `src/main/java`  
- Tests unitaires : `src/test/java`  
- Tests d’intégration : `src/integration-test/java`  
- CI/CD : `.gitlab-ci.yml`  
- Rapports générés : `target/`  

---

## Qualité du code & couverture

- Couverture de code JaCoCo : ≥ 90%  
- Tests de mutation PITest : 80% des mutants tués  
- Analyses statiques : 0 violation détectée (Checkstyle, PMD, SpotBugs)  

---

## Gestion Agile

- Backlog et suivi des tâches : [JIRA](lien_vers_board_jira)  
- Merge Requests protégées avec pipelines automatisés  
- Historique préservé et suivi des contributions  

---

## Liens utiles

- [Projet GitLab](git@gitlab.info.uqam.ca:lazarte_vela.nicolas_david/inf2050-a2025.git)  
- [Rapport PDF Sprint 3](docs/rapport_sprint3.pdf)  

---

## Notes

- Tous les artefacts de tests, rapports et documentation sont générés automatiquement par le pipeline CI/CD.
