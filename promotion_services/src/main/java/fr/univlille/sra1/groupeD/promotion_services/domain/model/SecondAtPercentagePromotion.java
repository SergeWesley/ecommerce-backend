package fr.univlille.sra1.groupeD.promotion_services.domain.model;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
public class SecondAtPercentagePromotion extends Promotion {

    private BigDecimal percentageDiscount;
}
    