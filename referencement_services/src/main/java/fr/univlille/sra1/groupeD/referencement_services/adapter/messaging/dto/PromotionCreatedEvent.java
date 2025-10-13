package fr.univlille.sra1.groupeD.referencement_services.adapter.messaging.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class PromotionCreatedEvent {
  public Long promotionId;           
  public Long produitId;             
  public LocalDate dateDebut;
  public LocalDate dateFin;
  public BigDecimal reductionPourcentage;   
  public BigDecimal reductionValeur;        
}
