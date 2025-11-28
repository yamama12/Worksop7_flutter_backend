package com.yamama.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import java.util.Date;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Etudiant {

    @Id
    private String nce; // Numéro Carte Étudiant

    private String nom;
    private String prenom;

    @Temporal(TemporalType.DATE)
    private Date dateNais;

    private String lieuNais;

    @ManyToOne
    @JoinColumn(name = "codClass")
    @JsonIgnore
    private Classe classe;

    @OneToMany(mappedBy = "etudiant", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Absence> absences;

    @OneToMany(mappedBy = "etudiant", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Note> notes;
}
