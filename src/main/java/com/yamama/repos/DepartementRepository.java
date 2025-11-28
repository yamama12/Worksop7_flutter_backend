package com.yamama.repos;


import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.yamama.entities.Departement;

@Repository
public interface DepartementRepository extends JpaRepository<Departement, Long> {

	List<Departement> findAll();

	Optional<Departement> findById(Long id);
	Departement findByNomDept(String nomDept);
}