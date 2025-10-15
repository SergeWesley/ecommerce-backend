package fr.univlille.sra1.groupeD.promotion_services.infra.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/promotion/advanced")
public class AdvancedPormotionController {

    @GetMapping
    public void getAllAdvancedPromotions() {

    }

    @GetMapping("/xplusonefree")
    public void getAllActiveXPlusOneFreePromotions() {

    }

    @GetMapping("/xplusonefree/{id}")
    public void getXPlusOneFreePromotionById(@PathVariable Long id) {

    }

    @PostMapping("/xplusonefree")
    public void addXPlusOneFreePromotion() {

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
