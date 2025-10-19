package fr.univlille.sra1.groupeD.promotion_services.domain.model;

import java.time.LocalDate;
import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class AdvancedPromotion {

    protected Long id;
    protected List<String> productRefs; 
    protected LocalDate startDate;
    protected LocalDate endDate;

}
