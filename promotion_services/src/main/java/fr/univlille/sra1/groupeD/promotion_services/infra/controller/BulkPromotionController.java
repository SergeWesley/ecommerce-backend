package fr.univlille.sra1.groupeD.promotion_services.infra.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import fr.univlille.sra1.groupeD.promotion_services.application.mapper.BulkPromotionDtoMapper;
import fr.univlille.sra1.groupeD.promotion_services.application.service.BulkPromotionService;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.BulkPromotion;
import fr.univlille.sra1.groupeD.promotion_services.infra.dto.request.BulkPromotionRequestDto;

@RestController
@RequestMapping("/promotion/bulk")
public class BulkPromotionController {

    @Autowired
    private BulkPromotionService bulkPromotionService;

    @Autowired
    private BulkPromotionDtoMapper mapper;

    @GetMapping
    public List<BulkPromotion> getAllActiveBulkPromotions() {
        return bulkPromotionService.getAllActiveBulkPromotions();
    }

    @GetMapping("/{id}")
    public BulkPromotion getBulkPromotionById(@PathVariable Long id) {
        return bulkPromotionService.getPromotionWithProducts(id);
    }

    @PostMapping
    public BulkPromotion addBulkPromotion(@RequestBody BulkPromotionRequestDto dto) {
        BulkPromotion promotion = mapper.toDomain(dto);
        return bulkPromotionService.createBulkPromotion(promotion);
    }

    @DeleteMapping("/{id}")
    public void deleteBulkPromotion(@PathVariable Long id) {
        bulkPromotionService.deleteBulkPromotion(id);   
    }
}
