package com.yamama.repos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.yamama.entities.ClassMat;
import com.yamama.entities.ClassMatId;

public interface ClassMatRepository extends JpaRepository<ClassMat, ClassMatId> {
    List<ClassMat> findByClasse_CodClass(Long codClass);

    @Query("SELECT cm FROM ClassMat cm WHERE cm.classe.codClass = :codClass AND cm.matiere.codMat = :codMat")
    ClassMat findByClasseAndMatiere(@Param("codClass") Long codClass, @Param("codMat") String codMat);
}