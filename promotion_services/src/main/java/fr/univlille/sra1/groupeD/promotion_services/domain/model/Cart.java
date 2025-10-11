package fr.univlille.sra1.groupeD.promotion_services.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Set;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Cart {

    private Long id;
    private User user;
    private BigDecimal amountBeforeDiscount;
    private BigDecimal amountAfterDiscount;
    private Set<CartItem> items;
    // private Map<Product, OnProductMarketingOperation> products;

}
