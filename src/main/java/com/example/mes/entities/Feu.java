package com.example.mes.entities;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "feu_incidents")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Feu extends Incident {

    @Column(nullable = false)
    private String zone; // Zone précise de l'usine : ex. "Stockage A", "Atelier 3"

    @Column(nullable = false)
    private String causeProbable; // Ex : "Court-circuit", "Surchauffe machine", "Produit inflammable"

    private Boolean alarmeDeclenchee;

    private Boolean interventionPompiers;

    private Boolean arretProduction; // Est-ce que l'incendie a causé un arrêt de ligne

    private String niveauDegats; // "Mineur", "Modéré", "Sévère", "Perte totale"

    
}