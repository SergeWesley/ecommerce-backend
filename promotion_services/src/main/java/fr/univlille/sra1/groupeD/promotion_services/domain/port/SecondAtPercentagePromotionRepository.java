package fr.univlille.sra1.groupeD.promotion_services.domain.port;

import java.util.List;
import java.util.Optional;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.SecondAtPercentagePromotion;

public interface SecondAtPercentagePromotionRepository {
    Optional<SecondAtPercentagePromotion> findById(Long id);
    List<SecondAtPercentagePromotion> findAll();
    SecondAtPercentagePromotion save(SecondAtPercentagePromotion secondAtPercentagePromotion);
    void deleteById(Long id);
    List<SecondAtPercentagePromotion> findAllActive();
    
}
