package com.example.mes.entities;



import java.sql.Date;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "machine")
public class Machine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;

    private String role;

    private String modele;

    private String marque;

    @Column(name = "num_de_serie")
    private String numDeSerie;

    private int ordre;

    @ManyToOne
    @JoinColumn(name = "ligne_de_production_id")
    private LigneDeProduction ligneDeProduction;
}
