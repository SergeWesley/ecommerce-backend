package fr.univlille.sra1.groupeD.promotion_services.application.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import fr.univlille.sra1.groupeD.promotion_services.application.mapper.ProductResponseMapper;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.Product;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.ProductPromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.ProductPromotionRepository;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.PromotionEventPublisherPort;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.external.ProductServicePort;
import fr.univlille.sra1.groupeD.promotion_services.exception.ResourceNotFoundException;
import fr.univlille.sra1.groupeD.promotion_services.infra.dto.response.ProductResponseDto;
import fr.univlille.sra1.groupeD.promotion_services.infra.dto.response.PromotionDetailsResponse;

@Service
public class ProductPromotionService {

    private final ProductPromotionRepository productPromtotionRepository;

    private final ProductServicePort productService;

    private final PromotionEventPublisherPort promotionEventPublisher;

    @Autowired
    private ProductResponseMapper mapper;

    public ProductPromotionService(
        ProductPromotionRepository productPromtotionRepository,
        ProductServicePort productServiceClient,
        PromotionEventPublisherPort promotionEventPublisher
    ) 
    {
        this.productPromtotionRepository = productPromtotionRepository;
        this.productService = productServiceClient;
        this.promotionEventPublisher = promotionEventPublisher;
    }

    public List<ProductPromotion> getAllActiveProductPromotions() {
        return productPromtotionRepository.findAllActive();
    }

    public ProductPromotion createProductPromotion(ProductPromotion productPromotion) {
        List<String> productRefs = productPromotion.getProductRefs();

        for (String productRef : productRefs) {
            if (!productService.existsByReference(productRef)) {
                throw new ResourceNotFoundException("Le produit de référence " + productRef + " n'existe pas");
            }
        }
        
        ProductPromotion saveProductPromotion = productPromtotionRepository.save(productPromotion);
        promotionEventPublisher.publishPromotionCreated(saveProductPromotion);
        
        return saveProductPromotion;
    }

    public PromotionDetailsResponse getPromotionDetailsWithProducts(Long id) {
        ProductPromotion promotion = productPromtotionRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Promotion non trouvée : " + id));

        List<Product> products = productService.getProductsByPromotionId(id);

        List<ProductResponseDto> productDtos = products.stream()
            .map(mapper::toDto)
            .toList();

        return new PromotionDetailsResponse(
            promotion.getId(),
            promotion.getProductRefs(),
            productDtos    
        );
    }
}
