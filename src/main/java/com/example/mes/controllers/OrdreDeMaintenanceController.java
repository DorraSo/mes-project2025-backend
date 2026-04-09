package com.example.mes.controllers;



import com.example.mes.entities.OrdreDeMaintenance;
import com.example.mes.repositories.OrdreDeMaintenanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ordre-de-maintenance")
public class OrdreDeMaintenanceController {

    @Autowired
    private OrdreDeMaintenanceRepository repository;

    @GetMapping
    public List<OrdreDeMaintenance> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public OrdreDeMaintenance getById(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    @PostMapping
    public OrdreDeMaintenance create(@RequestBody OrdreDeMaintenance ordre) {
        return repository.save(ordre);
    }

    @PutMapping("/{id}")
    public OrdreDeMaintenance update(@PathVariable Long id, @RequestBody OrdreDeMaintenance updated) {
        return repository.findById(id).map(ordre -> {
            ordre.setPanne(updated.getPanne());
            
            ordre.setTechniciens(updated.getTechniciens());
            ordre.setDateDebutEstime(updated.getDateDebutEstime());
            ordre.setDateFinEstime(updated.getDateFinEstime());
            ordre.setDateDebut(updated.getDateDebut());
            ordre.setDateFin(updated.getDateFin());
            ordre.setStatut(updated.getStatut());
            
            ordre.setPriorite(updated.getPriorite());
            ordre.setCommentaire(updated.getCommentaire());
            return repository.save(ordre);
        }).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }

    // ✅ Get all orders assigned to a specific technicien
    @GetMapping("/technicien/{technicienId}")
    public List<OrdreDeMaintenance> getByTechnicien(@PathVariable Long technicienId) {
        return repository.findByTechnicienId(technicienId);
    }
}
