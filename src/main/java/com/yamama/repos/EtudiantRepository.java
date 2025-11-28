package com.yamama.repos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.yamama.entities.Etudiant;

public interface EtudiantRepository extends JpaRepository<Etudiant, String> {
    List<Etudiant> findByClasse_CodClass(Long codClass);

    // Remove duplicate method - use this one instead
    @Query("SELECT e FROM Etudiant e WHERE e.classe.codClass = :codClass ORDER BY e.nom, e.prenom")
    List<Etudiant> findByClasseOrderByNom(@Param("codClass") Long codClass);

}