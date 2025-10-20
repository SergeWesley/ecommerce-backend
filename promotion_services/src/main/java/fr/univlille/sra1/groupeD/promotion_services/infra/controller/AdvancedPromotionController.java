package fr.univlille.sra1.groupeD.promotion_services.infra.controller;

import fr.univlille.sra1.groupeD.promotion_services.application.service.XPlusOneFreePromotionService;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.XPlusOneFreePromotion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/promotion/advanced")
public class AdvancedPromotionController {


    @Autowired
    private XPlusOneFreePromotionService  xPlusOneFreePromotionService;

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
    public void getAllActiveSecondAtPercentagePromotions() {

    }

    @GetMapping("/secondatpercentage/{id}")
    public void getSecondAtPercentagePromotionById(@PathVariable Long id) {

    }

    @PostMapping("/secondatpercentage")
    public void addSecondAtPercentagePromotion() {

    }

    @GetMapping("/bundlefixedprice")
    public void getAllActiveBundleFixedPricePromotions() {

    }

    @GetMapping("/bundlefixedprice/{id}")
    public void getBundleFixedPricePromotionById(@PathVariable Long id) {

    }

    @PostMapping("/bundlefixedprice")
    public void addBundleFixedPricePromotion() {

    }
}
