package fr.univlille.sra1.groupeD.promotion_services.domain.model;

import java.time.LocalDate;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
public class AdvancedPromotion {

    protected List<String> productRefs;//sera toujours peuplé d'un seul element
    protected LocalDate startDate;
    protected LocalDate endDate;
}
