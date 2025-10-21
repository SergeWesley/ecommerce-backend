package fr.univlille.sra1.groupeD.promotion_services.application.service;

import java.util.List;

import org.springframework.stereotype.Service;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Product;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.SecondAtPercentagePromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.XPlusOneFreePromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.PromotionEventPublisherPort;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.SecondAtPercentagePromotionRepository;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.external.ProductServicePort;

@Service
/**
 * Service pour la gestion des promotions "2ème à pourcentage".
 * Permet de créer et de retrouver ce type de promotion.
 */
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

    /**
     * Crée une promotion "2ème à pourcentage" et associe les produits concernés.
     * @param promotion promotion à créer
     * @return promotion créée
     */
    public SecondAtPercentagePromotion createSecondAtPercentagePromotion(SecondAtPercentagePromotion promotion) {
        List<String> productRefs = promotion.getProductRefs();

        List<Product> products = productService.getProductsByCriteria(null, null, productRefs.get(0), false);
        promotion.setProductRefs(
            products.stream()
            .map(Product::getReference)
            .toList()
        );

        SecondAtPercentagePromotion savedPromotion = secondAtPercentagePromotionRepository.save(promotion);
        promotionEventPublisher.publishPromotionCreated(savedPromotion);
        return savedPromotion;
    }

    public SecondAtPercentagePromotion findByProductRefActive(String productRef) {
        return secondAtPercentagePromotionRepository.findByProductRefActive(productRef).orElse(null);
    }

    public List<SecondAtPercentagePromotion> getAllActiveSecondAtPercentagePromotions() {
        return secondAtPercentagePromotionRepository.findAllActive();
    }

    public SecondAtPercentagePromotion findById(Long id) {
        return secondAtPercentagePromotionRepository.findById(id).orElse(null);
    }
}
