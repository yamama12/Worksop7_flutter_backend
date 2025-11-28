package com.yamama.repos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.yamama.entities.Matiere;

public interface MatiereRepository extends JpaRepository<Matiere, String> {
	
    Matiere findByCodMat(String codMat);
    
    @Query("SELECT DISTINCT cm.matiere FROM ClassMat cm WHERE cm.classe.codClass = :codClass")
    List<Matiere> findMatieresByClasse(@Param("codClass") Long codClass);

}
