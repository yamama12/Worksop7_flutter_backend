package com.yamama.repos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.yamama.entities.Absence;
import com.yamama.entities.AbsenceId;

public interface AbsenceRepository extends JpaRepository<Absence, AbsenceId> {

    List<Absence> findByEtudiant_Nce(String nce);

    // ✅ Correction ici
    List<Absence> findByEtudiant_NceOrderById_DateA(String nce);

    @Query("SELECT a.matiere.codMat, SUM(a.nha) FROM Absence a WHERE a.etudiant.nce = :nce GROUP BY a.matiere.codMat")
    List<Object[]> getTotalAbsencesByMatiere(@Param("nce") String nce);

    @Query("SELECT SUM(a.nha) FROM Absence a WHERE a.etudiant.nce = :nce")
    Double getTotalGeneralByEtudiant(@Param("nce") String nce);
}
