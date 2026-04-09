package com.example.mes.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.mes.entities.Machine;

import com.example.mes.repositories.MachineRepository;

import java.util.List;

@RestController
@RequestMapping("/api/machines")
public class MachineController {

	@Autowired
	private MachineRepository machineRepository;

	@GetMapping
	public List<Machine> getAllMachines() {
		return machineRepository.findAll();
	}

	@PostMapping
	public Machine createMachine(@RequestBody Machine machine) {
		return machineRepository.save(machine);
	}

	@GetMapping("/{id}")
	public Machine getMachineById(@PathVariable Long id) {
		return machineRepository.findById(id).orElse(null);
	}

	@PutMapping("/{id}")
	public Machine updateMachine(@PathVariable Long id, @RequestBody Machine updatedMachine) {
		return machineRepository.findById(id).map(machine -> {
			machine.setNom(updatedMachine.getNom());
			machine.setRole(updatedMachine.getRole());
			machine.setModele(updatedMachine.getModele());
			machine.setMarque(updatedMachine.getMarque());
			machine.setNumDeSerie(updatedMachine.getNumDeSerie());
			machine.setOrdre(updatedMachine.getOrdre());
			machine.setLigneDeProduction(updatedMachine.getLigneDeProduction());
			return machineRepository.save(machine);
		}).orElse(null);
	}

	@DeleteMapping("/{id}")
	public void deleteMachine(@PathVariable Long id) {
		machineRepository.deleteById(id);
	}

	@GetMapping("/by-ligne/{ligneId}")
	public ResponseEntity<?> getMachinesByLigne(@PathVariable Long ligneId) {
		try {
			List<Machine> machines = machineRepository.findByLigneDeProductionIdOrderByOrdreAsc(ligneId);
			if (machines.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body("Aucune machine trouvée pour la ligne de production ID: " + ligneId);
			}
			return ResponseEntity.ok(machines);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erreur serveur: " + e.getMessage());
		}
	}

}