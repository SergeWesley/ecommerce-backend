package fr.univlille.sra1.groupeD.promotion_services.domain.model;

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
public class AdvancedPromotion {

    private List<String> productsRef;//sera toujours peuplé d'un seul element
    private LocalDate startDate;
    private LocalDate endDate;
}
