package fr.univlille.sra1.groupeD.promotion_services.infra.controller;

import fr.univlille.sra1.groupeD.promotion_services.application.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

// @RestController
@RequestMapping("/promotion")
public class PromotionController {

    @Autowired
    private ProductService productService;

    @PostMapping("/addPromotion")
    public void addPromotion(@RequestParam Integer reference,
                             @RequestParam Date begin,
                             @RequestParam Date end,
                             @RequestParam float reductionValue) {
        this.productService.addPromotion(reference, begin, end, reductionValue);
    }

    @PostMapping("/addPromotionForSet")
    public void addPromotionForSet(@RequestBody List<Integer> references,
                                   @RequestParam Date begin,
                                   @RequestParam Date end,
                                   @RequestParam float reductionValue) {

        references.forEach(ref -> productService.addPromotion(ref, begin, end, reductionValue));
    }
}
