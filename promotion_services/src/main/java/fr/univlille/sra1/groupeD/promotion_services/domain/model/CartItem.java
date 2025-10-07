package fr.univlille.sra1.groupeD.promotion_services.domain.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "panier_item", schema = "promotions")
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "panier_id")
    private Cart cart;

    @Column(name = "produit_id")
    private Long productId;

    private Integer quantite;

    @Column(name = "prix_unitaire")
    private BigDecimal unitPrice;

    @Column(name = "reduction_appliquee")
    private BigDecimal appliedDiscount;

    public CartItem() {}

    public CartItem(Long id, Cart cart, Long productId, Integer quantite, BigDecimal unitPrice, BigDecimal appliedDiscount) {
        this.id = id;
        this.cart = cart;
        this.productId = productId;
        this.quantite = quantite;
        this.unitPrice = unitPrice;
        this.appliedDiscount = appliedDiscount;
    }
}
