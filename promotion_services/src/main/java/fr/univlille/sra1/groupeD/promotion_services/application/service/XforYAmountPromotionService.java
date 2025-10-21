package fr.univlille.sra1.groupeD.promotion_services.application.service;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.XforYAmountPromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.PromotionEventPublisherPort;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.XforYAmountPromotionRepository;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.external.ProductServicePort;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class XforYAmountPromotionService extends PromotionService {

    @Autowired
    private XforYAmountPromotionRepository xforYAmountPromotionRepository;

    public XforYAmountPromotionService(ProductServicePort productServiceClient, PromotionEventPublisherPort promotionEventPublisherPort) {
        super(productServiceClient, promotionEventPublisherPort);
    }

    public XforYAmountPromotion createXPlusOneFreePromotion(XforYAmountPromotion promo) {

        XforYAmountPromotion savedPromotion = this.xforYAmountPromotionRepository.save(promo);
        this.publishPromotionCreated(savedPromotion);
        return savedPromotion;
    }

    public XforYAmountPromotion findByProductRefActive(String productRef) {
        return xforYAmountPromotionRepository.findByProductRefActive(productRef).orElse(null);
    }

    public XforYAmountPromotion findByProductId(Long id) {
        return xforYAmountPromotionRepository.findById(id).orElse(null);
    }

    public List<XforYAmountPromotion> getAll() {
        return xforYAmountPromotionRepository.findAll();
    }
}
