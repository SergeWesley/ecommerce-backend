package fr.univlille.sra1.groupeD.promotion_services.infra.persistence.entity;

import java.math.BigDecimal;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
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
@Table(name = "panier", schema = "promotions")
public class CartEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "utilisateur_id")
    private UserEntity user;

    @Column(name = "montant_avant_reduction")
    private BigDecimal amountBeforeDiscount;

    @Column(name = "montant_apres_reduction")
    private BigDecimal amountAfterDiscount;

    @ManyToOne
    @JoinColumn(name = "id_simple_promotion_cart")
    private SimplePromotionEntity simplePromotion;

    @OneToMany(mappedBy = "cartEntity")
    @JsonManagedReference
    private Set<CartItemEntity> items;

    // @OneToMany(mappedBy = "cart")
    // private Set<CartAdvancedOperation> advancedOperations;


}
