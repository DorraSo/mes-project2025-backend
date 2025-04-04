package com.example.mes.controllers;


import com.example.mes.entities.Tache;
import com.example.mes.repositories.TacheRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/taches")
public class TacheController {

    @Autowired
    private TacheRepository tacheRepository;

    // Create a new task
    @PostMapping
    public ResponseEntity<Tache> createTache(@RequestBody Tache tache) {
        Tache savedTache = tacheRepository.save(tache);
        return ResponseEntity.status(201).body(savedTache);
    }

    // Get all tasks
    @GetMapping
    public List<Tache> getAllTaches() {
        return tacheRepository.findAll();
    }

    // Get task by id
    @GetMapping("/{id}")
    public ResponseEntity<Tache> getTacheById(@PathVariable Long id) {
        Tache tache = tacheRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tache not found"));
        return ResponseEntity.ok(tache);
    }

    // Update a task
    @PutMapping("/{id}")
    public ResponseEntity<Tache> updateTache(@PathVariable Long id, @RequestBody Tache tacheDetails) {
        Tache tache = tacheRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tache not found"));

        tache.setNom(tacheDetails.getNom());
        tache.setDate(tacheDetails.getDate());
        tache.setPeriode(tacheDetails.getPeriode());

        Tache updatedTache = tacheRepository.save(tache);
        return ResponseEntity.ok(updatedTache);
    }

    // Delete a task
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTache(@PathVariable Long id) {
        Tache tache = tacheRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tache not found"));

        tacheRepository.delete(tache);
        return ResponseEntity.noContent().build();
    }
}
