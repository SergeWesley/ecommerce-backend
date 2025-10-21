package fr.univlille.sra1.groupeD.promotion_services.application.service;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.XforYAmountPromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.XforYAmountPromotionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class XforYAmountPromotionService {

    @Autowired
    private XforYAmountPromotionRepository xforYAmountPromotionRepository;

    public XforYAmountPromotion createXPlusOneFreePromotion(XforYAmountPromotion promo) {
        return this.xforYAmountPromotionRepository.save(promo);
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
