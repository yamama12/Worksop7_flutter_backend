package com.yamama.controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.yamama.entities.Departement;
import com.yamama.repos.DepartementRepository;

import java.util.*;


@RestController
@RequestMapping("/api/departements")
@CrossOrigin(origins = "*")
public class DepartementController {
    
    @Autowired
    private DepartementRepository departementRepository;
    
    @GetMapping
    public List<Departement> getAllDepartements() {
        return departementRepository.findAll();
    }
    
    @GetMapping("/{id}")
    public Departement getDepartementById(@PathVariable Long id) {
        return departementRepository.findById(id).orElse(null);
    }
    
    @PostMapping
    public Departement createDepartement(@RequestBody Departement departement) {
        return departementRepository.save(departement);
    }
    
    @PutMapping("/{id}")
    public Departement updateDepartement(@PathVariable Long id, @RequestBody Departement departement) {
        departement.setCodDept(id);
        return departementRepository.save(departement);
    }
    
    @DeleteMapping("/{id}")
    public void deleteDepartement(@PathVariable Long id) {
        departementRepository.deleteById(id);
    }
}