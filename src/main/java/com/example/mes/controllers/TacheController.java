package com.example.mes.controllers;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.mes.entities.Tache;
import com.example.mes.repositories.TacheRepository;

import java.util.List;

@RestController
@RequestMapping("/taches")
public class TacheController {

    @Autowired
    private TacheRepository tacheRepository;

    @GetMapping
    public List<Tache> getAllTaches() {
        return tacheRepository.findAll();
    }

    @GetMapping("/{id}")
    public Tache getTacheById(@PathVariable Long id) {
        return tacheRepository.findById(id).orElse(null);
    }

    // ✅ Create a task with only: operateur, machine, ordreDeProduction
    @PostMapping
    public Tache createTache(@RequestBody Tache tacheInput) {
        Tache tache = Tache.builder()
                .operateur(tacheInput.getOperateur()) // attend un objet User avec un ID valide
                .machine(tacheInput.getMachine())
                .ordreDeProduction(tacheInput.getOrdreDeProduction())
                .dateDebutEstime(tacheInput.getDateDebutEstime())
                .dateFinEstime(tacheInput.getDateFinEstime())
                .statut(tacheInput.getStatut())
                .build();

        return tacheRepository.save(tache);
    }

    @PutMapping("/{id}")
    public Tache updateTache(@PathVariable Long id, @RequestBody Tache updatedTache) {
        return tacheRepository.findById(id).map(tache -> {
            tache.setOperateur(updatedTache.getOperateur());
            tache.setMachine(updatedTache.getMachine());
            tache.setOrdreDeProduction(updatedTache.getOrdreDeProduction());
            tache.setDateDebutEstime(updatedTache.getDateDebutEstime());
            tache.setDateDebut(updatedTache.getDateDebut());
            tache.setDateFinEstime(updatedTache.getDateFinEstime());
            tache.setDateFin(updatedTache.getDateFin());
            tache.setStatut(updatedTache.getStatut());
            return tacheRepository.save(tache);
        }).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void deleteTache(@PathVariable Long id) {
        tacheRepository.deleteById(id);
    }
    
    
    @GetMapping("/by-operateur/{operateurId}")
    public ResponseEntity<?> getTachesByOperateur(@PathVariable Long operateurId) {
        try {
            List<Tache> taches = tacheRepository.findByOperateurId(operateurId);
            if (taches.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Aucune tâche trouvée pour l'opérateur ID: " + operateurId);
            }
            return ResponseEntity.ok(taches);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur lors de la récupération des tâches : " + e.getMessage());
        }
    }
}
