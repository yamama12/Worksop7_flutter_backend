package com.yamama.config;

import java.text.SimpleDateFormat;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;

import com.yamama.entities.Absence;
import com.yamama.entities.Classe;
import com.yamama.entities.Departement;
import com.yamama.entities.Etudiant;
import com.yamama.entities.Matiere;
import com.yamama.repos.AbsenceRepository;
import com.yamama.repos.ClasseRepository;
import com.yamama.repos.DepartementRepository;
import com.yamama.repos.EtudiantRepository;
import com.yamama.repos.MatiereRepository;

public class DataInitializer implements CommandLineRunner {
	
	@Autowired
    private DepartementRepository departementRepository;
    
    @Autowired
    private ClasseRepository classeRepository;
    
    @Autowired
    private EtudiantRepository etudiantRepository;
    
    @Autowired
    private MatiereRepository matiereRepository;
    
    @Autowired
    private AbsenceRepository absenceRepository;
    
    @Override
    public void run(String... args) throws Exception {
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        
        // Créer des départements
        Departement dept1 = new Departement();
        dept1.setNomDept("TI");
        dept1 = departementRepository.save(dept1);
        
        Departement dept2 = new Departement();
        dept2.setNomDept("RSI");
        dept2 = departementRepository.save(dept2);
        
        // Créer des classes
        Classe classe1 = new Classe();
        classe1.setNomClass("DSI33");
        classe1.setNbrEtud(25);
        classe1.setDepartement(dept1);
        classe1 = classeRepository.save(classe1);
        
        Classe classe2 = new Classe();
        classe2.setNomClass("DSI32");
        classe2.setNbrEtud(30);
        classe2.setDepartement(dept1);
        classe2 = classeRepository.save(classe2);
        
        // Créer des étudiants
        Etudiant etudiant1 = new Etudiant();
        etudiant1.setNce("E1");
        etudiant1.setNom("Ben Foulen1");
        etudiant1.setPrenom("Foulen1");
        etudiant1.setDateNais(sdf.parse("01-01-2000"));
        etudiant1.setLieuNais("Tunis");
        etudiant1.setClasse(classe1);
        etudiant1 = etudiantRepository.save(etudiant1);
        
        Etudiant etudiant2 = new Etudiant();
        etudiant2.setNce("E2");
        etudiant2.setNom("Ben Foulen2");
        etudiant2.setPrenom("Foulen2");
        etudiant2.setDateNais(sdf.parse("15-05-2001"));
        etudiant2.setLieuNais("Sfax");
        etudiant2.setClasse(classe1);
        etudiant2 = etudiantRepository.save(etudiant2);
        
        // Créer des matières
        Matiere matiere1 = new Matiere();
        matiere1.setCodMat("AFCP");
        matiere1.setIntMat("Framework Cross Platform");
        matiere1.setDescription("Développement mobile");
        matiere1 = matiereRepository.save(matiere1);
        
        Matiere matiere2 = new Matiere();
        matiere2.setCodMat("SOA");
        matiere2.setIntMat("Architecture Orientée Service");
        matiere2.setDescription("Services web");
        matiere2 = matiereRepository.save(matiere2);
        
        // Créer des absences
        Absence absence1 = new Absence();
        absence1.setEtudiant(etudiant1);
        absence1.setMatiere(matiere1);
        absence1.setDateA(sdf.parse("11-11-2025"));
        absence1.setNha(1.5);
        absenceRepository.save(absence1);
        
        Absence absence2 = new Absence();
        absence2.setEtudiant(etudiant1);
        absence2.setMatiere(matiere1);
        absence2.setDateA(sdf.parse("04-10-2025"));
        absence2.setNha(4.5);
        absenceRepository.save(absence2);
        
        Absence absence3 = new Absence();
        absence3.setEtudiant(etudiant1);
        absence3.setMatiere(matiere2);
        absence3.setDateA(sdf.parse("20-10-2025"));
        absence3.setNha(1.5);
        absenceRepository.save(absence3);
        
        Absence absence4 = new Absence();
        absence4.setEtudiant(etudiant1);
        absence4.setMatiere(matiere2);
        absence4.setDateA(sdf.parse("23-10-2025"));
        absence4.setNha(3.0);
        absenceRepository.save(absence4);
        
        Absence absence5 = new Absence();
        absence5.setEtudiant(etudiant1);
        absence5.setMatiere(matiere2);
        absence5.setDateA(sdf.parse("16-10-2025"));
        absence5.setNha(3.0);
        absenceRepository.save(absence5);
        
        System.out.println("✅ Données de test initialisées avec succès!");
    }

}
