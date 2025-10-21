package fr.univlille.sra1.groupeD.referencement_services.application.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.StockRequest;
import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.UpdateStockRequest;
import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.response.StockResponse;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.ProductEntity;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.StockEntity;
import fr.univlille.sra1.groupeD.referencement_services.application.mapper.ProductMapper;
import fr.univlille.sra1.groupeD.referencement_services.application.mapper.StockMapper;
import fr.univlille.sra1.groupeD.referencement_services.application.port.ProductRepository;
import fr.univlille.sra1.groupeD.referencement_services.application.port.StockRepository;
import fr.univlille.sra1.groupeD.referencement_services.domain.model.Product;
import fr.univlille.sra1.groupeD.referencement_services.domain.model.Stock;
import fr.univlille.sra1.groupeD.referencement_services.domain.service.StockDomainService;
import jakarta.transaction.Transactional;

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
	
	/**
	 * get the stock from database by its id.
	 * @param id
	 * @return a StockResponse with the name and reference of the target product
	 */
	public StockResponse getStock(Long id) {
		return this.sm.toResponse(this.sr.findById(id));
	}
	
	/**
	 * Find the product corresponding to the stock then 
	 * if the product has a stock similar to the stock request exist, so
	 * the methode update the existing stock.
	 * Otherwise, it add the new stock in the product stock list and in the stock base  
	 * @param stock
	 * @return
	 */
	@Transactional
	public StockResponse updateStock(UpdateStockRequest request) {
		ProductEntity productEntity = this.pr.findByReference(request.productReference);
        Product product = this.pm.toDomainWithStock(productEntity, this.sm);
        Stock newStock = this.sm.toDomain(request);
        newStock.setProduct(product);
        this.stockDomainService.updateStock(product, newStock, request.updateExpirationDate, request.isReduce);
        
        Map<String, StockEntity> existingStocksByLot = productEntity.getStock().stream()
                .collect(Collectors.toMap(StockEntity::getLot, s -> s));

        List<StockEntity> updatedEntities = new ArrayList<>();
        
        updateStockEntityFromProduct(productEntity, product, existingStocksByLot, updatedEntities);

        productEntity.getStock().clear();
        productEntity.getStock().addAll(updatedEntities);
        this.pr.save(productEntity);
        return this.sm.toResponse(newStock);
	}

	/**
	 * @param productEntity
	 * @param product
	 * @param existingStocksByLot
	 * @param updatedEntities
	 */
	public void updateStockEntityFromProduct(ProductEntity productEntity, Product product,
			Map<String, StockEntity> existingStocksByLot, List<StockEntity> updatedEntities) {
		for (Stock stock : product.getStock()) {
            StockEntity entity;

            if (existingStocksByLot.containsKey(stock.getLot())) {
                entity = existingStocksByLot.get(stock.getLot());
                entity.setQty(stock.getQty());
                entity.setExpirationDate(stock.getExpirationDate());
            } else {
                entity = this.sm.toEntity(stock);
                entity.setProduct(productEntity);
            }

            updatedEntities.add(entity);
        }
	}

	/**
	 * Find the stock by his id and removes stock from its product to remove stock by 
	 * Cascade.
	 * @param id
	 */
	public void removeStock(Long id) {
		StockEntity stock = this.sr.findById(id);
		ProductEntity product = this.pr.findByReference(stock.getProduct().getReference());
		product.getStock().remove(stock);
		this.pr.save(product);
	}

	/**
	 * get stocks with the stock repository, filter stocks for expired stocks with the stock domain service by mapping entities response 
	 * then return the filterd stocks by mapping.
	 * @return
	 */
	public List<StockResponse> getExpiredStock() {
		List<Stock> stocks = this.sm.toDomainList(this.sm.stockEntitytoResponseList(this.sr.findAll()));
		List<Stock> filteredExpiredStocks = this.stockDomainService.getFilteredExpiredStocks(stocks);
		return this.sm.stockDomaintoResponseList(filteredExpiredStocks);
	}

	public void removeStockByLot(String lot) {
		this.sr.deleteByLot(lot);
	}

	/**
	 * add a stock in the product stocks list 
	 * @param request
	 * @return
	 */
	public StockResponse add(StockRequest request) {
		ProductEntity productEntity = this.pr.findByReference(request.productReference);
		StockEntity stockEntity = this.sm.toEntity(request);
		stockEntity.setProduct(productEntity);
		productEntity.getStock().add(stockEntity);
        this.pr.save(productEntity);
        
        return this.sm.toResponse(stockEntity);
	}

}

