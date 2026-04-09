package com.example.mes.controllers;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.mes.entities.OrdreDeProduction;
import com.example.mes.repositories.OrdreDeProductionRepository;

import java.util.List;

@RestController
@RequestMapping("/ordre-de-production")
public class OrdreDeProductionController {

    @Autowired
    private OrdreDeProductionRepository ordreDeProductionRepository;

    @GetMapping
    public List<OrdreDeProduction> getAllOrdres() {
        return ordreDeProductionRepository.findAll();
    }

    @GetMapping("/{id}")
    public OrdreDeProduction getOrdreById(@PathVariable Long id) {
        return ordreDeProductionRepository.findById(id).orElse(null);
    }

    @PostMapping
    public OrdreDeProduction createOrdre(@RequestBody OrdreDeProduction ordreInput) {
        OrdreDeProduction ordre = OrdreDeProduction.builder()
            .nom(ordreInput.getNom())
            .produit(ordreInput.getProduit())
            .responsable(ordreInput.getResponsable())
            .quantite(ordreInput.getQuantite())
            .priorite(ordreInput.getPriorite())
            .dateLivraisonExpectee(ordreInput.getDateLivraisonExpectee())
            .statut(ordreInput.getStatut())
            .build();

        return ordreDeProductionRepository.save(ordre);
    }
    @PutMapping("/{id}")
    public OrdreDeProduction updateOrdre(@PathVariable Long id, @RequestBody OrdreDeProduction updatedOrdre) {
        return ordreDeProductionRepository.findById(id).map(ordre -> {
            ordre.setNom(updatedOrdre.getNom());
            ordre.setLigneDeProduction(updatedOrdre.getLigneDeProduction());
            ordre.setProduit(updatedOrdre.getProduit());
            ordre.setResponsable(updatedOrdre.getResponsable());
            ordre.setQuantiteRelle(updatedOrdre.getQuantiteRelle());
            ordre.setQuantite(updatedOrdre.getQuantite());
            ordre.setDateDebutEstime(updatedOrdre.getDateDebutEstime());
            ordre.setDateDebut(updatedOrdre.getDateDebut());
            ordre.setDateFinEstime(updatedOrdre.getDateFinEstime());
            ordre.setDateFin(updatedOrdre.getDateFin());
            ordre.setStatut(updatedOrdre.getStatut());
            return ordreDeProductionRepository.save(ordre);
        }).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void deleteOrdre(@PathVariable Long id) {
        ordreDeProductionRepository.deleteById(id);
    }
    
    @GetMapping("/by-responsable/{id}")
    public List<OrdreDeProduction> getOrdresByResponsableId(@PathVariable Long id) {
        return ordreDeProductionRepository.findByResponsable_Id(id);
    }

}
