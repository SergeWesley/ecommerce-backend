package fr.univlille.sra1.groupeD.promotion_services.application.service;

import java.util.List;

import org.springframework.stereotype.Service;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.AdvancedPromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.AdvancedPromotionRepository;

@Service
public class AdvancedPromotionService {

    private final AdvancedPromotionRepository advancedPromotionRepository;

    public AdvancedPromotionService(
        AdvancedPromotionRepository advancedPromotionRepository
    ) 
    {
        this.advancedPromotionRepository = advancedPromotionRepository;
    }

    public List<AdvancedPromotion> getAllActiveBulkPromotions() {
        return advancedPromotionRepository.findAllActive();
    }

}
