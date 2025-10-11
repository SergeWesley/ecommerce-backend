package fr.univlille.sra1.groupeD.promotion_services.infra.dto.request;

public class CartItemRequestDto {

    private Long productId;
    private Integer quantite;

    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public Integer getQuantite() { return quantite; }
    public void setQuantite(Integer quantite) { this.quantite = quantite; }   
}
