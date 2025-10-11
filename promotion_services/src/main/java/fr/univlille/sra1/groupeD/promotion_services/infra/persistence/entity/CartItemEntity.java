package fr.univlille.sra1.groupeD.promotion_services.infra.persistence.entity;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
@Table(name = "panier_item", schema = "promotions")
public class CartItemEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "panier_id")
    @JsonBackReference
    private CartEntity cartEntity;

    @Column(name = "produit_id")
    private Long productId;

    private Integer quantite;

    @Column(name = "prix_unitaire")
    private BigDecimal unitPrice;

    @Column(name = "reduction_appliquee")
    private BigDecimal appliedDiscount;


}
