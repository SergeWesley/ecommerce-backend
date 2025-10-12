package fr.univlille.sra1.groupeD.promotion_services.domain.port;

import java.util.List;
import java.util.Optional;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.ProductPromotion;

public interface ProductPromtotionRepository {
    Optional<ProductPromotion> findById(Long id);
    List<ProductPromotion> findAll();
    ProductPromotion save(ProductPromotion productPromotion);
    void deleteById(Long id);
    List<ProductPromotion> findAllActive();
}
