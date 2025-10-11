package fr.univlille.sra1.groupeD.promotion_services.domain.model;

import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CartItem {

    private Long id;
    private Long productId;
    private Integer quantite;
    private BigDecimal unitPrice;
    private BigDecimal appliedDiscount;

}
