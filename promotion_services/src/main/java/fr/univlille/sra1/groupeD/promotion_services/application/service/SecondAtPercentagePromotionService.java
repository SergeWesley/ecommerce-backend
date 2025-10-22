package fr.univlille.sra1.groupeD.promotion_services.application.service;

import java.util.List;

import fr.univlille.sra1.groupeD.promotion_services.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.SecondAtPercentagePromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.PromotionEventPublisherPort;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.SecondAtPercentagePromotionRepository;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.external.ProductServicePort;

@Service
/**
 * Service pour la gestion des promotions "2ème à pourcentage".
 * Permet de créer et de retrouver ce type de promotion.
 */
public class SecondAtPercentagePromotionService extends PromotionService {

    private final ProductServicePort productService;
    private final SecondAtPercentagePromotionRepository secondAtPercentagePromotionRepository;

    public SecondAtPercentagePromotionService(
            ProductServicePort productServicePort,
        ProductServicePort productService,
        SecondAtPercentagePromotionRepository secondAtPercentagePromotionRepository,
        PromotionEventPublisherPort promotionEventPublisher
    ) {
        super(productService,promotionEventPublisher);
        this.productService = productService;
        this.secondAtPercentagePromotionRepository = secondAtPercentagePromotionRepository;
    }

    /**
     * Crée une promotion "2ème à pourcentage" et associe les produits concernés.
     * @param promotion promotion à créer
     * @return promotion créée
     * @throws ResourceNotFoundException si le produit n'existe pas
     */
    public SecondAtPercentagePromotion createSecondAtPercentagePromotion(SecondAtPercentagePromotion promotion) {
        if (!this.productRefExists(promotion.getProductRefs().getFirst())) throw new ResourceNotFoundException("Product does not exist");

        SecondAtPercentagePromotion savedPromotion = secondAtPercentagePromotionRepository.save(promotion);
        this.publishPromotionCreated(savedPromotion);
        return savedPromotion;
    }

    /**
     * Recherche une promotion "2ème à pourcentage" active par référence produit.
     * @param productRef référence du produit
     * @return promotion trouvée ou null si aucune active
     */
    public SecondAtPercentagePromotion findByProductRefActive(String productRef) {
        return secondAtPercentagePromotionRepository.findByProductRefActive(productRef).orElse(null);
    }

    /**
     * Récupère toutes les promotions "2ème à pourcentage" actives.
     * @return liste des promotions actives
     */
    public List<SecondAtPercentagePromotion> getAllActiveSecondAtPercentagePromotions() {
        return secondAtPercentagePromotionRepository.findAllActive();
    }

    /**
     * Recherche une promotion "2ème à pourcentage" par son identifiant.
     * @param id identifiant de la promotion
     * @return promotion trouvée ou null si non trouvée
     */
    public SecondAtPercentagePromotion findById(Long id) {
        return secondAtPercentagePromotionRepository.findById(id).orElse(null);
    }
}
