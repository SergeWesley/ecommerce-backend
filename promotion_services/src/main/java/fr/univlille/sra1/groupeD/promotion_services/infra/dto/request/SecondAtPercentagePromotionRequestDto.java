package fr.univlille.sra1.groupeD.promotion_services.infra.dto.request;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class SecondAtPercentagePromotionRequestDto {
       
    private List<String> productRefs; 
    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal discountPercentage;
    private BigDecimal discountValue;   
    
}
