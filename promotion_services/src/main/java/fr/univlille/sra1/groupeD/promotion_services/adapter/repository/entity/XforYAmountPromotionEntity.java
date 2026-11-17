package fr.univlille.sra1.groupeD.promotion_services.adapter.repository.entity;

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
@Table(name = "x_for_y_amount_promotions", schema = "promotions")
public class XforYAmountPromotionEntity extends AdvancedPromotionEntity {

    private Integer x;
    private Integer y;
}
