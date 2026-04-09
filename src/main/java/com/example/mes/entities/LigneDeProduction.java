package com.example.mes.entities;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "ligne_de_production")
public class LigneDeProduction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;

    private String description;

    @Column(name = "date_mise_service")
    private LocalDate dateMiseService;
    
    @Enumerated(EnumType.STRING)
    private StatutLP statut;
}
