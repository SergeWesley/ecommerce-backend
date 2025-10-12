package fr.univlille.sra1.groupeD.promotion_services.domain.model;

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
public class ProductPromotion {
        
    private Long id;

    private Long produitId; 

    private LocalDate dateDebut;
    private LocalDate dateFin;
    private BigDecimal reductionPourcentage;
    private BigDecimal reductionValeur;   
    
    private boolean isActive() {
        LocalDate now = LocalDate.now();
        return (dateDebut != null && dateFin != null)
            && (now.isEqual(dateDebut) || now.isAfter(dateDebut))
            && (now.isBefore(dateFin) || now.isEqual(dateFin));
    }
}
