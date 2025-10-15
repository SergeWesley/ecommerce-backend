package fr.univlille.sra1.groupeD.referencement_services.adapter.messaging.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class PromotionCreatedEvent {
  public Long promotionId;
  public List<String> productRef;
  public LocalDate startDate;
  public LocalDate endDate;
  public BigDecimal discountPercentage;
  public BigDecimal discountValue;
}
