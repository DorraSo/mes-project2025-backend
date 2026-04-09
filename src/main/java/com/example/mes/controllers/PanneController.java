package com.example.mes.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.mes.entities.Panne;
import com.example.mes.repositories.PanneRepository;


@RestController
@RequestMapping("/api/pannes")
public class PanneController {

    @Autowired
    private PanneRepository panneRepo;

    @PostMapping
    public Panne createPanne(@RequestBody Panne panne) {
        return panneRepo.save(panne);
    }

    @GetMapping("/{id}")
    public Panne getPanne(@PathVariable Long id) {
        return panneRepo.findById(id).orElseThrow();
    }
    @PutMapping("/{id}")
    public ResponseEntity<Panne> updatePanne(@PathVariable Long id, @RequestBody Panne updatedPanne) {
        return panneRepo.findById(id)
            .map(existingPanne -> {
                // Update base Incident fields
                existingPanne.setTitre(updatedPanne.getTitre());
                existingPanne.setDescription(updatedPanne.getDescription());
                existingPanne.setPrioriteDemande(updatedPanne.getPrioriteDemande());
                existingPanne.setType(updatedPanne.getType());
                existingPanne.setStatut(updatedPanne.getStatut());

                // Update Panne-specific fields
                existingPanne.setLigneProduction(updatedPanne.getLigneProduction());
                existingPanne.setMachine(updatedPanne.getMachine());

                // Save and return updated entity
                Panne saved = panneRepo.save(existingPanne);
                return ResponseEntity.ok(saved);
            })
            .orElse(ResponseEntity.notFound().build());
    }
}