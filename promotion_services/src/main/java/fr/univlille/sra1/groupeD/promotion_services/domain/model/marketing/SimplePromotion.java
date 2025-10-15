package fr.univlille.sra1.groupeD.promotion_services.domain.model.marketing;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SimplePromotion {

    private Long id;
    private Integer percentage;
    private BigDecimal discountPercentage;
    private BigDecimal discountValue;
    private Integer codeRemaining;
    private Long code;
    private LocalDate startDate;
    private LocalDate endDate;
}
