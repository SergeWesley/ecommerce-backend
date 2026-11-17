package fr.univlille.sra1.groupeD.promotion_services.application.dto.response;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PromotionDetailsResponse {

    private Long promotionId;
    private List<String> productRef;

    private List<ProductResponseDto> products;
    
}
