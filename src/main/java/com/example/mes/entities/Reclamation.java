package com.example.mes.entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "reclamations")
public class Reclamation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String description;

    @Column(nullable = false)
    private Boolean prioriteDemande; // Priority of the request (True or False)

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TypeRec type; // Type of the reclamation (Technical, Administrative, etc.)

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutRec statut;

    @Column(name = "date_creation",  updatable = false)
    private LocalDateTime dateCreation;

    @Column(name = "date_fin")
    private LocalDateTime dateFin;

    @PrePersist
    protected void onCreate() {
        this.dateCreation = LocalDateTime.now();
    }
}
