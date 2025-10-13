package fr.univlille.sra1.groupeD.referencement_services.adapter.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.StockRequest;
import fr.univlille.sra1.groupeD.referencement_services.application.service.StockService;
import fr.univlille.sra1.groupeD.referencement_services.domain.model.Stock;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/stock")
public class StockController {

    private StockService stockService;

    public StockController(StockService stockService) {
        this.stockService = stockService;
    }

    @GetMapping("/{id}")
    public Stock getStock(@PathVariable Long id) {
        return this.stockService.getStock(id);
    }

    @PostMapping("/add")
    public Stock addStock(@RequestBody StockRequest stockRequest) {
        return this.stockService.addStock(stockRequest);
    }

    @DeleteMapping("/delete/{id}")
    public void removeStock(@PathVariable Long id) {
        this.stockService.removeStock(id);
    }

}
