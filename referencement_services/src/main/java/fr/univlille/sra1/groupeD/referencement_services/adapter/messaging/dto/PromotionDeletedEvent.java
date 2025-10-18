package fr.univlille.sra1.groupeD.referencement_services.adapter.messaging.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PromotionDeletedEvent {
    
    private Long promotionId;
    
}
