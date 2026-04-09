package com.example.mes.entities;



import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "panne_incidents")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Panne extends Incident {
	
	
	
    @ManyToOne
    @JoinColumn(name = "ligne_production_id")
    private LigneDeProduction ligneProduction;

    @ManyToOne
    @JoinColumn(name = "machine_id")
    private Machine machine;

    

}
