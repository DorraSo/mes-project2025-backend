package com.example.mes.entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "taches")
public class Tache {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private LocalDate date;

    @Column(nullable = false)
    private String periode; // Ex: "9h-17h"
    
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
}