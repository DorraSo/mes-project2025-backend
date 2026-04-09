package com.example.mes.repositories;



import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.mes.entities.OrdreDeProduction;

public interface OrdreDeProductionRepository extends JpaRepository<OrdreDeProduction, Long> {
	List<OrdreDeProduction> findByResponsable_Id(Long id);

}
