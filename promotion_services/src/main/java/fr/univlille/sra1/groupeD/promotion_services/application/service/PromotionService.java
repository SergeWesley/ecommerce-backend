package fr.univlille.sra1.groupeD.promotion_services.application.service;

import java.util.List;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Product;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.Promotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.PromotionEventPublisherPort;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.external.ProductServicePort;
import fr.univlille.sra1.groupeD.promotion_services.infra.client.ProductServiceClient;

public class PromotionService {

    private final ProductServicePort productService;

    private final PromotionEventPublisherPort promotionEventPublisher;


    public PromotionService(
        ProductServicePort productServiceClient,
        PromotionEventPublisherPort promotionEventPublisher
    ) 
    {
        this.productService = productServiceClient;
        this.promotionEventPublisher = promotionEventPublisher;
    }

    public List<Product> getProductsForPromotion(Long promotionId) {
        return productService.getProductsByPromotionId(promotionId);
    }

    public boolean productRefExists(String productRef) {
        List<Product> productRefs = productService.getProductsByCriteria(null,null,productRef,false);
        return !productRefs.isEmpty();
    }

    public void publishPromotionCreated(Promotion promotion) {
        promotionEventPublisher.publishPromotionCreated(promotion);
    }

}
    