package fr.univlille.sra1.groupeD.referencement_services.application.service;

import java.util.List;

import org.springframework.stereotype.Service;

import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.StockRequest;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.ProductEntity;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.StockEntity;
import fr.univlille.sra1.groupeD.referencement_services.application.mapper.ProductMapper;
import fr.univlille.sra1.groupeD.referencement_services.application.mapper.StockMapper;
import fr.univlille.sra1.groupeD.referencement_services.application.port.ProductRepository;
import fr.univlille.sra1.groupeD.referencement_services.application.port.StockRepository;
import fr.univlille.sra1.groupeD.referencement_services.domain.model.Product;
import fr.univlille.sra1.groupeD.referencement_services.domain.model.Stock;
import fr.univlille.sra1.groupeD.referencement_services.domain.model.Type;
import fr.univlille.sra1.groupeD.referencement_services.domain.service.StockDomainService;

@Service
public class StockService {
	private final StockMapper sm;
	private final ProductMapper pm;		
	private final StockRepository sr;
	private final ProductRepository pr;
	private final StockDomainService stockDomainService;
		
	public StockService(StockMapper sm, 
			ProductMapper pm,
			StockRepository sr, 
			ProductRepository pr,
            StockDomainService stockDomainService) {
			this.sm = sm;
			this.pm = pm;
			this.sr = sr;
			this.pr = pr;
			this.stockDomainService = stockDomainService;
	}
	public Stock getStock(Long id) {
		return this.sm.toDomain(this.sr.findById(id));
	}
	
	/**
	 * Find the product corresponding to the stock then 
	 * if the product has a stock similar to the stock request exist, so
	 * the methode update the existing stock.
	 * Otherwise, it add the new stock in the product stock list and in the stock base  
	 * @param stock
	 * @return
	 */
	public Stock updateStock(StockRequest stock) {
		Product product = this.pm.toDomain(this.pr.findByReference(stock.productReference));
		if (product.getType() == Type.Classic && stock.updateExpirationDate) {
			throw new IllegalArgumentException("An Expiration date update found for a product not perishable.");
		}
		List<Stock> stocks = product.getStock();
		Stock existingStock = this.stockDomainService.getExistingStock(stocks, stock.lot);
		if (existingStock != null) {
			this.stockDomainService.updateExistingStock(existingStock, stock.expirationDate, stock.qty, stock.updateExpirationDate);
		}
		else {
			existingStock = new Stock(product.getReference(), product.getName(), stock.qty, stock.expirationDate, stock.lot);
			stocks.add(existingStock);
		}
		this.pr.save(this.pm.toEntity(product));
		return existingStock;
	}

	/**
	 * Find the stock by his id and removes stock from its product to remove stock by 
	 * Cascade.
	 * @param id
	 */
	public void removeStock(Long id) {
		StockEntity stock = this.sr.findById(id);
		ProductEntity product = this.pr.findByReference(stock.getProductReference());
		product.getStock().remove(stock);
		this.pr.save(product);
	}

}
