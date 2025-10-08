package fr.univlille.sra1.groupeD.promotion_services.domain.model;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.marketing.OnProductMarketingOperation;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.marketing.SaleOnTheCartMarketingOperation;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.User;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Cart {

    private Long id;
    private User user;
    private BigDecimal amountBeforeDiscount;
    private BigDecimal amountAfterDiscount;
    private Map<Product, OnProductMarketingOperation> products;

}
