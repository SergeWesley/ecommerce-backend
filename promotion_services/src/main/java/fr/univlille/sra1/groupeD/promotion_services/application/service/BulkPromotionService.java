package fr.univlille.sra1.groupeD.promotion_services.application.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.BulkPromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.Product;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.BulkPromotionRepository;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.PromotionEventPublisherPort;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.external.ProductServicePort;
import fr.univlille.sra1.groupeD.promotion_services.exception.ResourceNotFoundException;

@Service
public class BulkPromotionService {

    private final BulkPromotionRepository bulkPromtotionRepository;
    private final PromotionEventPublisherPort promotionEventPublisher;

    private final ProductServicePort productService;

    public BulkPromotionService(
        BulkPromotionRepository bulkPromtotionRepository,
        PromotionEventPublisherPort promotionEventPublisher,
        ProductServicePort productServiceClient
    ) 
    {
        this.bulkPromtotionRepository = bulkPromtotionRepository;
        this.promotionEventPublisher = promotionEventPublisher;
        this.productService = productServiceClient;
    }

    public List<BulkPromotion> getAllActiveBulkPromotions() {
        return bulkPromtotionRepository.findAllActive();
    }

    public BulkPromotion createBulkPromotion(BulkPromotion promotion) {
        List<Product> products = productService.getProductsByCriteria(
            promotion.getCategories(), 
            promotion.getBrands(), 
            null,
            promotion.isNearExpiration()
        );
        
        List<String> productRefs = products.stream()
            .map(Product::getReference)
            .collect(Collectors.toList());

        promotion.setProductRefs(productRefs);

        BulkPromotion savedBulkPromotion = bulkPromtotionRepository.save(promotion); 
        promotionEventPublisher.publishPromotionCreated(savedBulkPromotion);
        return savedBulkPromotion;
    }

    public BulkPromotion getPromotionWithProducts(Long id) {
        BulkPromotion promotion = bulkPromtotionRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Promotion non trouvée : " + id));
        List<Product> products = productService.getProductsByPromotionId(id);
        promotion.setProducts(products);
        return promotion;
    }

    @Transactional
    public void deleteBulkPromotion(Long id) {
        BulkPromotion promotion = bulkPromtotionRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Promotion non trouvée : " + id));
        bulkPromtotionRepository.deleteById(promotion.getId());
        promotionEventPublisher.publishPromotionDeleted(promotion);
    }
}
