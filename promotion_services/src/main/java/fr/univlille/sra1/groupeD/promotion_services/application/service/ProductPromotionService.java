package fr.univlille.sra1.groupeD.promotion_services.application.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Product;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.ProductPromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.ProductPromotionRepository;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.PromotionEventPublisherPort;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.external.ProductServicePort;
import fr.univlille.sra1.groupeD.promotion_services.exception.ResourceNotFoundException;

@Service
/**
 * Service pour la gestion des promotions produit (ProductPromotion).
 * Permet de créer, récupérer et manipuler les promotions produit.
 */
public class ProductPromotionService extends PromotionService {

    private final ProductPromotionRepository productPromtotionRepository;

    private final ProductServicePort productService;

    private final PromotionEventPublisherPort promotionEventPublisher;

    public ProductPromotionService(
        ProductPromotionRepository productPromtotionRepository,
        ProductServicePort productServiceClient,
        PromotionEventPublisherPort promotionEventPublisher
    ) {
        super(productServiceClient, promotionEventPublisher);
        this.productPromtotionRepository = productPromtotionRepository;
        this.productService = productServiceClient;
        this.promotionEventPublisher = promotionEventPublisher;
    }

    /**
     * Récupère toutes les promotions produit actives.
     * @return liste des promotions produit actives
     */
    public List<ProductPromotion> getAllActiveProductPromotions() {
        return productPromtotionRepository.findAllActive();
    }

    /**
     * Crée une promotion produit et vérifie l'existence des références produits.
     * @param productPromotion promotion à créer
     * @return promotion créée
     */
    public ProductPromotion createProductPromotion(ProductPromotion productPromotion) {
        List<String> productRefs = productPromotion.getProductRefs();

        for (String productRef : productRefs) {
            if (!productService.existsByReference(productRef)) {
                throw new ResourceNotFoundException("Le produit de référence " + productRef + " n'existe pas");
            }
        }
        
        ProductPromotion saveProductPromotion = productPromtotionRepository.save(productPromotion);
        promotionEventPublisher.publishPromotionCreated(saveProductPromotion);
        
        return saveProductPromotion;
    }

    /**
     * Récupère une promotion produit avec les produits associés.
     * @param id identifiant de la promotion
     * @return promotion avec produits
     */
    public ProductPromotion getPromotionWithProducts(Long id) {
        ProductPromotion promotion = productPromtotionRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Promotion non trouvée : " + id));
        List<Product> products = getProductsForPromotion(id);
        promotion.setProducts(products);
        return promotion;
    }

    /**
     * Supprime une promotion produit par son identifiant.
     * Publie un événement de suppression.
     * @param id identifiant de la promotion à supprimer
     * @throws ResourceNotFoundException si la promotion n'est pas trouvée
     */
    @Transactional
    public void deleteProductPromotion(Long id) {
        ProductPromotion promotion = productPromtotionRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Promotion non trouvée : " + id));
        productPromtotionRepository.deleteById(promotion.getId());
        promotionEventPublisher.publishPromotionDeleted(promotion);
    }
}
