package fr.univlille.sra1.groupeD.promotion_services.infra.dto.request;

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
public class ProductPromotionRequestDto {
      
    private Long referenceProduit;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private BigDecimal reductionPourcentage;
    private BigDecimal reductionValeur;
    
}
