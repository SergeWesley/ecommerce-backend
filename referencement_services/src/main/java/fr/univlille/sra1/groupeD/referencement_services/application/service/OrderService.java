package fr.univlille.sra1.groupeD.referencement_services.application.service;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.tngtech.archunit.thirdparty.com.google.common.base.Optional;

import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.OrderRequest;
import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.response.OrderResponse;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.OrderEntity;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.OrderLineEntity;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.OrderLineId;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.ProductEntity;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.ProductType;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.StockEntity;
import fr.univlille.sra1.groupeD.referencement_services.application.mapper.OrderMapper;
import fr.univlille.sra1.groupeD.referencement_services.application.mapper.ProductMapper;
import fr.univlille.sra1.groupeD.referencement_services.application.mapper.StockMapper;
import fr.univlille.sra1.groupeD.referencement_services.application.port.OrderRepository;
import fr.univlille.sra1.groupeD.referencement_services.application.port.ProductRepository;
import fr.univlille.sra1.groupeD.referencement_services.application.port.StockRepository;
import fr.univlille.sra1.groupeD.referencement_services.domain.model.OrderLine;
import fr.univlille.sra1.groupeD.referencement_services.domain.model.Product;
import fr.univlille.sra1.groupeD.referencement_services.domain.model.Stock;
import fr.univlille.sra1.groupeD.referencement_services.domain.service.OrderDomainService;
import fr.univlille.sra1.groupeD.referencement_services.exception.EntityNotFoundException;

@Service
public class OrderService {

    private final ProductRepository productRepository;
    private final StockRepository stockRepository;
    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;
    private final StockMapper stockMapper;
    private final ProductMapper productMapper;
    private final OrderDomainService orderDomainService;

    public OrderService(ProductRepository productRepository, 
    		StockRepository stockRepository, 
    		OrderRepository orderRepository, 
    		OrderMapper orderMapper, 
    		StockMapper stockMapper, 
    		ProductMapper productMapper,
    		OrderDomainService orderDomainService
    		) {
        this.productRepository = productRepository;
        this.stockRepository = stockRepository;
		this.orderRepository = orderRepository;
		this.orderMapper = orderMapper;
		this.stockMapper = stockMapper;
		this.productMapper = productMapper;
		this.orderDomainService = orderDomainService;
		
    }
    
    public OrderResponse get(Long id) {
    	return this.orderMapper.toResponse(this.orderRepository.findById(id));
    }
    
    /**
     * Verify if for each quantity product requested, there is enough stock.
     * If true, so save the orderRequest and return true,otherwise return false
     * @param orderRequest
     * @return
     */
	public boolean add(OrderRequest orderRequest) {
		OrderEntity orderEntity = this.orderMapper.toEntity(orderRequest);
		System.out.println("Request body: " + orderRequest.orderLines);
		if (!this.verifyStock(orderEntity.getOrderLines())) return false;
		this.orderRepository.configureOrderEntity(orderEntity);
		this.orderRepository.save(orderEntity);
		return true;
	}
	
	public boolean validOrder(Long id) {
		OrderEntity orderEntity = this.orderRepository.findById(id);
		if (!this.verifyStock(orderEntity.getOrderLines()) || orderEntity.isValidated()) return false;
		for (OrderLineEntity orderLineEntity : orderEntity.getOrderLines()) {
			ProductEntity productEntity = this.productRepository.findByReference(orderLineEntity.getProductRef());
			this.consumeFromStock(productEntity, orderLineEntity.getQty());
			this.productRepository.save(productEntity);
		}
		orderEntity.setValidated(true);
		this.orderRepository.save(orderEntity);
		return true;
	}
	
	/**
	 * Verify for each product in order lines the product exist by its reference.
	 * Then verify if there is enough stock for the quantity requested of each product.
	 * @param orderLineEntities
	 * @return
	 */
	public boolean verifyStock(List<OrderLineEntity> orderLineEntities) {
		for (OrderLineEntity orderLineEntity : orderLineEntities) {
			this.productRepository.findByReference(orderLineEntity.getProductRef());
			if (!this.productRepository.hasEnoughStockForRequestedQty(
					orderLineEntity.getProductRef(), 
					orderLineEntity.getQty())) return false;
		}
		return true;
	}

    public void processReturns(List<fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.OrderAdjustmentRequest> adjustments) {
        Date now = new Date();
        for (var adj : adjustments) {
            ProductEntity entity = productRepository.findByReference(adj.productReference);
            if (adj.action == fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.OrderAdjustmentRequest.Action.REFUSED) {
                if (entity.getType() == ProductType.PERISHABLE) {
                    // Destroy: do nothing
                    continue;
                }
                restock(entity, adj.qty, null, "REFUSED");
                productRepository.save(entity);
            } else if (adj.action == fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.OrderAdjustmentRequest.Action.RETURNED) {
                if (adj.withdrawalDate == null) continue;
                long diffMs = now.getTime() - adj.withdrawalDate.getTime();
                long sevenDaysMs = 7L * 24 * 60 * 60 * 1000;
                if (diffMs > sevenDaysMs) {
                    continue; // return window elapsed
                }
                // Restock; expiration unknown from request -> keep null. Returned lot won't be visible for perishable in search filter.
                restock(entity, adj.qty, null, "RETURNED");
                productRepository.save(entity);
            }
        }
    }

    public void restock(ProductEntity product, int qty, Date expiration, String reason) {
        if (qty <= 0) return;
        StockEntity entity = StockEntity.builder()
                .qty(qty)
                .expirationDate(expiration)
                .lot("RET-" + product.getReference() + "-" + reason + "-" + System.currentTimeMillis())
                .build();
        entity.setProduct(product);
        if (product.getStock() == null) {
            product.setStock(new ArrayList<>());
        }
        product.getStock().add(entity);
    }
    
    /**
     * Consumes the requested quantity of a product from its associated stock entries.
     * It modifies the quantities based on stock expiration (FEFO: First-Expire, First-Out),
     * synchronizes changes back to the JPA entities, and removes depleted entries.
     *
     * @param product The product whose stock should be consumed.
     * @param qty The quantity to consume.
     * @throws EntityNotFoundException if the quantity to consume exceeds the available stock.
     */
    public void consumeFromStock(ProductEntity product, int qty) {
        if (qty <= 0) return;

        List<Stock> stockDomainList = this.stockMapper.stockEntityToStockDomain(product.getStock());
        List<Stock> sortedDomainStocks = this.orderDomainService.sortStocksByExpiration(stockDomainList);
        int remainingQty = this.orderDomainService.consumeQuantityFromStocks(sortedDomainStocks, qty);
        for (Stock modifiedStock : sortedDomainStocks) {
            StockEntity entity = product.getStock().stream()
                .filter(se -> se.getLot().equals(modifiedStock.getLot()))
                .findFirst()
                .orElseThrow(() -> new EntityNotFoundException("StockEntity not found for lot: " + modifiedStock.getLot()));

            entity.setQty(modifiedStock.getQty());
        }
        product.getStock().removeIf(stock -> stock.getQty() == 0);
        if (remainingQty > 0) {
            throw new EntityNotFoundException("Insufficient stock while consuming");
        }
    }


}
