package fr.univlille.sra1.groupeD.promotion_services.infra.dto.response;

import java.math.BigDecimal;

public class CartItemResponseDto {

    private Long productId;
    private Integer quantite;
    private BigDecimal unitPrice;
    private BigDecimal appliedDiscount;

    // getters & setters
    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public Integer getQuantite() { return quantite; }
    public void setQuantite(Integer quantite) { this.quantite = quantite; }

    public BigDecimal getUnitPrice() { return unitPrice; }
    public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; }

    public BigDecimal getAppliedDiscount() { return appliedDiscount; }
    public void setAppliedDiscount(BigDecimal appliedDiscount) { this.appliedDiscount = appliedDiscount; }
}
