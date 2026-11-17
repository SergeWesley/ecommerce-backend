package fr.univlille.sra1.groupeD.promotion_services.adapter.messaging.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PromotionDeletedEvent {
       
    private Long promotionId;  

}
