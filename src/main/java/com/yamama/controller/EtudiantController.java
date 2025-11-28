package com.yamama.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.yamama.entities.Classe;
import com.yamama.entities.Etudiant;
import com.yamama.repos.ClasseRepository;
import com.yamama.repos.EtudiantRepository;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/etudiants")
@CrossOrigin(origins = "*")
public class EtudiantController {
    
    @Autowired
    private EtudiantRepository etudiantRepository;
    
    @Autowired
    private ClasseRepository classeRepository;
    
    @GetMapping
    public List<Etudiant> getAllEtudiants() {
        return etudiantRepository.findAll();
    }
    
    @GetMapping("/{nce}")
    public Etudiant getEtudiantByNce(@PathVariable String nce) {
        return etudiantRepository.findById(nce).orElse(null);
    }
    
    @GetMapping("/classe/{codClass}")
    public List<Etudiant> getEtudiantsByClasse(@PathVariable Long codClass) {
        return etudiantRepository.findByClasseOrderByNom(codClass);
    }
    
    @PostMapping
    public Etudiant createEtudiant(@RequestBody Map<String, Object> payload) {
        Etudiant etudiant = new Etudiant();
        etudiant.setNce((String) payload.get("nce"));
        etudiant.setNom((String) payload.get("nom"));
        etudiant.setPrenom((String) payload.get("prenom"));
        etudiant.setLieuNais((String) payload.get("lieuNais"));
        
        Long codClass = ((Number) payload.get("codClass")).longValue();
        Classe classe = classeRepository.findById(codClass).orElse(null);
        etudiant.setClasse(classe);
        
        return etudiantRepository.save(etudiant);
    }
    
    @PutMapping("/{nce}")
    public Etudiant updateEtudiant(@PathVariable String nce, @RequestBody Etudiant etudiant) {
        etudiant.setNce(nce);
        return etudiantRepository.save(etudiant);
    }
    
    @DeleteMapping("/{nce}")
    public void deleteEtudiant(@PathVariable String nce) {
        etudiantRepository.deleteById(nce);
    }
}
