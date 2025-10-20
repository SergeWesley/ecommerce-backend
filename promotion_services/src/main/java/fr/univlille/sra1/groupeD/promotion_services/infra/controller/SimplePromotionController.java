package fr.univlille.sra1.groupeD.promotion_services.infra.controller;

import fr.univlille.sra1.groupeD.promotion_services.application.mapper.SimplePromotionDtoMapper;
import fr.univlille.sra1.groupeD.promotion_services.application.service.SimplePromotionService;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.marketing.SimplePromotion;
import fr.univlille.sra1.groupeD.promotion_services.infra.dto.request.SimplePromotionDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/simplePromotion/")
/**
 * Contrôleur REST pour la gestion des promotions simples sur le panier.
 */
public class SimplePromotionController {

    @Autowired
    private SimplePromotionDtoMapper simplePromotionMapper;

    @Autowired
    private SimplePromotionService simplePromotionService;

    @PostMapping("/onCart")
    /**
     * Ajoute une promotion simple sur le panier.
     * @param simplePromotion DTO de la promotion à ajouter
     * @return la promotion créée
     */
    public SimplePromotion addSimplePromotion(@RequestBody SimplePromotionDto simplePromotion){
        SimplePromotion simplePromotionOnCart = simplePromotionMapper.toDomain(simplePromotion);
        return this.simplePromotionService.createSimplePromotion(simplePromotionOnCart);
    }
}
