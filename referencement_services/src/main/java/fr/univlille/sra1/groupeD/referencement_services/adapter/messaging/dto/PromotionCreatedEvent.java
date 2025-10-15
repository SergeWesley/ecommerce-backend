package fr.univlille.sra1.groupeD.referencement_services.adapter.messaging.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PromotionCreatedEvent {
  private Long promotionId;           
  private List<String> productRefs;             
  private LocalDate startDate;
  private LocalDate endDate;
  private BigDecimal discountPercentage;   
  private BigDecimal discountValue;        
}
