package fr.univlille.sra1.groupeD.promotion_services.application.service;

import java.util.List;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Product;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.external.ProductServicePort;

public class PromotionService {

    private final ProductServicePort productService;

    public PromotionService(
        ProductServicePort productServiceClient
    ) 
    {
        this.productService = productServiceClient;
    }

    public List<Product> getProductsForPromotion(Long promotionId) {
        return productService.getProductsByPromotionId(promotionId);
    }
}
    