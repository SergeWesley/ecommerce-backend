package fr.univlille.sra1.groupeD.promotion_services.application.service;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.marketing.SimplePromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.SimplePromotionRepository;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.external.SimpleMarketingOperation;
import org.springframework.stereotype.Service;

@Service
public class SimplePromotionService {


    private final SimplePromotionRepository simplePromotionRepository;


    public  SimplePromotionService(SimplePromotionRepository simplePromotionRepository) {
        this.simplePromotionRepository = simplePromotionRepository;
    }

    public SimplePromotion createSimplePromotion(SimplePromotion simplePromotion) {
        return simplePromotionRepository.save(simplePromotion);
    }

    public SimplePromotion findByCode(Long code) {
        return simplePromotionRepository.findByCode(code).get();
    }

}
