package fr.univlille.sra1.groupeD.promotion_services.domain.model.marketing;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SimplePromotion {

    private Long id;
    private Integer percentage;
    private Integer valueToReduce;
    private Integer codeRemaining;
    private Long code;
}
