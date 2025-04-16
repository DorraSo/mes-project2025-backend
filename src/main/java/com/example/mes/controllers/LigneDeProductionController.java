package com.example.mes.controllers;

import com.example.mes.entities.LigneDeProduction;
import com.example.mes.repositories.LigneDeProductionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lignes")
@RequiredArgsConstructor
public class LigneDeProductionController {

    private final LigneDeProductionRepository ligneRepo;

    @GetMapping
    public List<LigneDeProduction> getAll() {
        return ligneRepo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<LigneDeProduction> getById(@PathVariable Long id) {
        return ligneRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public LigneDeProduction create(@RequestBody LigneDeProduction ligne) {
        return ligneRepo.save(ligne);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LigneDeProduction> update(@PathVariable Long id, @RequestBody LigneDeProduction ligne) {
        return ligneRepo.findById(id).map(existing -> {
            ligne.setId(id);
            return ResponseEntity.ok(ligneRepo.save(ligne));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!ligneRepo.existsById(id)) return ResponseEntity.notFound().build();
        ligneRepo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
