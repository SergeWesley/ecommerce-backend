package fr.univlille.sra1.groupeD.promotion_services.infra.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "promotions_cart", schema = "promotions")
public class SimplePromotionEntity extends PromotionEntity{

    @Column(name = "spc_code_remaining")
    private Integer codeRemaining;

    @Column(name = "spc_code")
    private Long code;

    @ManyToMany(mappedBy = "simplePromotions")
    private Set<CartEntity> carts;
}
