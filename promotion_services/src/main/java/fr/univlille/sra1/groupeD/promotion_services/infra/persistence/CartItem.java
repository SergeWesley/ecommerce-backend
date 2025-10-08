package fr.univlille.sra1.groupeD.promotion_services.infra.persistence;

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

@Entity
@Table(name = "panier_item", schema = "promotions")
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "panier_id")
    @JsonBackReference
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

    public Long getId() {
        return id;
    }

    public Cart getCart() {
        return cart;
    }

    public void setCart(Cart cart) {
        this.cart = cart;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Integer getQuantite() {
        return quantite;
    }

    public void setQuantite(Integer quantite) {
        this.quantite = quantite;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public BigDecimal getAppliedDiscount() {
        return appliedDiscount;
    }

    public void setAppliedDiscount(BigDecimal appliedDiscount) {
        this.appliedDiscount = appliedDiscount;
    }
}
