package com.yamama.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.yamama.entities.Absence;
import com.yamama.entities.AbsenceId;
import com.yamama.entities.Etudiant;
import com.yamama.entities.Matiere;
import com.yamama.repos.AbsenceRepository;
import com.yamama.repos.EtudiantRepository;
import com.yamama.repos.MatiereRepository;

import java.text.SimpleDateFormat;
import java.util.*;

@RestController
@RequestMapping("/api/absences")
@CrossOrigin(origins = "*")
public class AbsenceController {

    @Autowired
    private AbsenceRepository absenceRepository;

    @Autowired
    private EtudiantRepository etudiantRepository;

    @Autowired
    private MatiereRepository matiereRepository;

    // 🔹 Liste complète
    @GetMapping
    public List<Absence> getAllAbsences() {
        return absenceRepository.findAll();
    }

    // 🔹 Absences d'un étudiant
    @GetMapping("/etudiant/{nce}")
    public List<Absence> getAbsencesByEtudiant(@PathVariable String nce) {
        return absenceRepository.findByEtudiant_NceOrderById_DateA(nce);
    }

    // 🔹 Totaux par matière + total général
    @GetMapping("/etudiant/{nce}/total")
    public Map<String, Object> getTotalAbsencesByMatiere(@PathVariable String nce) {
        List<Object[]> results = absenceRepository.getTotalAbsencesByMatiere(nce);
        Double totalGeneral = absenceRepository.getTotalGeneralByEtudiant(nce);

        List<Map<String, Object>> details = new ArrayList<>();

        for (Object[] row : results) {
            Map<String, Object> map = new HashMap<>();
            map.put("codMat", row[0]);
            map.put("totalNHA", row[1]);
            details.add(map);
        }

        Map<String, Object> response = new HashMap<>();
        response.put("details", details);
        response.put("totalGeneral", totalGeneral != null ? totalGeneral : 0.0);

        return response;
    }

