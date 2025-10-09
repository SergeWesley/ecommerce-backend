package fr.univlille.sra1.groupeD.promotion_services.infra.controller;

import fr.univlille.sra1.groupeD.promotion_services.application.mapper.ProductPromotionDtoMapper;
import fr.univlille.sra1.groupeD.promotion_services.application.service.ProductPromotionService;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.ProductPromotion;
import fr.univlille.sra1.groupeD.promotion_services.exception.ResourceNotFoundException;
import fr.univlille.sra1.groupeD.promotion_services.infra.dto.request.ProductPromotionRequestDto;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/promotion")
public class PromotionController {

    @Autowired
    private ProductPromotionService productPromotionService;

    @Autowired
    private ProductPromotionDtoMapper mapper;

    @GetMapping
    public List<ProductPromotion> getAllProductPromotions() {
        return productPromotionService.getAllProductPromotions();
    }

    @PostMapping()
    public ProductPromotion addPromotion(@RequestBody ProductPromotionRequestDto productPromotionRequest) 
    {
        ProductPromotion productPromotion = mapper.toDomain(productPromotionRequest);
        return this.productPromotionService.createPromotion(productPromotion);
    }
}
