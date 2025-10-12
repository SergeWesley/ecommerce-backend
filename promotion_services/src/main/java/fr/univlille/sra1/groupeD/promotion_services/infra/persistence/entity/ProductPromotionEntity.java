package fr.univlille.sra1.groupeD.promotion_services.infra.persistence.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "promotions_produit", schema = "promotions")
public class ProductPromotionEntity extends PromotionEntity {

    private Long productId;  // Référence par ID uniquement
}
