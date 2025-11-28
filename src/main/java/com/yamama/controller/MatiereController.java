package com.yamama.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.yamama.entities.Matiere;
import com.yamama.repos.MatiereRepository;

import java.util.List;

@RestController
@RequestMapping("/api/matieres")
@CrossOrigin(origins = "*")
public class MatiereController {
    
    @Autowired
    private MatiereRepository matiereRepository;
    
    @GetMapping
    public List<Matiere> getAllMatieres() {
        return matiereRepository.findAll();
    }
    
    @GetMapping("/{codMat}")
    public Matiere getMatiereById(@PathVariable String codMat) {
        return matiereRepository.findById(codMat).orElse(null);
    }
    
    @GetMapping("/classe/{codClass}")
    public List<Matiere> getMatieresByClasse(@PathVariable Long codClass) {
        return matiereRepository.findMatieresByClasse(codClass);
    }
    
    @PostMapping
    public Matiere createMatiere(@RequestBody Matiere matiere) {
        return matiereRepository.save(matiere);
    }
    
    @PutMapping("/{codMat}")
    public Matiere updateMatiere(@PathVariable String codMat, @RequestBody Matiere matiere) {
        matiere.setCodMat(codMat);
        return matiereRepository.save(matiere);
    }
    
    @DeleteMapping("/{codMat}")
    public void deleteMatiere(@PathVariable String codMat) {
        matiereRepository.deleteById(codMat);
    }
}
