package com.example.mes.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.mes.entities.Panne;

public interface PanneRepository  extends JpaRepository<Panne, Long> {

	
}
