package fr.univlille.sra1.groupeD.promotion_services.domain.model.marketing;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SaleOnTheCartMarketingOperation extends MarketingOperation{

    private Integer percentage;
    private Integer value;
}
