package com.example.mes.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.mes.entities.Accident;
import com.example.mes.repositories.AccidentRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/accidents")
@RequiredArgsConstructor
public class AccidentController {

    private final AccidentRepository accidentRepository;

    @PostMapping
    public ResponseEntity<Accident> createAccident(@RequestBody Accident accident) {
        return ResponseEntity.ok(accidentRepository.save(accident));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Accident> updateAccident(@PathVariable Long id, @RequestBody Accident updatedAccident) {
        return accidentRepository.findById(id)
            .map(existingAccident -> {
                // Update Incident fields
                existingAccident.setTitre(updatedAccident.getTitre());
                existingAccident.setDescription(updatedAccident.getDescription());
                existingAccident.setPrioriteDemande(updatedAccident.getPrioriteDemande());
                existingAccident.setType(updatedAccident.getType());
                existingAccident.setStatut(updatedAccident.getStatut());

                // Update Accident-specific fields
                existingAccident.setLieu(updatedAccident.getLieu());
                existingAccident.setNature(updatedAccident.getNature());
                existingAccident.setInterventionMedicale(updatedAccident.getInterventionMedicale());
                existingAccident.setEvacuationUrgence(updatedAccident.getEvacuationUrgence());
                existingAccident.setNbVictimes(updatedAccident.getNbVictimes());
                existingAccident.setGravite(updatedAccident.getGravite());

                return ResponseEntity.ok(accidentRepository.save(existingAccident));
            })
            .orElse(ResponseEntity.notFound().build());
    }
}

