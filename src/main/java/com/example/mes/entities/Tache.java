package com.example.mes.entities;



import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "tache")
public class Tache {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "id_operateur")
    private User operateur;

    @ManyToOne
    @JoinColumn(name = "machine_id")
    private Machine machine;

    @ManyToOne
    @JoinColumn(name = "ordre_de_production_id")
    private OrdreDeProduction ordreDeProduction;

    @Column(name = "date_debut_estime")
    private LocalDateTime dateDebutEstime;

    @Column(name = "date_debut")
    private LocalDateTime dateDebut;

    @Column(name = "date_fin_estime")
    private LocalDateTime dateFinEstime;

    @Column(name = "date_fin")
    private LocalDateTime dateFin;

    private String statut;
}
