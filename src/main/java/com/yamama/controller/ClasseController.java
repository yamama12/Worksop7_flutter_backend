package com.yamama.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.yamama.entities.Classe;
import com.yamama.entities.Departement;
import com.yamama.repos.ClasseRepository;
import com.yamama.repos.DepartementRepository;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/classes")
@CrossOrigin(origins = "*")
public class ClasseController {
    
    @Autowired
    private ClasseRepository classeRepository;
    
    @Autowired
    private DepartementRepository departementRepository;
    
    @GetMapping
    public List<Classe> getAllClasses() {
        return classeRepository.findAll();
    }
    
    @GetMapping("/{id}")
    public Classe getClasseById(@PathVariable Long id) {
        return classeRepository.findById(id).orElse(null);
    }
    
    @GetMapping("/departement/{codDept}")
    public List<Classe> getClassesByDepartement(@PathVariable Long codDept) {
        return classeRepository.findByDepartement_CodDept(codDept);
    }
    
    @PostMapping
    public Classe createClasse(@RequestBody Map<String, Object> payload) {
        Classe classe = new Classe();
        classe.setNomClass((String) payload.get("nomClass"));
        classe.setNbrEtud((Integer) payload.get("nbrEtud"));
        
        Long codDept = ((Number) payload.get("codDept")).longValue();
        Departement dept = departementRepository.findById(codDept).orElse(null);
        classe.setDepartement(dept);
        
        return classeRepository.save(classe);
    }
    
    @PutMapping("/{id}")
    public Classe updateClasse(@PathVariable Long id, @RequestBody Classe classe) {
        classe.setCodClass(id);
        return classeRepository.save(classe);
    }
    
    @DeleteMapping("/{id}")
    public void deleteClasse(@PathVariable Long id) {
        classeRepository.deleteById(id);
    }
}
