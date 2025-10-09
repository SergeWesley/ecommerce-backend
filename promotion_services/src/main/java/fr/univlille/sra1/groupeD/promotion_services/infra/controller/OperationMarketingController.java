package fr.univlille.sra1.groupeD.promotion_services.infra.controller;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.marketing.MarketingOperation;
import fr.univlille.sra1.groupeD.promotion_services.application.service.MarketingOperationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

// @RestController
@RequestMapping("/operationMarketing")
public class OperationMarketingController {

    @Autowired
    private MarketingOperationService marketingOperationService;


    @PostMapping("/")
    public void addPromotion(@RequestBody MarketingOperation promotion) {
        marketingOperationService.addPromotion(promotion);
    }

    @DeleteMapping("/{idPromotion}")
    public void removePromotion(@PathVariable Integer idPromotion) {
        marketingOperationService.removePromotion(idPromotion);
    }

    @PostMapping("/newCustomer")
    public void newCustomer(@RequestParam Integer idCustomer, @RequestParam Integer idPromotion) {
        marketingOperationService.newCustomer(idCustomer, idPromotion);
    }
}
