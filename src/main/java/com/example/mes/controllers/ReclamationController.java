package com.example.mes.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.mes.entities.Reclamation;
import com.example.mes.entities.StatutRec;
import com.example.mes.repositories.ReclamationRepository;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/reclamations")
public class ReclamationController {

    @Autowired
    private ReclamationRepository reclamationRepository;

    // CREATE: Add a new Reclamation
    @PostMapping
    public ResponseEntity<Reclamation> createReclamation(@RequestBody Reclamation reclamation) {
        Reclamation savedReclamation = reclamationRepository.save(reclamation);
        return ResponseEntity.status(201).body(savedReclamation); // Created status code
    }

    // READ: Get all Reclamations
    @GetMapping
    public List<Reclamation> getAllReclamations() {
        return reclamationRepository.findAll();
    }

    // READ: Get a single Reclamation by ID
    @GetMapping("/{id}")
    public ResponseEntity<Reclamation> getReclamationById(@PathVariable Long id) {
        Reclamation reclamation = reclamationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reclamation not found"));
        return ResponseEntity.ok(reclamation);
    }

    // UPDATE: Update the statut of a Reclamation by ID
    @PutMapping("/{id}/statut")
    public ResponseEntity<Reclamation> updateStatut(@PathVariable Long id, @RequestBody String statut) {
        // Find the reclamation by id
        Reclamation reclamation = reclamationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reclamation not found"));

        // Map the String statut to the Statut enum
        StatutRec statutEnum = StatutRec.valueOf(statut.toUpperCase());

        // Update the statut of the reclamation
        reclamation.setStatut(statutEnum);

        // Save the updated reclamation
        Reclamation updatedReclamation = reclamationRepository.save(reclamation);

        // Return the updated reclamation
        return ResponseEntity.ok(updatedReclamation);
    }


    // UPDATE: Update the whole Reclamation by ID
    @PutMapping("/{id}")
    public ResponseEntity<Reclamation> updateReclamation(@PathVariable Long id, @RequestBody Reclamation reclamationDetails) {
        Reclamation reclamation = reclamationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reclamation not found"));

        reclamation.setDescription(reclamationDetails.getDescription());
        reclamation.setPrioriteDemande(reclamationDetails.getPrioriteDemande());
        reclamation.setType(reclamationDetails.getType());
        reclamation.setStatut(reclamationDetails.getStatut());

        Reclamation updatedReclamation = reclamationRepository.save(reclamation);
        return ResponseEntity.ok(updatedReclamation);
    }

    // DELETE: Delete a Reclamation by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReclamation(@PathVariable Long id) {
        Reclamation reclamation = reclamationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reclamation not found"));
        
        reclamationRepository.delete(reclamation);
        return ResponseEntity.noContent().build(); // 204 No Content
    }
}
