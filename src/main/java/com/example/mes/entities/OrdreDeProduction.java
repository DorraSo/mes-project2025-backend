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
@Table(name = "ordre_de_production")
public class OrdreDeProduction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;

    @ManyToOne
    @JoinColumn(name = "ligne_de_production_id")
    private LigneDeProduction ligneDeProduction;

    @ManyToOne
    @JoinColumn(name = "produit_id")
    private Produit produit;

    @ManyToOne
    @JoinColumn(name = "id_responsable")
    private User responsable;

    @Column(name = "quantite_relle")
    private Integer quantiteRelle;

    private Integer quantite;

    @Column(name = "date_debut_estime")
    private LocalDateTime dateDebutEstime;

    @Column(name = "date_debut")
    private LocalDateTime dateDebut;

    @Column(name = "date_fin_estime")
    private LocalDateTime dateFinEstime;

    @Column(name = "date_fin")
    private LocalDateTime dateFin;

    @Enumerated(EnumType.STRING)
    private StatutOP statut;
    
    @Enumerated(EnumType.STRING)
    private Priorite priorite;
    
    @Column(name = "date_livraison-expectée",  updatable = false)
    private LocalDateTime dateLivraisonExpectee;
    
    @Column(name = "date_creation",  updatable = false)
    private LocalDateTime dateCreation;
    
    @PrePersist
    protected void onCreate() {
        this.dateCreation = LocalDateTime.now();
    }
}
