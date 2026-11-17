package fr.univlille.sra1.groupeD.promotion_services.application.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CartItemRequestDto {

    private String productId;
    private Integer quantite;


}
