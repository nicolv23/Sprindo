// TacheImpl.java
void ajouterTache(String projetId, String sprintId, Tache t);
Tache getTache(String projetId, String sprintId, String tacheId);
List<Tache> getTachesParSprint(String projetId, String sprintId);
void assignerTache(String projetId, String sprintId, String tacheId,
                   String utilisateur);
