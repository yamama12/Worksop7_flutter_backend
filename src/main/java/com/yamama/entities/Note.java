package com.yamama.entities;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

import jakarta.persistence.Embeddable;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Note {
    @EmbeddedId
    private NoteId id;
    
    private Double valeurNote;
    
    @ManyToOne
    @MapsId("nce")
    @JoinColumn(name = "nce")
    private Etudiant etudiant;
    
    @ManyToOne
    @MapsId("codMat")
    @JoinColumn(name = "codMat")
    private Matiere matiere;
}