    // 🔹 Ajouter absence
    @PostMapping
    public ResponseEntity<?> createAbsence(@RequestBody Map<String, Object> payload) {
        try {
            System.out.println("📦 Données reçues: " + payload);
            
            // Extraction des données
            String codMat = (String) payload.get("codMat");
            String nce = (String) payload.get("nce");
            String dateAStr = (String) payload.get("dateA");
            Double nha = convertToDouble(payload.get("nha"));
            
            // Validation
            if (codMat == null || codMat.trim().isEmpty()) {
                return ResponseEntity.badRequest().body("Le champ codMat est requis");
            }
            if (nce == null || nce.trim().isEmpty()) {
                return ResponseEntity.badRequest().body("Le champ nce est requis");
            }
            if (nha == null) {
                return ResponseEntity.badRequest().body("Le champ nha est requis");
            }
            
            // Conversion de la date
            Date dateA;
            if (dateAStr != null && !dateAStr.trim().isEmpty()) {
                dateA = java.sql.Date.valueOf(dateAStr);
            } else {
                dateA = new Date();
            }
            
            // Création de l'ID composite
            AbsenceId absenceId = new AbsenceId(codMat.trim(), nce.trim(), dateA);
            
            // Création de l'absence
            Absence absence = new Absence();
            absence.setId(absenceId);
            absence.setNha(nha);
            
            // ⚠️ IMPORTANT: Charger les entités liées depuis la base
            Matiere matiere = matiereRepository.findById(codMat.trim())
                .orElseThrow(() -> new RuntimeException("Matière non trouvée: " + codMat));
            Etudiant etudiant = etudiantRepository.findById(nce.trim())
                .orElseThrow(() -> new RuntimeException("Étudiant non trouvé: " + nce));
            
            absence.setMatiere(matiere);
            absence.setEtudiant(etudiant);
            
            System.out.println("💾 Sauvegarde de l'absence: " + absence);
            
            Absence savedAbsence = absenceRepository.save(absence);
            
            return ResponseEntity.ok(savedAbsence);
            
        } catch (Exception e) {
            System.err.println("❌ Erreur création absence: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.internalServerError()
                .body("Erreur serveur: " + e.getMessage());
        }
    }

    private Double convertToDouble(Object value) {
        if (value instanceof Double) return (Double) value;
        if (value instanceof Integer) return ((Integer) value).doubleValue();
        if (value instanceof String) return Double.parseDouble((String) value);
        return null;
    }
    // 🔹 Modifier une absence - VERSION UNIQUE CORRIGÉE
    @PutMapping("/update")
    public ResponseEntity<?> updateAbsence(@RequestBody Map<String, Object> payload) {
        try {
            System.out.println("🔄 Requête de modification reçue: " + payload);
            
            // Anciennes données pour identifier l'absence
            String nce = (String) payload.get("nce");
            String oldCodMat = (String) payload.get("oldCodMat");
            String dateAStr = (String) payload.get("dateA");
            
            // Nouvelles données
            String newCodMat = (String) payload.get("newCodMat");
            Double newNha = ((Number) payload.get("nha")).doubleValue();

            System.out.println("📦 Données: nce=" + nce + ", oldCodMat=" + oldCodMat + 
                              ", dateA=" + dateAStr + ", newCodMat=" + newCodMat + ", newNha=" + newNha);

            // Parser la date
            Date dateA = new SimpleDateFormat("yyyy-MM-dd").parse(dateAStr);

            // Identifier l'absence existante
            AbsenceId oldId = new AbsenceId(oldCodMat, nce, dateA);
            System.out.println("🔍 Recherche absence avec ID: " + oldId);
            
            Optional<Absence> existingAbsenceOpt = absenceRepository.findById(oldId);

            if (existingAbsenceOpt.isEmpty()) {
                System.out.println("❌ Absence non trouvée avec cet ID");
                // Lister toutes les absences pour debug
                List<Absence> allAbsences = absenceRepository.findAll();
                System.out.println("📋 Toutes les absences en base:");
                for (Absence abs : allAbsences) {
                    System.out.println("   - " + abs.getId() + " - " + 
                                     (abs.getEtudiant() != null ? abs.getEtudiant().getNce() : "null") + 
                                     " - " + (abs.getMatiere() != null ? abs.getMatiere().getCodMat() : "null") + 
                                     " - " + abs.getDateA());
                }
                return ResponseEntity.badRequest().body("Absence non trouvée avec les paramètres fournis");
            }

            Absence existingAbsence = existingAbsenceOpt.get();
            System.out.println("✅ Absence trouvée: " + existingAbsence.getId());

            // Vérifier si la matière a changé
            if (!oldCodMat.equals(newCodMat)) {
                System.out.println("🔄 Changement de matière détecté");
                
                // Supprimer l'ancienne absence
                absenceRepository.deleteById(oldId);
                
                // Vérifier la nouvelle matière
                Matiere newMatiere = matiereRepository.findById(newCodMat)
                    .orElseThrow(() -> new RuntimeException("Matière non trouvée: " + newCodMat));
                
                // Créer une nouvelle absence avec la nouvelle matière
                AbsenceId newId = new AbsenceId(newCodMat, nce, dateA);
                Absence newAbsence = new Absence();
                newAbsence.setId(newId);
                newAbsence.setDateA(dateA);
                newAbsence.setNha(newNha);
                newAbsence.setEtudiant(existingAbsence.getEtudiant());
                newAbsence.setMatiere(newMatiere);
                
                Absence savedAbsence = absenceRepository.save(newAbsence);
                System.out.println("✅ Nouvelle absence créée: " + savedAbsence.getId());
                return ResponseEntity.ok(savedAbsence);
                
            } else {
                // Mettre à jour seulement les heures
                System.out.println("📝 Mise à jour des heures seulement");
                existingAbsence.setNha(newNha);
                Absence updatedAbsence = absenceRepository.save(existingAbsence);
                System.out.println("✅ Absence mise à jour: " + updatedAbsence.getId());
                return ResponseEntity.ok(updatedAbsence);
            }

        } catch (Exception e) {
            System.err.println("❌ Erreur lors de la modification: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Erreur lors de la modification: " + e.getMessage());
        }
    }
    // 🔹 Supprimer une absence
    @DeleteMapping
    public ResponseEntity<?> deleteAbsence(@RequestBody Map<String, Object> payload) {
        try {
            String nce = (String) payload.get("nce");
            String codMat = (String) payload.get("codMat");
            String dateStr = (String) payload.get("dateA");

            Date dateA = new SimpleDateFormat("yyyy-MM-dd").parse(dateStr);
            AbsenceId id = new AbsenceId(codMat, nce, dateA);

            if (!absenceRepository.existsById(id)) {
                return ResponseEntity.badRequest().body("Absence non trouvée");
            }

            absenceRepository.deleteById(id);
            return ResponseEntity.ok("Absence supprimée avec succès");

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Erreur lors de la suppression: " + e.getMessage());
        }
    }

    // 🔹 Alternative avec URL parameters pour DELETE
    @DeleteMapping("/{nce}/{codMat}/{dateA}")
    public ResponseEntity<?> deleteAbsenceByPath(
            @PathVariable String nce, 
            @PathVariable String codMat, 
            @PathVariable String dateA) {
        try {
            Date date = new SimpleDateFormat("yyyy-MM-dd").parse(dateA);
            AbsenceId id = new AbsenceId(codMat, nce, date);

            if (!absenceRepository.existsById(id)) {
                return ResponseEntity.badRequest().body("Absence non trouvée");
            }

            absenceRepository.deleteById(id);
            return ResponseEntity.ok("Absence supprimée avec succès");

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Erreur lors de la suppression: " + e.getMessage());
        }
    }

    // 🔹 Endpoint de débogage pour voir toutes les absences
    @GetMapping("/debug/all")
    public List<Map<String, Object>> debugAllAbsences() {
        List<Absence> absences = absenceRepository.findAll();
        List<Map<String, Object>> result = new ArrayList<>();
        
        for (Absence abs : absences) {
            Map<String, Object> map = new HashMap<>();
            map.put("nce", abs.getEtudiant() != null ? abs.getEtudiant().getNce() : "null");
            map.put("codMat", abs.getMatiere() != null ? abs.getMatiere().getCodMat() : "null");
            map.put("dateA", abs.getDateA());
            map.put("nha", abs.getNha());
            map.put("id", abs.getId().toString());
            result.add(map);
        }
        
        return result;
    }
}