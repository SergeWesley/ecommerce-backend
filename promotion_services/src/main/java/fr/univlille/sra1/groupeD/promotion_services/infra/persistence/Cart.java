package fr.univlille.sra1.groupeD.promotion_services.infra.persistence;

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

@Entity
@Table(name = "panier", schema = "promotions")
public class Cart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "utilisateur_id")
    private User user;

    @Column(name = "montant_avant_reduction")
    private BigDecimal amountBeforeDiscount;

    @Column(name = "montant_apres_reduction")
    private BigDecimal amountAfterDiscount;

    @OneToMany(mappedBy = "cart")
    @JsonManagedReference
    private Set<CartItem> items;

    // @OneToMany(mappedBy = "cart")
    // private Set<CartAdvancedOperation> advancedOperations;

    public Cart() {}

    public Cart(Long id, User user, BigDecimal amountBeforeDiscount, BigDecimal amountAfterDiscount, Set<CartItem> items) {
        this.id = id;
        this.user = user;
        this.amountBeforeDiscount = amountBeforeDiscount;
        this.amountAfterDiscount = amountAfterDiscount;
        this.items = items;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public BigDecimal getAmountBeforeDiscount() { return amountBeforeDiscount; }
    public void setAmountBeforeDiscount(BigDecimal amountBeforeDiscount) { this.amountBeforeDiscount = amountBeforeDiscount; }
    public BigDecimal getAmountAfterDiscount() { return amountAfterDiscount; }
    public void setAmountAfterDiscount(BigDecimal amountAfterDiscount) { this.amountAfterDiscount = amountAfterDiscount; }
    public Set<CartItem> getItems() { return items; }
    public void setItems(Set<CartItem> items) { this.items = items; }
    // public Set<CartAdvancedOperation> getAdvancedOperations() { return advancedOperations; }
    // public void setAdvancedOperations(Set<CartAdvancedOperation> advancedOperations) { this.advancedOperations = advancedOperations; }
}
