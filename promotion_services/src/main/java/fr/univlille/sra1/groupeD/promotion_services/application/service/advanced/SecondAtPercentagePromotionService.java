package fr.univlille.sra1.groupeD.promotion_services.application.service.advanced;

import java.util.List;

import org.springframework.stereotype.Service;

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

        if (productRefs == null || productRefs.size() > 2) {
            throw new IllegalArgumentException("La liste des références de produits ne peut pas être vide ou contenir plus de 2 éléments");
        }

        for (String productRef : productRefs) {
            if (!productService.existsByReference(productRef)) {
                throw new ResourceNotFoundException("Le produit de référence " + productRef + " n'existe pas");
            }
        }

        SecondAtPercentagePromotion savedPromotion = secondAtPercentagePromotionRepository.save(promotion);
        // promotionEventPublisher.publishPromotionCreated(savedPromotion);
        return savedPromotion;
    }
}
