package fr.univlille.sra1.groupeD.promotion_services.infra.controller;

import fr.univlille.sra1.groupeD.promotion_services.application.mapper.ProductPromotionDtoMapper;
import fr.univlille.sra1.groupeD.promotion_services.application.mapper.SimplePromotionDtoMapper;
import fr.univlille.sra1.groupeD.promotion_services.application.service.ProductPromotionService;
import fr.univlille.sra1.groupeD.promotion_services.application.service.SimplePromotionService;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.ProductPromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.marketing.SimplePromotion;
import fr.univlille.sra1.groupeD.promotion_services.exception.ResourceNotFoundException;
import fr.univlille.sra1.groupeD.promotion_services.infra.dto.request.ProductPromotionRequestDto;

import java.util.List;

import fr.univlille.sra1.groupeD.promotion_services.infra.dto.request.SimplePromotionDto;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.mapper.SimplePromotionMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/promotion")
public class PromotionController {

    @Autowired
    private ProductPromotionService productPromotionService;

    @Autowired
    private SimplePromotionService simplePromotionService;

    @Autowired
    private ProductPromotionDtoMapper mapper;

    @Autowired
    private SimplePromotionDtoMapper simplePromotionMapper;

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

    @PostMapping("/onCart")
    public SimplePromotion addSimplePromotion(@RequestBody SimplePromotionDto simplePromotion){
        SimplePromotion simplePromotionOnCart = simplePromotionMapper.toDomain(simplePromotion);
        return this.simplePromotionService.createSimplePromotion(simplePromotionOnCart);

    }


}
