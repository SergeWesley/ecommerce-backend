package fr.univlille.sra1.groupeD.promotion_services.adapter.repository.entity;

import java.util.List;

import jakarta.persistence.ElementCollection;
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
@Table(name = "product_promotions", schema = "promotions")
public class ProductPromotionEntity extends PromotionEntity {

    @ElementCollection
    private List<String> productRefs;  // Référence par ID uniquement
}
