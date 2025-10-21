package fr.univlille.sra1.groupeD.promotion_services.infra.controller;

import java.util.List;

import fr.univlille.sra1.groupeD.promotion_services.application.service.XforYAmountPromotionService;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.XforYAmountPromotion;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import fr.univlille.sra1.groupeD.promotion_services.application.service.SecondAtPercentagePromotionService;
import fr.univlille.sra1.groupeD.promotion_services.application.service.XPlusOneFreePromotionService;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.XPlusOneFreePromotion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import fr.univlille.sra1.groupeD.promotion_services.application.mapper.SecondAtPercentagePromotionDtoMapper;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.SecondAtPercentagePromotion;
import fr.univlille.sra1.groupeD.promotion_services.infra.dto.request.SecondAtPercentagePromotionRequestDto;

@RestController
@RequestMapping("/promotion/advanced")
public class AdvancedPromotionController {

    @Autowired
    private SecondAtPercentagePromotionService secondAtPercentagePromotionService;

    @Autowired
    private SecondAtPercentagePromotionDtoMapper secondAtPercentagePromotionDtoMapper;

    @Autowired
    private XPlusOneFreePromotionService  xPlusOneFreePromotionService;

    @Autowired
    private XforYAmountPromotionService xforYAmountPromotionService;

    @GetMapping
    public void getAllAdvancedPromotions() {

    }

    @GetMapping("/xplusonefree")
    public void getAllActiveXPlusOneFreePromotions() {
        this.xPlusOneFreePromotionService.findAll();
    }

    @GetMapping("/xplusonefree/{id}")
    public void getXPlusOneFreePromotionById(@PathVariable Long id) {

    }

    @PostMapping("/xplusonefree")
    public void addXPlusOneFreePromotion(@RequestBody XPlusOneFreePromotion promo) {
        this.xPlusOneFreePromotionService.createXPlusOneFreePromotion(promo);

    }

    @GetMapping("/secondatpercentage")
    public List<SecondAtPercentagePromotion> getAllActiveSecondAtPercentagePromotions() {
        return secondAtPercentagePromotionService.getAllActiveSecondAtPercentagePromotions();
    }

    @GetMapping("/secondatpercentage/{id}")
    public void getSecondAtPercentagePromotionById(@PathVariable Long id) {
        // return secondAtPercentagePromotionService.getSecondAtPercentagePromotionById(id);
    }

    @PostMapping("/secondatpercentage")
    public SecondAtPercentagePromotion addSecondAtPercentagePromotion(@Valid @RequestBody SecondAtPercentagePromotionRequestDto dto) {
        SecondAtPercentagePromotion promotion = secondAtPercentagePromotionDtoMapper.toDomain(dto);
        return this.secondAtPercentagePromotionService.createSecondAtPercentagePromotion(promotion);
    }
    

    @GetMapping("/bundlefixedprice")
    public List<XforYAmountPromotion> getAllActiveBundleFixedPricePromotions() {
        return this.xforYAmountPromotionService.getAll();
    }

    @GetMapping("/bundlefixedprice/{id}")
    public XforYAmountPromotion getBundleFixedPricePromotionById(@PathVariable Long id) {
        return this.xforYAmountPromotionService.findByProductId(id);
    }

    @PostMapping("/bundlefixedprice")
    public XforYAmountPromotion addBundleFixedPricePromotion(@RequestBody XforYAmountPromotion promo) {
        return this.xforYAmountPromotionService.createXPlusOneFreePromotion(promo);

    }
}
