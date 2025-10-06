package fr.univlille.sra1.groupeD.promotion_services.domain.model.marketing;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BatchMarketingOperation  extends OnProductMarketingOperation{

    private Integer numberOfProductNeeded;
    private Float price;
}
