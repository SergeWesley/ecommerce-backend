package fr.univlille.sra1.groupeD.promotion_services.application.service;

import java.util.List;

import org.springframework.stereotype.Service;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.ProductPromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.ProductPromtotionRepository;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.PromotionEventPublisherPort;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.external.ProductServicePort;
import fr.univlille.sra1.groupeD.promotion_services.exception.ResourceNotFoundException;

@Service
public class ProductPromotionService {

    private final ProductPromtotionRepository productPromtotionRepository;

    private final ProductServicePort productService;

    private final PromotionEventPublisherPort promotionEventPublisher;

    public ProductPromotionService(
        ProductPromtotionRepository productPromtotionRepository,
        ProductServicePort productServiceClient,
        PromotionEventPublisherPort promotionEventPublisher
    ) 
    {
        this.productPromtotionRepository = productPromtotionRepository;
        this.productService = productServiceClient;
        this.promotionEventPublisher = promotionEventPublisher;
    }

    public List<ProductPromotion> getAllProductPromotions() {
        return productPromtotionRepository.findAll();
    }

    public List<ProductPromotion> getAllProductPromotionsByReference(Long reference) {
        if(! (this.productService.existsByReference(reference))) throw new IllegalArgumentException("Le produit n'existe pas");
        return this.productService.getByReference(reference);
    }

    public List<ProductPromotion> getProductPromotionsByIdProduct(Long idProduct) {
        return productPromtotionRepository.findById(idProduct).stream().toList();
    }

    public ProductPromotion createPromotion(ProductPromotion productPromotion) {
        Long productRef = productPromotion.getProduitId();

        if (!productService.existsByReference(productRef)) {
            throw new ResourceNotFoundException("Le produit de référence " + productRef + " n'existe pas");
        }
        
        ProductPromotion saveProductPromotion = productPromtotionRepository.save(productPromotion);
        promotionEventPublisher.publishPromotionCreated(saveProductPromotion);
        
        return saveProductPromotion;
    }
}
