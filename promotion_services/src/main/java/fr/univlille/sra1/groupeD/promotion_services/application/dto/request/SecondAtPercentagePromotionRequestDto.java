package fr.univlille.sra1.groupeD.promotion_services.application.dto.request;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SecondAtPercentagePromotionRequestDto {
    
    @NotNull(message = "La liste de références produits ne peut pas être null")
    @Size(min = 1, max = 1, message = "La promotion SecondAtPercentage ne peut contenir qu'une seule famille référence produit")
    private List<String> productRefs; 

    private BigDecimal percentageDiscount;
    
    private LocalDate startDate;
    private LocalDate endDate; 
    
}
