package fr.univlille.sra1.groupeD.promotion_services.infra.persistence.entity;

import java.math.BigDecimal;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonManagedReference;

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
@Table(name = "panier", schema = "promotions")
public class CartEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "utilisateur_id")
    private UserEntity user;

    @ManyToMany
    @JoinTable(
            name = "promotions_cart",
            schema = "promotions",
            joinColumns = @JoinColumn(name = "panier_id"),
            inverseJoinColumns = @JoinColumn(name = "simple_promotion_id")
    )
    private Set<SimplePromotionEntity> simplePromotion;

    @Column
    private Set<String> items;

    // @OneToMany(mappedBy = "cart")
    // private Set<CartAdvancedOperation> advancedOperations;


}
