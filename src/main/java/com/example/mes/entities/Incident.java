package com.example.mes.entities;

import java.sql.Date;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "incidents")
public class Incident {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String titre;

    @Column(nullable = false)
    private String description;

    @Column(nullable = false)
    private Boolean prioriteDemande; // Priority of the request (True or False)

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TypeRec type; 

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutRec statut;

    @Column(name = "date_creation",  updatable = false)
    private LocalDateTime dateCreation;

    
    @ManyToOne
    @JoinColumn(name = "id_operateur")
    private User operateur;
    
    @ManyToOne
    @JoinColumn(name = "id_responsable")
    private User responsable;

    @PrePersist
    protected void onCreate() {
        this.dateCreation = LocalDateTime.now();
    }
}
