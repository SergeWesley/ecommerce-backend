package fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(schema = "referencement", name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "promotion_id")
    private Long promotionId;

    @Column(nullable = false, unique = true, length = 64)
    private String reference;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private float price;

    @Column(name = "previous_price")
    private Float previousPrice;

    @Column(name = "base_price")
    private Float basePrice;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ProductType type;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            schema = "referencement",
            name = "product_categories",
            joinColumns = @JoinColumn(name = "product_id"),
            inverseJoinColumns = @JoinColumn(name = "category_id")
    )
    @Builder.Default
    private Set<CategoryEntity> categories = new HashSet<>();

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<StockEntity> stock;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(
            schema = "referencement",
            name = "product_brands",
            joinColumns = @JoinColumn(name = "product_id")
    )
    @Column(name = "brands")
    private List<String> brands;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(Float newPrice) {
        this.price = newPrice;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public float getCurrentPrice() {
        return this.getPrice();
    }

    public void setCurrentPrice(float currentPrice) {
        this.setPrice(currentPrice);
    }

    public Float getPreviousPrice() {
        return previousPrice;
    }

    public void setPreviousPrice(Float previousPrice) {
        this.previousPrice = previousPrice;
    }

    public ProductType getType() {
        return type;
    }

    public void setType(ProductType type) {
        this.type = type;
    }

    public Set<CategoryEntity> getCategories() {
        return categories;
    }

    public void setCategories(Set<CategoryEntity> categories) {
        this.categories = categories;
    }

    public List<StockEntity> getStock() {
        return this.stock;
    }

    public void setStock(List<StockEntity> stock) {
        this.stock = stock;
    }

    /**
     * @return Long return the promotionId
     */
    public Long getPromotionId() {
        return promotionId;
    }

    /**
     * @param promotionId the promotionId to set
     */
    public void setPromotionId(Long promotionId) {
        this.promotionId = promotionId;
    }

    /**
     * @return List<String> return the brands
     */
    public List<String> getBrands() {
        return brands;
    }

    /**
     * @param brands the brands to set
     */
    public void setBrands(List<String> brands) {
        this.brands = brands;
    }

    /**
     * @return Float return the basePrice
     */
    public Float getBasePrice() {
        return basePrice;
    }

    /**
     * @param basePrice the basePrice to set
     */
    public void setBasePrice(Float basePrice) {
        this.basePrice = basePrice;
    }

}
