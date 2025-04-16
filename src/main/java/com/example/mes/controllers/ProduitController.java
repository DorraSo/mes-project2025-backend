package com.example.mes.controllers;

import com.example.mes.entities.Produit;
import com.example.mes.repositories.ProduitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produits")
@RequiredArgsConstructor
public class ProduitController {

    private final ProduitRepository produitRepo;

    @GetMapping
    public List<Produit> getAll() {
        return produitRepo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produit> getById(@PathVariable Long id) {
        return produitRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Produit create(@RequestBody Produit produit) {
        return produitRepo.save(produit);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Produit> update(@PathVariable Long id, @RequestBody Produit produit) {
        return produitRepo.findById(id).map(existing -> {
            produit.setId(id);
            return ResponseEntity.ok(produitRepo.save(produit));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!produitRepo.existsById(id)) return ResponseEntity.notFound().build();
        produitRepo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

