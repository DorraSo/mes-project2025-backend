package com.example.mes.controllers;

import com.example.mes.entities.Feu;
import com.example.mes.repositories.FeuRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/feu")
@RequiredArgsConstructor
public class FeuController {

    private final FeuRepository feuRepository;

    // ➕ Ajouter un nouveau feu
    @PostMapping
    public ResponseEntity<Feu> createFeu(@RequestBody Feu feu) {
        return ResponseEntity.ok(feuRepository.save(feu));
    }

    // 📃 Liste de tous les feux
    @GetMapping
    public ResponseEntity<List<Feu>> getAllFeux() {
        return ResponseEntity.ok(feuRepository.findAll());
    }

    // 🔍 Détails d’un feu par ID
    @GetMapping("/{id}")
    public ResponseEntity<Feu> getFeuById(@PathVariable Long id) {
        return feuRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ✏️ Modifier un feu
    @PutMapping("/{id}")
    public ResponseEntity<Feu> updateFeu(@PathVariable Long id, @RequestBody Feu updatedFeu) {
        return feuRepository.findById(id)
            .map(existingFeu -> {
                // Update Incident fields
                existingFeu.setTitre(updatedFeu.getTitre());
                existingFeu.setDescription(updatedFeu.getDescription());
                existingFeu.setPrioriteDemande(updatedFeu.getPrioriteDemande());
                existingFeu.setType(updatedFeu.getType());
                existingFeu.setStatut(updatedFeu.getStatut());

                // Update Feu-specific fields
                existingFeu.setZone(updatedFeu.getZone());
                existingFeu.setCauseProbable(updatedFeu.getCauseProbable());
                existingFeu.setAlarmeDeclenchee(updatedFeu.getAlarmeDeclenchee());
                existingFeu.setInterventionPompiers(updatedFeu.getInterventionPompiers());
                existingFeu.setArretProduction(updatedFeu.getArretProduction());
                existingFeu.setNiveauDegats(updatedFeu.getNiveauDegats());

                return ResponseEntity.ok(feuRepository.save(existingFeu));
            })
            .orElse(ResponseEntity.notFound().build());
    }

   
}