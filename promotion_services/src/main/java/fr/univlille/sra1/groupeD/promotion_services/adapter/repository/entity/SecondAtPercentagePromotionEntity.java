package fr.univlille.sra1.groupeD.promotion_services.adapter.repository.entity;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "second_at_percentage_promotions", schema = "promotions")
public class SecondAtPercentagePromotionEntity extends AdvancedPromotionEntity {

    private BigDecimal percentageDiscount;
}
