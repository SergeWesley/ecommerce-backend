package fr.univlille.sra1.groupeD.promotion_services.domain.port;

import java.util.List;
import java.util.Optional;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.BulkPromotion;

public interface BulkPromotionRepository {
    Optional<BulkPromotion> findById(Long id);
    List<BulkPromotion> findAll();
    BulkPromotion save(BulkPromotion bulkPromotion);
    void deleteById(Long id);
    List<BulkPromotion> findAllActive();
}
