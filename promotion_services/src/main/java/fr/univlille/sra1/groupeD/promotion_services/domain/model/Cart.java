package fr.univlille.sra1.groupeD.promotion_services.domain.model;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.marketing.SimplePromotion;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Cart {

    private Long id;
    private User user;
    private BigDecimal amountBeforeDiscount;
    private BigDecimal amountAfterDiscount;
    private List<String> items = new ArrayList<>();
    private List<SimplePromotion> simplePromotions = new ArrayList<>();

}
