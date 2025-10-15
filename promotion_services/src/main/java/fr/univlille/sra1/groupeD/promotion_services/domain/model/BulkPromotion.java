package fr.univlille.sra1.groupeD.promotion_services.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BulkPromotion {
    
    private Long id;
    private List<Long> productIds;
    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal discountPercentage;
    private BigDecimal discountValue;

    private List<String> categories; 
    private List<String> brands;  
    private boolean nearExpiration;
 
}
