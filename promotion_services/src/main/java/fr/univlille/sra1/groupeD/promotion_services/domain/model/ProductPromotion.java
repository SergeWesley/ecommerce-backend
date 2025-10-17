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
public class ProductPromotion {
        
    private Long id;
    private List<String> productRefs; 
    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal discountPercentage;
    private BigDecimal discountValue;
    private List<Product> products;
    
    public boolean isActive() {
        LocalDate now = LocalDate.now();
        return (startDate != null && endDate != null)
            && (now.isEqual(startDate) || now.isAfter(startDate))
            && (now.isBefore(endDate) || now.isEqual(endDate));
    }
}
