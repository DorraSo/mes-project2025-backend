package com.example.mes.controllers;

import org.springframework.beans.factory.annotation.Autowired;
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
            machine.setName(updatedMachine.getName());
            machine.setType(updatedMachine.getType());
            machine.setModel(updatedMachine.getModel());
            machine.setBrand(updatedMachine.getBrand());
            machine.setSerialNumber(updatedMachine.getSerialNumber());
            return machineRepository.save(machine);
        }).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void deleteMachine(@PathVariable Long id) {
        machineRepository.deleteById(id);
    }
}