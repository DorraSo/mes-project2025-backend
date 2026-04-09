package com.example.mes.entities;


import java.util.List;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "accident_incidents")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Accident extends Incident {

    private String lieu; // Ex: "Atelier 3", "Zone chargement", etc.

    private String nature; // Ex: "Chute", "Brûlure", "Coupure", etc.

    private Boolean interventionMedicale; // Est-ce qu'une intervention médicale a eu lieu ?

    private Boolean evacuationUrgence; // Est-ce qu'il y a eu une évacuation d'urgence ?

    private Integer nbVictimes; // Nouveau champ


    private String gravite; // Légère, Moyenne, Grave

}