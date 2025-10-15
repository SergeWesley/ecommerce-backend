package fr.univlille.sra1.groupeD.referencement_services.adapter.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.StockRequest;
import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.response.StockResponse;
import fr.univlille.sra1.groupeD.referencement_services.application.service.StockService;
<<<<<<< HEAD
import fr.univlille.sra1.groupeD.referencement_services.domain.model.Stock;
import org.springframework.web.bind.annotation.RequestBody;
=======
>>>>>>> origin/develop

@RestController
@RequestMapping("/api/stock")
public class StockController {
	
	private StockService stockService;
	
	public StockController(StockService stockService) {
		this.stockService = stockService;
	}
	
	@GetMapping("/{id}")
	public StockResponse getStock(@PathVariable Long id) {
		return this.stockService.getStock(id);
	}
	
	@GetMapping("/expired")
	public List<StockResponse> getExpiredStock() {
		return this.stockService.getExpiredStock();
	}
	
	@PostMapping("/update") 
	public StockResponse updateStock(@RequestBody StockRequest stockRequest) {
		return this.stockService.updateStock(stockRequest);
	}
	
	@DeleteMapping("/delete/id/{id}")
	public void removeStock(@PathVariable Long id) {
		this.stockService.removeStock(id);
	}
	
	@DeleteMapping("delete/lot/{lot}")
	public void removeStockByLot(@PathVariable String lot) {
		this.stockService.removeStockByLot(lot);
	}

}
