package com.example.mes.entities;



import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrdreDeMaintenance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Panne panne;

    

    @ManyToMany
    private List<User> techniciens;

    private LocalDateTime dateDebutEstime;
    private LocalDateTime dateFinEstime;
    private LocalDateTime dateDebut;
    private LocalDateTime dateFin;

    private String statut;
    private LocalDateTime dateCreation;
    private String priorite;
    private String commentaire;
    
    @PrePersist
    protected void onCreate() {
        this.dateCreation = LocalDateTime.now();
    }
}
