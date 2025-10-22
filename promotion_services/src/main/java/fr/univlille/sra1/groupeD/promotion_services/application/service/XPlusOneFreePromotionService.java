package fr.univlille.sra1.groupeD.promotion_services.application.service;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Promotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.XPlusOneFreePromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.PromotionEventPublisherPort;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.XPlusOneFreePromotionRepository;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.external.ProductServicePort;

import fr.univlille.sra1.groupeD.promotion_services.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
/**
 * Service pour la gestion des promotions "X+1 gratuit".
 * Permet de créer, retrouver et lister ces promotions.
 */
public class XPlusOneFreePromotionService extends PromotionService {

    private final XPlusOneFreePromotionRepository xPlusOneFreePromotionRepository;

    public XPlusOneFreePromotionService(ProductServicePort productServiceClient,
                                        PromotionEventPublisherPort promotionEventPublisher,
                                        XPlusOneFreePromotionRepository xPlusOneFreePromotionRepository) {
        super(productServiceClient, promotionEventPublisher);
        this.xPlusOneFreePromotionRepository = xPlusOneFreePromotionRepository;
    }

    /**
     * Crée une promotion "X+1 gratuit".
     * @param promo promotion à créer
     * @return promotion créée
     */
    public XPlusOneFreePromotion createXPlusOneFreePromotion(XPlusOneFreePromotion promo) {
        if(!this.productRefExists(promo.getProductRefs().getFirst())) throw new ResourceNotFoundException("Product does not exist");

        XPlusOneFreePromotion promotion = this.xPlusOneFreePromotionRepository.save(promo);
        this.publishPromotionCreated(promotion);
        return promotion;

    }

    /**
     * Recherche une promotion "X+1 gratuit" par référence produit.
     * @param productRef référence du produit
     * @return promotion trouvée ou null si aucune promotion n'existe pour ce produit
     */
    public XPlusOneFreePromotion findByProductRefActive(String productRef) {
        return xPlusOneFreePromotionRepository.findByProductRefActive(productRef).orElse(null);
    }

    /**
     * Récupère toutes les promotions "X+1 gratuit" existantes.
     * @return liste des promotions
     */
    public List<XPlusOneFreePromotion> findAll() {
        return xPlusOneFreePromotionRepository.findAll();
    }

    /**
     * Recherche une promotion "X+1 gratuit" par son identifiant.
     * @param id identifiant de la promotion
     * @return promotion trouvée ou null si non trouvée
     */
    public XPlusOneFreePromotion findById(Long id) {
        return xPlusOneFreePromotionRepository.findById(id).orElse(null);
    }
}
