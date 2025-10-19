package fr.univlille.sra1.groupeD.promotion_services.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class XPlusOneFreePromotion {

    private Long id;
    private List<String> productRefs; //sera toujours peuplé d'un seul element
    private Integer x;
    private LocalDate startDate;
    private LocalDate endDate;

}
