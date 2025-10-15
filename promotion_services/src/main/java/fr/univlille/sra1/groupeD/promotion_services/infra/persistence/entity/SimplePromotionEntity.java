package fr.univlille.sra1.groupeD.promotion_services.infra.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "simple_promotion_cart", schema = "promotions")
public class SimplePromotionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "spc_percentage")
    private Integer percentage;

    @Column(name = "spc_value_to_reduce")
    private Integer valueToReduce;

    @Column(name = "spc_code_remaining")
    private Integer codeRemaining;

    @Column(name = "spc_code")
    private Long code;
}
