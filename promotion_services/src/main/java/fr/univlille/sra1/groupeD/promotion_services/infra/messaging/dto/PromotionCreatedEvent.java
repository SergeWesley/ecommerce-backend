package fr.univlille.sra1.groupeD.promotion_services.infra.messaging.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PromotionCreatedEvent {

    private Long promotionId;  
    private Long produitId; 
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private BigDecimal reductionPourcentage;
    private BigDecimal reductionValeur; 
    
}
