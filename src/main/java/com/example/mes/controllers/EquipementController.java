package com.example.mes.controllers;

import com.example.mes.entities.Equipement;
import com.example.mes.repositories.EquipementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/equipements")
@RequiredArgsConstructor
public class EquipementController {

    private final EquipementRepository equipementRepo;

    @GetMapping
    public List<Equipement> getAll() {
        return equipementRepo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Equipement> getById(@PathVariable Long id) {
        return equipementRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Equipement create(@RequestBody Equipement equipement) {
        return equipementRepo.save(equipement);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Equipement> update(@PathVariable Long id, @RequestBody Equipement equipement) {
        return equipementRepo.findById(id).map(existing -> {
            equipement.setId(id);
            return ResponseEntity.ok(equipementRepo.save(equipement));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!equipementRepo.existsById(id)) return ResponseEntity.notFound().build();
        equipementRepo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
