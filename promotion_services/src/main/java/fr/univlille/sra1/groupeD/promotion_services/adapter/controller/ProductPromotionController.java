package fr.univlille.sra1.groupeD.promotion_services.adapter.controller;

import fr.univlille.sra1.groupeD.promotion_services.application.mapper.ProductPromotionDtoMapper;
import fr.univlille.sra1.groupeD.promotion_services.application.service.ProductPromotionService;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.ProductPromotion;
import fr.univlille.sra1.groupeD.promotion_services.application.dto.request.ProductPromotionRequestDto;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/promotion/product")
/**
 * Contrôleur REST pour la gestion des promotions produits.
 */
public class ProductPromotionController {

    @Autowired
    private ProductPromotionService productPromotionService;

    @Autowired
    private ProductPromotionDtoMapper mapper;

    @GetMapping
    /**
     * Récupère toutes les promotions produits actives.
     * @return liste des promotions actives
     */
    public List<ProductPromotion> getAllActiveProductPromotions() {
        return productPromotionService.getAllActiveProductPromotions();
    }

    @GetMapping("/{id}")
    /**
     * Récupère une promotion produit par son identifiant.
     * @param id identifiant de la promotion
     * @return la promotion correspondante
     */
    public ProductPromotion getPromotionWithProducts(@PathVariable Long id) {
        return productPromotionService.getPromotionWithProducts(id);
    }

    @PostMapping()
    /**
     * Ajoute une nouvelle promotion produit.
     * @param productPromotionRequest DTO de la promotion à ajouter
     * @return la promotion créée
     */
    public ProductPromotion addProductPromotion(@RequestBody ProductPromotionRequestDto productPromotionRequest) {
        ProductPromotion productPromotion = mapper.toDomain(productPromotionRequest);
        return this.productPromotionService.createProductPromotion(productPromotion);
    }

    @DeleteMapping("/{id}")
        /**
         * Supprime une promotion produit par son identifiant.
         * @param id identifiant de la promotion à supprimer
         */
        public void deleteProductPromotion(@PathVariable Long id) {
            productPromotionService.deleteProductPromotion(id);
        }
}
