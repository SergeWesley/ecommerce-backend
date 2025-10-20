package fr.univlille.sra1.groupeD.promotion_services.domain.port;


import fr.univlille.sra1.groupeD.promotion_services.domain.model.XPlusOneFreePromotion;

import java.util.List;
import java.util.Optional;

public interface XPlusOneFreePromotionRepository {
    Optional<XPlusOneFreePromotion> findById(Long id);

    Optional<XPlusOneFreePromotion> findByProductRef(String productRef);

    List<XPlusOneFreePromotion> findAll();
    XPlusOneFreePromotion save(XPlusOneFreePromotion xPlusOneFreePromotion);
}
