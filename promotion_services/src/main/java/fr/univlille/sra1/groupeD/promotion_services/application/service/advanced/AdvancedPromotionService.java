package fr.univlille.sra1.groupeD.promotion_services.application.service.advanced;

import java.util.List;

import org.springframework.stereotype.Service;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.AdvancedPromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.SecondAtPercentagePromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.AdvancedPromotionRepository;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.SecondAtPercentagePromotionRepository;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.external.ProductServicePort;
import fr.univlille.sra1.groupeD.promotion_services.exception.ResourceNotFoundException;;

@Service
public class AdvancedPromotionService {

    private final AdvancedPromotionRepository advancedPromotionRepository;
    private final ProductServicePort productService;
    private SecondAtPercentagePromotionRepository secondAtPercentagePromotionRepository;


    public AdvancedPromotionService(
        AdvancedPromotionRepository advancedPromotionRepository,
        ProductServicePort productService,
        SecondAtPercentagePromotionRepository secondAtPercentagePromotionRepository
    ) {
        this.advancedPromotionRepository = advancedPromotionRepository;
        this.productService = productService;
        this.secondAtPercentagePromotionRepository = secondAtPercentagePromotionRepository;
    }

    public List<AdvancedPromotion> getAllActiveAdvancedPromotions() {
        return advancedPromotionRepository.findAllActive();
    }

}
