package fr.univlille.sra1.groupeD.promotion_services.application.service;

import java.util.List;

import org.springframework.stereotype.Service;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.ProductPromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.ProductPromtotionRepository;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.external.ProductServicePort;
import fr.univlille.sra1.groupeD.promotion_services.exception.ResourceNotFoundException;
import fr.univlille.sra1.groupeD.promotion_services.infra.client.ProductServiceClient;


@Service
public class ProductPromotionService {

    private final ProductPromtotionRepository productPromtotionRepository;

    private final ProductServicePort productService;

    public ProductPromotionService(
        ProductPromtotionRepository productPromtotionRepository,
        ProductServicePort productServiceClient
    ) 
    {
        this.productPromtotionRepository = productPromtotionRepository;
        this.productService = productServiceClient;
    }

    public List<ProductPromotion> getAllProductPromotions() {
        return productPromtotionRepository.findAll();
    }

    public ProductPromotion createPromotion(ProductPromotion productPromotion) {
        Long productRef = productPromotion.getProduitId();

        if (!productService.existsByReference(productRef)) {
            throw new ResourceNotFoundException("Le produit de référence " + productRef + " n'existe pas");
        }
        
        return productPromtotionRepository.save(productPromotion);
    }
}
