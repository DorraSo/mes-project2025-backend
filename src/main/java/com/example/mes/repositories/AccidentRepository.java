package com.example.mes.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.mes.entities.Accident;

@Repository
public interface AccidentRepository extends JpaRepository<Accident, Long> {
}