package com.yamama.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Date;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Absence {
    @EmbeddedId
    private AbsenceId id;

    private Double nha; // Nombre Heures Absences

    @ManyToOne
    @MapsId("codMat")
    @JoinColumn(name = "codMat")
    private Matiere matiere;

    @ManyToOne
    @MapsId("nce")
    @JoinColumn(name = "nce")
    private Etudiant etudiant;
    
    // Méthodes pour accéder à dateA via l'ID
    public Date getDateA() {
        return id != null ? id.getDateA() : null;
    }
    
    public void setDateA(Date dateA) {
        if (id == null) {
            id = new AbsenceId();
        }
        id.setDateA(dateA);
    }
}