package fr.univlille.sra1.groupeD.promotion_services.application.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Set;

@Getter
@Setter
public class CartResponseDto {

    private Long id;
    private Long userId;
    private BigDecimal amountBeforeDiscount;
    private BigDecimal amountAfterDiscount;
    private Set<String> items;


}

