package fr.univlille.sra1.groupeD.promotion_services.domain.model;

import java.time.LocalDate;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class AdvancedPromotion {

    protected Long id;
    protected List<String> productRefs; 
    protected LocalDate startDate;
    protected LocalDate endDate;

}
