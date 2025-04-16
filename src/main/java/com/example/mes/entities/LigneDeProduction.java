package com.example.mes.entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LigneDeProduction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;

    private String description;
    
    @Enumerated(EnumType.STRING)
    private EtatLP etat;


    private LocalDate dateMiseEnService;

    private int capacite;

    private String emplacement;

    @ManyToOne
    private User responsable;

    @ManyToOne
    private Produit produit;

    @ManyToMany
    private List<Equipement> equipements;
}
