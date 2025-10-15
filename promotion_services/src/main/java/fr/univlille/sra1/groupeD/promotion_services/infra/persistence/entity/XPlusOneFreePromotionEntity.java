package fr.univlille.sra1.groupeD.promotion_services.infra.persistence.entity;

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
@Table(name = "x_plus_one_free_promotions", schema = "promotions")
public class XPlusOneFreePromotionEntity extends AdvancedPromotionEntity {
    
    private Integer x;
}
