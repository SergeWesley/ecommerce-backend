package fr.univlille.sra1.groupeD.promotion_services.domain.port;

import java.util.List;
import java.util.Optional;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.AdvancedPromotion;

public interface AdvancedPromotionRepository {

    Optional<AdvancedPromotion> findById(Long id);
    List<AdvancedPromotion> findAll();
    void deleteById(Long id);
    List<AdvancedPromotion> findAllActive();
}
