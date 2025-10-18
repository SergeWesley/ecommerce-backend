package fr.univlille.sra1.groupeD.promotion_services.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public  abstract class Promotion {

    protected Long id;
    protected List<String> productRefs; 
    protected LocalDate startDate;
    protected LocalDate endDate;
    protected BigDecimal discountPercentage;
    protected BigDecimal discountValue;
    protected List<Product> products;

    protected boolean isActive() {
        LocalDate now = LocalDate.now();
        return (startDate != null && endDate != null)
            && (now.isEqual(startDate) || now.isAfter(startDate))
            && (now.isBefore(endDate) || now.isEqual(endDate));
    }
}
