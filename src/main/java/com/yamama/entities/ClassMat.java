package com.yamama.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class ClassMat {
    @EmbeddedId
    private ClassMatId id;

    private Double coef;
    private Integer chsm; // Charge Horaire Semestrielle Matière

    @ManyToOne
    @MapsId("codMat")
    @JoinColumn(name = "codMat")
    private Matiere matiere;

    @ManyToOne
    @MapsId("codClass")
    @JoinColumn(name = "codClass")
    private Classe classe;
}