package com.example.mes.repositories;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.mes.entities.Machine;

public interface MachineRepository extends JpaRepository<Machine, Long> {
}