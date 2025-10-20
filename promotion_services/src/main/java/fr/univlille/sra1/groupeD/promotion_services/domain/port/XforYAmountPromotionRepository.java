package fr.univlille.sra1.groupeD.promotion_services.domain.port;


import fr.univlille.sra1.groupeD.promotion_services.domain.model.XPlusOneFreePromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.XforYAmountPromotion;

import java.util.List;
import java.util.Optional;

public interface XforYAmountPromotionRepository {
    Optional<XforYAmountPromotion> findById(Long id);

    Optional<XforYAmountPromotion> findByProductRef(String productRef);

    List<XforYAmountPromotion> findAll();
    XforYAmountPromotion save(XforYAmountPromotion xPlusOneFreePromotion);
}
