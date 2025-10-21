package fr.univlille.sra1.groupeD.promotion_services.application.service;

import java.util.List;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Product;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.Promotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.PromotionEventPublisherPort;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.external.ProductServicePort;

/**
 * Service de base pour la gestion des promotions.
 * Fournit des fonctionnalités communes pour les services de promotion spécifiques.
 */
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

    /**
     * Récupère la liste des produits associés à une promotion donnée.
     * @param promotionId identifiant de la promotion
     * @return liste des produits associés
     */
    public List<Product> getProductsForPromotion(Long promotionId) {
        return productService.getProductsByPromotionId(promotionId);
    }

    /**
     * Vérifie si une référence produit existe.
     * @param productRef référence du produit
     * @return true si la référence existe, false sinon
     */
    public boolean productRefExists(String productRef) {
        List<Product> productRefs = productService.getProductsByCriteria(null,null,productRef,false);
        return !productRefs.isEmpty();
    }

    /**
     * Publie un événement de création de promotion.
     * @param promotion la promotion créée
     */
    public void publishPromotionCreated(Promotion promotion) {
        promotionEventPublisher.publishPromotionCreated(promotion);
    }
}
    