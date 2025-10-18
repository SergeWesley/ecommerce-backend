package fr.univlille.sra1.groupeD.referencement_services.application.service;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Objects;

import org.springframework.stereotype.Service;

import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.OrderRequest;
import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.response.OrderResponse;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.OrderEntity;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.OrderLineEntity;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.OrderLineId;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.ProductEntity;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.ProductType;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.StockEntity;
import fr.univlille.sra1.groupeD.referencement_services.application.mapper.OrderMapper;
import fr.univlille.sra1.groupeD.referencement_services.application.port.OrderRepository;
import fr.univlille.sra1.groupeD.referencement_services.application.port.ProductRepository;
import fr.univlille.sra1.groupeD.referencement_services.application.port.StockRepository;
import fr.univlille.sra1.groupeD.referencement_services.domain.model.OrderLine;
import fr.univlille.sra1.groupeD.referencement_services.domain.model.Product;
import fr.univlille.sra1.groupeD.referencement_services.domain.service.OrderDomainService;
import fr.univlille.sra1.groupeD.referencement_services.exception.EntityNotFoundException;

@Service
public class OrderService {

    private final ProductRepository productRepository;
    private final StockRepository stockRepository;
    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;
    private final OrderDomainService orderDomainService;

    public OrderService(ProductRepository productRepository, StockRepository stockRepository, OrderRepository orderRepository, OrderMapper orderMapper, OrderDomainService orderDomainService) {
        this.productRepository = productRepository;
        this.stockRepository = stockRepository;
		this.orderRepository = orderRepository;
		this.orderMapper = orderMapper;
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
		orderEntity.getOrderLines()
		.forEach(ole -> {
			ole.setOrder(orderEntity);
			ole.setOrderId(new OrderLineId());
			ole.getOrderId().setProductRef(ole.getProductRef());
			ole.setIsReturned(false);
			ole.setWithdrawalDateLimit(Date.from(LocalDate.now().plusDays(7).atStartOfDay(ZoneId.systemDefault()).toInstant()));
			});;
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
    

//    public boolean validateAndApplyOrder(List<OrderLine> orderLines) {
//        Objects.requireNonNull(orderLines, "orderLines must not be null");
//
//        for (OrderLine line : orderLines) {
//            Product prod = line.getProduct();
//            if (prod == null || prod.getReference() == null) {
//                throw new IllegalArgumentException("Each line must include product with reference");
//            }
//            ProductEntity entity = productRepository.findByReference(prod.getReference());
//
//            // Check available qty according to rules
//            int requested = line.getQty();
//            int available = availableQtyForClient(entity);
//            if (requested > available) {
//                return false;
//            }
//
//            consumeFromStock(entity, requested);
//            productRepository.save(entity);
//        }
//
//        return true;
//    }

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

    private int availableQtyForClient(ProductEntity product) {
        Date fiveDaysFromNow = Date.from(LocalDate.now().plusDays(5).atStartOfDay(ZoneId.systemDefault()).toInstant());
        int total = 0;
        if (product.getStock() == null) return 0;
        for (StockEntity se : product.getStock()) {
            if (se.getQty() <= 0) continue;
            if (product.getType() == ProductType.PERISHABLE) {
                Date exp = se.getExpirationDate();
                if (exp != null && exp.after(fiveDaysFromNow)) {
                    total += se.getQty();
                }
            } else {
                total += se.getQty();
            }
        }
        return total;
    }

    private void consumeFromStock(ProductEntity product, int qty) {
        if (qty <= 0) return;
        List<StockEntity> stocks = new ArrayList<>(product.getStock());
        // Sort: perishables by earliest expiration first; classics arbitrary
        stocks.sort(Comparator.comparing((StockEntity s) -> {
            Date d = s.getExpirationDate();
            return d == null ? new Date(Long.MAX_VALUE) : d;
        }));

        int remaining = qty;
        List<StockEntity> toRemove = new ArrayList<>();
        for (StockEntity se : stocks) {
            if (remaining == 0) break;
            if (se.getQty() <= 0) continue;
            int take = Math.min(remaining, se.getQty());
            se.setQty(se.getQty() - take);
            remaining -= take;
            if (se.getQty() == 0) {
                toRemove.add(se);
            }
        }
        product.getStock().removeAll(toRemove);
        if (remaining > 0) {
            throw new EntityNotFoundException("Insufficient stock while consuming");
        }
    }

    private void restock(ProductEntity product, int qty, Date expiration, String reason) {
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
}
