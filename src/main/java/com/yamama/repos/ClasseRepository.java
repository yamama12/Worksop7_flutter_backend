package com.yamama.repos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.yamama.entities.Classe;

public interface ClasseRepository extends JpaRepository<Classe, Long>{
	List<Classe> findByDepartement_CodDept(Long codDept);
	Classe findByNomClass(String nomClass);
}
