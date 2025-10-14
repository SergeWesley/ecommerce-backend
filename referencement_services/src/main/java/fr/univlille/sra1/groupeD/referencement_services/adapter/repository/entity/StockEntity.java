package fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonBackReference;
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

    private LocalDate expirationDate;
    
    @Column(nullable = false, unique = true)
    private String lot;
    
	public Long getId() {
		return id;
	}
	
	public ProductEntity getProductEntity() {
		return this.product;
	}
	
//	public String getProductReference() {
//		return productReference;
//	}
//
//	public String getProductName() {
//		return productName;
//	}

	public int getQty() {
		return qty;
	}

	public LocalDate getExpirationDate() {
		return expirationDate;
	}

	public String getLot() {
		return lot;
	}
}
