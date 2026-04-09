package com.example.mes.repositories;



import com.example.mes.entities.OrdreDeMaintenance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface OrdreDeMaintenanceRepository extends JpaRepository<OrdreDeMaintenance, Long> {

    @Query("SELECT o FROM OrdreDeMaintenance o JOIN o.techniciens t WHERE t.id = :technicienId")
    List<OrdreDeMaintenance> findByTechnicienId(@Param("technicienId") Long technicienId);
}
