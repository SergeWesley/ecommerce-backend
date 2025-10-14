package fr.univlille.sra1.groupeD.promotion_services.domain.port;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.marketing.SimplePromotion;

import java.util.List;
import java.util.Optional;

public interface SimplePromotionRepository {
    Optional<SimplePromotion> findById(Long id);
    Optional<SimplePromotion> findByCode(Long code);
    List<SimplePromotion> findAll();
    SimplePromotion save(SimplePromotion simplePromotion);
    void deleteById(Long id);
}
