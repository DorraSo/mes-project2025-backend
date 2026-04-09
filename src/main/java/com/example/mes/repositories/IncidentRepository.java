package com.example.mes.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.mes.entities.Incident;
import com.example.mes.entities.StatutRec;

@Repository
public interface IncidentRepository extends JpaRepository<Incident, Long> {
    List<Incident> findByStatut(StatutRec statut);
    List<Incident> findByStatutAndPrioriteDemande(StatutRec statut, Boolean prioriteDemande);
    List<Incident> findByOperateurId(Long operateurId);
    List<Incident> findByResponsableId(Long responsableId);

}
