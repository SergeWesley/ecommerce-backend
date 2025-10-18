package fr.univlille.sra1.groupeD.referencement_services.application.service;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import fr.univlille.sra1.groupeD.referencement_services.application.mapper.OrderMapper;
import fr.univlille.sra1.groupeD.referencement_services.application.mapper.ProductMapper;
import fr.univlille.sra1.groupeD.referencement_services.application.mapper.StockMapper;
import fr.univlille.sra1.groupeD.referencement_services.application.port.CategoryRepository;
import fr.univlille.sra1.groupeD.referencement_services.application.port.OrderLineRepository;
import fr.univlille.sra1.groupeD.referencement_services.application.port.OrderRepository;
import fr.univlille.sra1.groupeD.referencement_services.application.port.ProductRepository;
import fr.univlille.sra1.groupeD.referencement_services.application.port.StockRepository;
import fr.univlille.sra1.groupeD.referencement_services.domain.service.OrderDomainService;
import fr.univlille.sra1.groupeD.referencement_services.domain.service.ProductDomainService;
import fr.univlille.sra1.groupeD.referencement_services.domain.service.StockDomainService;

@Configuration
public class ServiceConfig {

    @Bean
    public OrderService orderService(
            ProductRepository pr,
            OrderLineRepository olr,
            OrderRepository or,
            OrderMapper om,
            StockMapper sm,
            ProductMapper pm,
            OrderDomainService ods) {
        return new OrderService(pr, olr, or, om, sm, pm, ods);
    }

    @Bean
    public ProductService productService(ProductMapper pm, 
            ProductRepository pr,
            CategoryRepository cr,
            ProductDomainService productDomainService) {
        return new ProductService(pm, pr, cr, productDomainService);
    }

    @Bean
    public StockService stockService(StockMapper sm, 
            ProductMapper pm,
            StockRepository sr, 
            ProductRepository pr,
            StockDomainService stockDomainService) {
        return new StockService(sm, pm, sr, pr, stockDomainService);
    }
}
