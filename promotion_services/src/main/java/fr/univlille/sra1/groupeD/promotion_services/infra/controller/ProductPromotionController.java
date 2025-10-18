package fr.univlille.sra1.groupeD.promotion_services.infra.controller;

import fr.univlille.sra1.groupeD.promotion_services.application.mapper.ProductPromotionDtoMapper;
import fr.univlille.sra1.groupeD.promotion_services.application.service.ProductPromotionService;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.ProductPromotion;
import fr.univlille.sra1.groupeD.promotion_services.infra.dto.request.ProductPromotionRequestDto;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/promotion/product")
public class ProductPromotionController {

    @Autowired
    private ProductPromotionService productPromotionService;

    @Autowired
    private ProductPromotionDtoMapper mapper;

    @GetMapping
    public List<ProductPromotion> getAllActiveProductPromotions() {
        return productPromotionService.getAllActiveProductPromotions();
    }

    @GetMapping("/{id}")
    public ProductPromotion getPromotionWithProducts(@PathVariable Long id) {
        return productPromotionService.getPromotionWithProducts(id);
    }

    @PostMapping()
    public ProductPromotion addProductPromotion(@RequestBody ProductPromotionRequestDto productPromotionRequest) {
        ProductPromotion productPromotion = mapper.toDomain(productPromotionRequest);
        return this.productPromotionService.createProductPromotion(productPromotion);
    }

    @DeleteMapping("/{id}")
    public void deleteProductPromotion(@PathVariable Long id) {
        productPromotionService.deleteProductPromotion(id);
    }
}
