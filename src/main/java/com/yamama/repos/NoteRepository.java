package com.yamama.repos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.yamama.entities.Note;
import com.yamama.entities.NoteId;

public interface NoteRepository extends JpaRepository<Note, NoteId> {

    // Notes d'un étudiant
    @Query("SELECT n FROM Note n WHERE n.etudiant.nce = :nce")
    List<Note> findByEtudiant(@Param("nce") String nce);

    // Using Spring Data JPA derived query method (alternative)
    List<Note> findByEtudiant_Nce(String nce);

    // Note d'un étudiant dans une matière
    @Query("SELECT n FROM Note n WHERE n.etudiant.nce = :nce AND n.matiere.codMat = :codMat")
    Note findByEtudiantAndMatiere(@Param("nce") String nce, @Param("codMat") String codMat);

    // Notes d'une classe
    @Query("SELECT n FROM Note n WHERE n.etudiant.classe.codClass = :codClass")
    List<Note> findByClasse(@Param("codClass") Long codClass);
}