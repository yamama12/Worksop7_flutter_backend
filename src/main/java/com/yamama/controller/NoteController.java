package com.yamama.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.yamama.repos.ClassMatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.yamama.entities.ClassMat;
import com.yamama.entities.Etudiant;
import com.yamama.entities.Matiere;
import com.yamama.entities.Note;
import com.yamama.entities.NoteId;
import com.yamama.repos.EtudiantRepository;
import com.yamama.repos.MatiereRepository;
import com.yamama.repos.NoteRepository;

@RestController
@RequestMapping("/api/notes")
@CrossOrigin(origins = "*")
public class NoteController {
    
    @Autowired
    private NoteRepository noteRepository;
    
    @Autowired
    private EtudiantRepository etudiantRepository;
    
    @Autowired
    private MatiereRepository matiereRepository;
    
    @Autowired
    private ClassMatRepository classMatRepository;
    
    // Notes d'un étudiant
    @GetMapping("/etudiant/{nce}")
    public List<Note> getNotesByEtudiant(@PathVariable String nce) {
        return noteRepository.findByEtudiant(nce);
    }
    
    // Calculer la moyenne d'un étudiant
    @GetMapping("/etudiant/{nce}/moyenne")
    public Map<String, Object> getMoyenneEtudiant(@PathVariable String nce) {
        List<Note> notes = noteRepository.findByEtudiant(nce);
        Etudiant etudiant = etudiantRepository.findById(nce).orElse(null);
        
        double sommeNotesPonderees = 0;
        double sommeCoefficients = 0;
        
        for (Note note : notes) {
            ClassMat cm = classMatRepository.findByClasseAndMatiere(
                etudiant.getClasse().getCodClass(), 
                note.getMatiere().getCodMat()
            );
            if (cm != null) {
                sommeNotesPonderees += note.getValeurNote() * cm.getCoef();
                sommeCoefficients += cm.getCoef();
            }
        }
        
        double moyenne = sommeCoefficients > 0 ? sommeNotesPonderees / sommeCoefficients : 0;
        
        Map<String, Object> result = new HashMap<>();
        result.put("nce", nce);
        result.put("nom", etudiant.getNom());
        result.put("prenom", etudiant.getPrenom());
        result.put("moyenne", Math.round(moyenne * 100.0) / 100.0);
        
        return result;
    }
    
    // Moyennes d'une classe
    @GetMapping("/classe/{codClass}/moyennes")
    public List<Map<String, Object>> getMoyennesClasse(@PathVariable Long codClass) {
        List<Etudiant> etudiants = etudiantRepository.findByClasse_CodClass(codClass);
        List<Map<String, Object>> moyennes = new ArrayList<>();
        
        for (Etudiant etudiant : etudiants) {
            Map<String, Object> moyenneData = getMoyenneEtudiant(etudiant.getNce());
            moyennes.add(moyenneData);
        }
        
        return moyennes;
    }
    
    @PostMapping
    public Note createNote(@RequestBody Map<String, Object> payload) {
        Note note = new Note();
        
        String nce = (String) payload.get("nce");
        String codMat = (String) payload.get("codMat");
        Double valeur = ((Number) payload.get("valeurNote")).doubleValue();
        
        Etudiant etudiant = etudiantRepository.findById(nce).orElse(null);
        Matiere matiere = matiereRepository.findById(codMat).orElse(null);
        
        NoteId id = new NoteId();
        id.setNce(nce);
        id.setCodMat(codMat);
        
        note.setId(id);
        note.setEtudiant(etudiant);
        note.setMatiere(matiere);
        note.setValeurNote(valeur);
        
        return noteRepository.save(note);
    }
}