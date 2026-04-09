package com.example.mes.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.mes.entities.Incident;
import com.example.mes.entities.StatutRec;
import com.example.mes.repositories.IncidentRepository;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/reclamations")
public class IncidentController {

    @Autowired
    private IncidentRepository reclamationRepository;

    // CREATE: Add a new Reclamation
    @PostMapping
    public ResponseEntity<Incident> createReclamation(@RequestBody Incident reclamation) {
        Incident savedReclamation = reclamationRepository.save(reclamation);
        return ResponseEntity.status(201).body(savedReclamation); // Created status code
    }

    // READ: Get all Reclamations
    @GetMapping
    public List<Incident> getAllReclamations() {
        return reclamationRepository.findAll();
    }

    // READ: Get a single Reclamation by ID
    @GetMapping("/{id}")
    public ResponseEntity<Incident> getReclamationById(@PathVariable Long id) {
        Incident reclamation = reclamationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reclamation not found"));
        return ResponseEntity.ok(reclamation);
    }

    @PutMapping("/statut/{id}")
    public ResponseEntity<Incident> updateStatut(@PathVariable Long id, @RequestBody String statut) {
    	 System.out.println(">>> Reached updateStatut with ID = " + id + ", statut = " + statut);
        try {
            // Clean the string (remove surrounding quotes if present)
            statut = statut.replace("\"", ""); // Optional, but keeps it robust

            StatutRec statutEnum = StatutRec.valueOf(statut.toUpperCase());

            Incident reclamation = reclamationRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Reclamation not found"));

            reclamation.setStatut(statutEnum);
            Incident updated = reclamationRepository.save(reclamation);

            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(null); // Invalid statut string
        } catch (Exception e) {
            return ResponseEntity.status(500).body(null);
        }
    }




    // UPDATE: Update the whole Reclamation by ID
    @PutMapping("/{id}")
    public ResponseEntity<Incident> updateReclamation(@PathVariable Long id, @RequestBody Incident reclamationDetails) {
        Incident reclamation = reclamationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reclamation not found"));

        reclamation.setDescription(reclamationDetails.getDescription());
        reclamation.setPrioriteDemande(reclamationDetails.getPrioriteDemande());
        reclamation.setType(reclamationDetails.getType());
        reclamation.setStatut(reclamationDetails.getStatut());

        Incident updatedReclamation = reclamationRepository.save(reclamation);
        return ResponseEntity.ok(updatedReclamation);
    }

    // DELETE: Delete a Reclamation by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReclamation(@PathVariable Long id) {
        Incident reclamation = reclamationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reclamation not found"));
        
        reclamationRepository.delete(reclamation);
        return ResponseEntity.noContent().build(); // 204 No Content
    }
    
    @GetMapping("/by-operateur/{operateurId}")
    public List<Incident> getByOperateur(@PathVariable Long operateurId) {
        return reclamationRepository.findByOperateurId(operateurId);
    }
    
    @GetMapping("/by-responsable/{responsableId}")
    public List<Incident> getByResponsable(@PathVariable Long responsableId) {
        return reclamationRepository.findByResponsableId(responsableId);
    }

}
