package com.example.mes.entities;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Equipement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String type; // e.g., Matière première, additif, emballage
    private double quantiteDisponible;
    private String unite; // e.g., kg, L, pièces
    private String fournisseur;
    @ManyToMany(mappedBy = "equipements")
    private List<LigneDeProduction> lignesDeProduction;
}
