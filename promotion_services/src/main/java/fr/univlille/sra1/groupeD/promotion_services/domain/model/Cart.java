package fr.univlille.sra1.groupeD.promotion_services.domain.model;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.marketing.OnProductMarketingOperation;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.marketing.SaleOnTheCartMarketingOperation;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Cart {
    private Map<Product, OnProductMarketingOperation> products;
    private SaleOnTheCartMarketingOperation promotionOnCart;
}
