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
@Table(name = "bundle_fixed_pirce_promotions", schema = "promotions")
public class BundleFixedPricePromotion extends AdvancedPromotionEntity {

    private Integer x;
    private BigDecimal fixePrice;
}
