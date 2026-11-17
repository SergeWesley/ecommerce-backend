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
@Table(name = "x_plus_one_free_promotions", schema = "promotions")
public class XPlusOneFreePromotionEntity extends AdvancedPromotionEntity {
    //la ref correspond a un début de ref par exemple on veut une promo sur un yaourt on aura PROD-YN
    private Integer x;
}
