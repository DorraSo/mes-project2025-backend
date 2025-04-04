package com.example.mes.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.mes.entities.Reclamation;
import com.example.mes.entities.StatutRec;

@Repository
public interface ReclamationRepository extends JpaRepository<Reclamation, Long> {
    List<Reclamation> findByStatut(StatutRec statut);
    List<Reclamation> findByStatutAndPrioriteDemande(StatutRec statut, Boolean prioriteDemande);
}
