package modele;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Sprint {

    // Attributs
    private String id;
    private int numero;
    private String objectif;
    private LocalDate dateDebut;
    private LocalDate dateFin;

    // Constructeur complet
    public Sprint(String id, int numero, String objectif, LocalDate dateDebut, LocalDate dateFin) {
        this.id = id;
        this.numero = numero;
        this.objectif = objectif;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
    }

    // Getters
    public String getId() {
        return id;
    }

    public int getNumero() {
        return numero;
    }

    public String getObjectif() {
        return objectif;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    // Setters
    public void setId(String id) {
        this.id = id;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public void setObjectif(String objectif) {
        this.objectif = objectif;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    @Override
    public String toString() {
        return "Sprint{" + "id='" + id + '\'' +
                ", numero=" + numero +
                ", objectif='" + objectif + '\'' +
                ", dateDebut=" + dateDebut +
                ", dateFin=" + dateFin +
                '}';
    }
}