package fr.univlille.sra1.groupeD.promotion_services.adapter.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import fr.univlille.sra1.groupeD.promotion_services.application.mapper.BulkPromotionDtoMapper;
import fr.univlille.sra1.groupeD.promotion_services.application.service.BulkPromotionService;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.BulkPromotion;
import fr.univlille.sra1.groupeD.promotion_services.application.dto.request.BulkPromotionRequestDto;

@RestController
@RequestMapping("/promotion/bulk")
/**
 * Contrôleur REST pour la gestion des promotions de lot.
 */
public class BulkPromotionController {

    @Autowired
    private BulkPromotionService bulkPromotionService;

    @Autowired
    private BulkPromotionDtoMapper mapper;

    @GetMapping
    /**
     * Récupère toutes les promotions de lot actives.
     * @return liste des promotions actives
     */
    public List<BulkPromotion> getAllActiveBulkPromotions() {
        return bulkPromotionService.getAllActiveBulkPromotions();
    }

    @GetMapping("/{id}")
    /**
     * Récupère une promotion de lot par son identifiant.
     * @param id identifiant de la promotion
     * @return la promotion correspondante
     */
    public BulkPromotion getBulkPromotionById(@PathVariable Long id) {
        return bulkPromotionService.getPromotionWithProducts(id);
    }

    @PostMapping
    /**
     * Ajoute une nouvelle promotion de lot.
     * @param dto DTO de la promotion à ajouter
     * @return la promotion créée
     */
    public BulkPromotion addBulkPromotion(@RequestBody BulkPromotionRequestDto dto) {
        BulkPromotion promotion = mapper.toDomain(dto);
        return bulkPromotionService.createBulkPromotion(promotion);
    }

    @DeleteMapping("/{id}")
    /**
     * Supprime une promotion de lot par son identifiant.
     * @param id identifiant de la promotion à supprimer
     */
    public void deleteBulkPromotion(@PathVariable Long id) {
        bulkPromotionService.deleteBulkPromotion(id);   
    }
}
