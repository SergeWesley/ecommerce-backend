package fr.univlille.sra1.groupeD.promotion_services.application.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.BulkPromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.Product;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.BulkPromotionRepository;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.external.ProductServicePort;

@Service
public class BulkPromotionService {

    private final BulkPromotionRepository bulkPromtotionRepository;

    private final ProductServicePort productService;

    public BulkPromotionService(
        BulkPromotionRepository bulkPromtotionRepository,
        ProductServicePort productServiceClient
    ) 
    {
        this.bulkPromtotionRepository = bulkPromtotionRepository;
        this.productService = productServiceClient;
    }

    public List<BulkPromotion> getAllActiveBulkPromotions() {
        return bulkPromtotionRepository.findAllActive();
    }

    public BulkPromotion createBulkPromotion(BulkPromotion promotion) {
        List<Product> products = productService.getProductsByCriteria(
            promotion.getCategories(), 
            promotion.getBrands(), 
            promotion.isNearExpiration()
        );
        
        List<String> productRefs = products.stream()
            .map(Product::getReference)
            .collect(Collectors.toList());

        promotion.setProductRefs(productRefs);

        BulkPromotion savedBulkPromotion = bulkPromtotionRepository.save(promotion); 

        return savedBulkPromotion;
    }
}
