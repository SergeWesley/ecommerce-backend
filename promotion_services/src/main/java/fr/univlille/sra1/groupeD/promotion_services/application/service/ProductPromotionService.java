package fr.univlille.sra1.groupeD.promotion_services.application.service;

import java.util.List;

import org.springframework.stereotype.Service;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.ProductPromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.ProductPromtotionRepository;


@Service
public class ProductPromotionService {

    private final ProductPromtotionRepository productPromtotionRepository;

    public ProductPromotionService(ProductPromtotionRepository productPromtotionRepository) {
        this.productPromtotionRepository = productPromtotionRepository;
    }

    public List<ProductPromotion> getAllProductPromotions() {
        return productPromtotionRepository.findAll();
    }

    public ProductPromotion createPromotion(ProductPromotion productPromotion) {
        return productPromtotionRepository.save(productPromotion);
    }
}
