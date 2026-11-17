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
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "bulk_promotions", schema = "promotions")
public class BulkPromotionEntity extends PromotionEntity {
    
    @ElementCollection
    private List<String> categories; 

    @ElementCollection
    private List<String> brands;  

    @ElementCollection
    private List<String> productRefs; 

    private boolean nearExpiration;
}
