package fr.univlille.sra1.groupeD.promotion_services.application.service;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.XforYAmountPromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.PromotionEventPublisherPort;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.XforYAmountPromotionRepository;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.external.ProductServicePort;
import fr.univlille.sra1.groupeD.promotion_services.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class XforYAmountPromotionService extends PromotionService {

    private final XforYAmountPromotionRepository xforYAmountPromotionRepository;

    public XforYAmountPromotionService(ProductServicePort productServiceClient,
                                       PromotionEventPublisherPort promotionEventPublisherPort,
                                       XforYAmountPromotionRepository xforYAmountPromotionRepository) {
        super(productServiceClient, promotionEventPublisherPort);
        this.xforYAmountPromotionRepository = xforYAmountPromotionRepository;
    }

    /**
     * Crée une promotion "X pour Y montant" et publie l'événement associé.
     * @param promo promotion à créer
     * @return promotion créée
     */
    public XforYAmountPromotion createXPlusOneFreePromotion(XforYAmountPromotion promo) {
        if(!this.productRefExists(promo.getProductRefs().getFirst())) throw new ResourceNotFoundException("Product does not exist");

        XforYAmountPromotion savedPromotion = this.xforYAmountPromotionRepository.save(promo);
        this.publishPromotionCreated(savedPromotion);
        return savedPromotion;
    }

    /**
     * Recherche une promotion "X pour Y montant" active par référence produit.
     * @param productRef référence du produit
     * @return promotion trouvée ou null si aucune active
     */
    public XforYAmountPromotion findByProductRefActive(String productRef) {
        return xforYAmountPromotionRepository.findByProductRefActive(productRef).orElse(null);
    }

    /**
     * Recherche une promotion "X pour Y montant" par son identifiant.
     * @param id identifiant de la promotion
     * @return promotion trouvée ou null si non trouvée
     */
    public XforYAmountPromotion findByProductId(Long id) {
        return xforYAmountPromotionRepository.findById(id).orElse(null);
    }

    /**
     * Récupère toutes les promotions "X pour Y montant".
     * @return liste des promotions
     */
    public List<XforYAmountPromotion> getAll() {
        return xforYAmountPromotionRepository.findAll();
    }
}
