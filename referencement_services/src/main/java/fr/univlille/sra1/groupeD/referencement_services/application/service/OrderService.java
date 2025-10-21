package fr.univlille.sra1.groupeD.referencement_services.application.service;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.OrderRequest;
import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.request.RefusedProductRequest;
import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.response.OrderResponse;
import fr.univlille.sra1.groupeD.referencement_services.adapter.controller.response.RefusedProductResponse;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.OrderEntity;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.OrderLineEntity;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.OrderLineId;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.ProductEntity;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.ProductType;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.entity.StockEntity;
import fr.univlille.sra1.groupeD.referencement_services.application.mapper.OrderMapper;
import fr.univlille.sra1.groupeD.referencement_services.application.mapper.ProductMapper;
import fr.univlille.sra1.groupeD.referencement_services.application.mapper.StockMapper;
import fr.univlille.sra1.groupeD.referencement_services.application.port.OrderLineRepository;
import fr.univlille.sra1.groupeD.referencement_services.application.port.OrderRepository;
import fr.univlille.sra1.groupeD.referencement_services.application.port.ProductRepository;
import fr.univlille.sra1.groupeD.referencement_services.domain.model.Stock;
import fr.univlille.sra1.groupeD.referencement_services.domain.service.OrderDomainService;
import fr.univlille.sra1.groupeD.referencement_services.exception.EntityNotFoundException;
import jakarta.transaction.Transactional;

@Service
public class OrderService {

    private final ProductRepository productRepository;
    private final OrderLineRepository orderLineRepository;
    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;
    private final StockMapper stockMapper;
    private final ProductMapper productMapper;
    private final OrderDomainService orderDomainService;

    public OrderService(ProductRepository productRepository,
            OrderLineRepository orderLineRepository,
            OrderRepository orderRepository,
            OrderMapper orderMapper,
            StockMapper stockMapper,
            ProductMapper productMapper,
            OrderDomainService orderDomainService
    ) {
        this.productRepository = productRepository;
        this.orderLineRepository = orderLineRepository;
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
     * Verify if for each quantity product requested, there is enough stock. If
     * true, so save the orderRequest and return true,otherwise return false
     *
     * @param orderRequest
     * @return
     */
    public boolean add(OrderRequest orderRequest) {
        OrderEntity orderEntity = this.orderMapper.toEntity(orderRequest);
        System.out.println("Request body: " + orderRequest.orderLines);
        if (!this.verifyStock(orderEntity.getOrderLines())) {
            return false;
        }
        this.orderRepository.configureOrderEntity(orderEntity);
        this.orderRepository.save(orderEntity);
        return true;
    }

    /**
     * If stocks are insufficient or the order is already validated -> return
     * false If enough stocks and order isn't validated -> For each product
     * consume stocks.
     *
     * @param id
     * @return true if stocks are consummed correctly
     */
    @Transactional
    public boolean validOrder(Long id) {
        OrderEntity orderEntity = this.orderRepository.findById(id);
        if (!this.verifyStock(orderEntity.getOrderLines()) || orderEntity.isValidated()) {
            return false;
        }
        for (OrderLineEntity orderLineEntity : orderEntity.getOrderLines()) {
            ProductEntity productEntity = this.productRepository.findByReference(orderLineEntity.getProductRef());
            this.consumeFromStock(productEntity, orderLineEntity.getQty());
            orderLineEntity.setWithdrawalDateLimit(Date.from(LocalDate.now().plusDays(7).atStartOfDay(ZoneId.systemDefault()).toInstant()));
            this.productRepository.save(productEntity);
        }
        orderEntity.setValidated(true);
        this.orderRepository.save(orderEntity);
        return true;
    }

    /**
     * Verify for each product in order lines the product exist by its
     * reference. Then verify if there is enough stock for the quantity
     * requested of each product.
     *
     * @param orderLineEntities
     * @return
     */
    public boolean verifyStock(List<OrderLineEntity> orderLineEntities) {
        for (OrderLineEntity orderLineEntity : orderLineEntities) {
            this.productRepository.findByReference(orderLineEntity.getProductRef());
            if (!this.productRepository.hasEnoughStockForRequestedQty(
                    orderLineEntity.getProductRef(),
                    orderLineEntity.getQty())) {
                return false;
            }
        }
        return true;
    }

    @Transactional
    public List<RefusedProductResponse> processReturns(List<RefusedProductRequest> refusedProductRequests) {
        List<RefusedProductResponse> refusedProductResponses = new ArrayList<>();
        for (RefusedProductRequest refusedProduct : refusedProductRequests) {
            OrderLineEntity orderLineEntity = this.orderLineRepository.findById(new OrderLineId(refusedProduct.numero, refusedProduct.productRef));
            ProductEntity productEntity = productRepository.findByReference(refusedProduct.productRef);
            if (orderLineEntity.getWithdrawalDateLimit() == null) {
                continue;
            }
            if (!this.orderDomainService.hasTheWithdrawalDateLimitBeenPassed(orderLineEntity.getWithdrawalDateLimit())) {
                if (productEntity.getType() != ProductType.PERISHABLE) {
                    restock(productEntity, refusedProduct.qty);
                    this.productRepository.save(productEntity);
                };
            } else {
                refusedProductResponses.add(new RefusedProductResponse(refusedProduct.productRef, refusedProduct.qty));
            }
        }
        return refusedProductResponses;
    }

    public void restock(ProductEntity product, int qty) {
        if (qty <= 0) {
            return;
        }
        StockEntity entity = StockEntity.builder()
                .qty(qty)
                .expirationDate(null)
                .lot("RET-" + product.getReference() + "-" + System.currentTimeMillis())
                .build();
        entity.setProduct(product);
        if (product.getStock() == null) {
            product.setStock(new ArrayList<>());
        }
        product.getStock().add(entity);
    }

    /**
     * Consumes the requested quantity of a product from its associated stock
     * entries. It modifies the quantities based on stock expiration (FEFO:
     * First-Expire, First-Out), synchronizes changes back to the JPA entities,
     * and removes depleted entries.
     *
     * @param product The product whose stock should be consumed.
     * @param qty The quantity to consume.
     * @throws EntityNotFoundException if the quantity to consume exceeds the
     * available stock.
     */
    public void consumeFromStock(ProductEntity product, int qty) {
        if (qty <= 0) {
            return;
        }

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
