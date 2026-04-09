package com.example.mes.repositories;


import com.example.mes.entities.Tache;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TacheRepository extends JpaRepository<Tache, Long> {
	List<Tache> findByOperateurId(Long operateurId);
}
