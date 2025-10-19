package fr.univlille.sra1.groupeD.promotion_services.application.service.advanced;

import java.util.List;

import org.springframework.stereotype.Service;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Product;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.SecondAtPercentagePromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.PromotionEventPublisherPort;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.SecondAtPercentagePromotionRepository;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.external.ProductServicePort;
import fr.univlille.sra1.groupeD.promotion_services.exception.ResourceNotFoundException;

@Service
public class SecondAtPercentagePromotionService {

    private final ProductServicePort productService;
    private final SecondAtPercentagePromotionRepository secondAtPercentagePromotionRepository;
    private final PromotionEventPublisherPort promotionEventPublisher;

    public SecondAtPercentagePromotionService(
        ProductServicePort productService,
        SecondAtPercentagePromotionRepository secondAtPercentagePromotionRepository,
        PromotionEventPublisherPort promotionEventPublisher 
    ) {
        this.productService = productService;
        this.secondAtPercentagePromotionRepository = secondAtPercentagePromotionRepository;
        this.promotionEventPublisher = promotionEventPublisher;
    }

    public SecondAtPercentagePromotion addSecondAtPercentagePromotion(SecondAtPercentagePromotion promotion) {
        List<String> productRefs = promotion.getProductRefs();
        
        if (productRefs == null || productRefs.isEmpty() || productRefs.size() > 1) {
            throw new IllegalArgumentException("La liste des références de produits ne peut pas être vide ou contenir plusieurs éléments");
        }
        
        String productRef = productRefs.get(0);

        List<Product> products = productService.getProductsByCriteria(null, null, productRef, false);
        promotion.setProductRefs(
            products.stream()
                .map(Product::getReference)
                .toList()
        );

        SecondAtPercentagePromotion savedPromotion = secondAtPercentagePromotionRepository.save(promotion);
        // promotionEventPublisher.publishPromotionCreated(savedPromotion);
        return savedPromotion;
    }

    public List<SecondAtPercentagePromotion> getAllActiveSecondAtPercentagePromotions() {
        return secondAtPercentagePromotionRepository.findAllActive();
    }
}
