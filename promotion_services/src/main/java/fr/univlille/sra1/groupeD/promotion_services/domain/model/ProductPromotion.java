package fr.univlille.sra1.groupeD.promotion_services.domain.model;


import java.time.LocalDate;

import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@NoArgsConstructor
@SuperBuilder
public class ProductPromotion extends Promotion {
    
    public boolean isActive() {
        LocalDate now = LocalDate.now();
        return (startDate != null && endDate != null)
            && (now.isEqual(startDate) || now.isAfter(startDate))
            && (now.isBefore(endDate) || now.isEqual(endDate));
    }
}
