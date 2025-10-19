package fr.univlille.sra1.groupeD.promotion_services.application.service;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Product;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.XPlusOneFreePromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.XPlusOneFreePromotionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class XPlusOneFreePromotionService {

    @Autowired
    private XPlusOneFreePromotionRepository xPlusOneFreePromotionRepository;

    public XPlusOneFreePromotion createXPlusOneFreePromotion(XPlusOneFreePromotion promo) {
        return this.xPlusOneFreePromotionRepository.save(promo);
    }

    public XPlusOneFreePromotion findByProductRef(String productRef) {
        return xPlusOneFreePromotionRepository.findByProductRef(productRef).get();
    }

    public List<XPlusOneFreePromotion> findAll() {
        return xPlusOneFreePromotionRepository.findAll();
    }


}
