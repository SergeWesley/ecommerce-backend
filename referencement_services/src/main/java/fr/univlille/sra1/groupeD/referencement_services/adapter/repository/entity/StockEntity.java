package fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity;

import java.time.LocalDate;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(schema="referencement",name = "stock_entries")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class StockEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    @JsonIgnore
    private ProductEntity product;

//    @Column(name = "product_reference", nullable = false, length = 64)
//    private String productReference;
//
//    @Column(name = "product_name", nullable = false, length = 255)
//    private String productName;

    @Column(nullable=false)
    private int qty;

    private Date expirationDate;
    
    @Column(nullable = false, unique = true)
    private String lot;
    
	public Long getId() {
		return id;
	}
	
	public ProductEntity getProduct() {
		return this.product;
	}

	public int getQty() {
		return qty;
	}
	
	public void setQty(int qty) {
		this.qty = qty;
	}

	public Date getExpirationDate() {
		return expirationDate;
	}
	
	public void setExpirationDate(Date expirationDate) {
		this.expirationDate = expirationDate;
	}

	public String getLot() {
		return lot;
	}
	
	public void setProduct(ProductEntity productEntity) {
		this.product = productEntity;
	}

}
