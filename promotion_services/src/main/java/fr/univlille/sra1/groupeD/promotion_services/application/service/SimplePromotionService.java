package fr.univlille.sra1.groupeD.promotion_services.application.service;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.marketing.SimplePromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.SimplePromotionRepository;
import org.springframework.stereotype.Service;

@Service
/**
 * Service pour la gestion des promotions simples (SimplePromotion).
 * Permet de créer et de retrouver des promotions simples.
 */
public class SimplePromotionService {

    private final SimplePromotionRepository simplePromotionRepository;

    public  SimplePromotionService(SimplePromotionRepository simplePromotionRepository) {
        this.simplePromotionRepository = simplePromotionRepository;
    }

    /**
     * Crée une promotion simple.
     * @param simplePromotion promotion à créer
     * @return promotion créée
     */
    public SimplePromotion createSimplePromotion(SimplePromotion simplePromotion) {
        return simplePromotionRepository.save(simplePromotion);
    }

    /**
     * Recherche une promotion simple par code.
     * @param code code de la promotion
     * @return promotion trouvée
     */
    public SimplePromotion findByCode(Long code) {
        return simplePromotionRepository.findByCode(code).get();
    }
}
