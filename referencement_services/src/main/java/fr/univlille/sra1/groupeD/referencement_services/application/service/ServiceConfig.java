package fr.univlille.sra1.groupeD.referencement_services.application.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import fr.univlille.sra1.groupeD.referencement_services.application.mapper.ProductMapper;
import fr.univlille.sra1.groupeD.referencement_services.application.mapper.StockMapper;
import fr.univlille.sra1.groupeD.referencement_services.application.port.CategoryRepository;
import fr.univlille.sra1.groupeD.referencement_services.application.port.ProductRepository;
import fr.univlille.sra1.groupeD.referencement_services.application.port.StockRepository;
import fr.univlille.sra1.groupeD.referencement_services.domain.service.ProductDomainService;
import fr.univlille.sra1.groupeD.referencement_services.domain.service.StockDomainService;

@Configuration
public class ServiceConfig {

    @Bean
    public OrderService orderService(
            @Qualifier("productRepositoryImpl") ProductRepository pr,
            @Qualifier("stockRepositoryImpl") StockRepository sr) {
        return new OrderService(pr, sr);
    }

    @Bean
    public ProductService productService(ProductMapper pm, 
    		@Qualifier("productRepositoryImpl") ProductRepository pr,
    		@Qualifier("categoryRepositoryImpl") CategoryRepository cr,
    		ProductDomainService productDomainService) {
        return new ProductService(pm, pr, cr, productDomainService);
    }

    @Bean
    public StockService stockService(StockMapper sm, 
    		ProductMapper pm,
    		@Qualifier("stockRepositoryImpl") StockRepository sr, 
            @Qualifier("productRepositoryImpl") ProductRepository pr,
            StockDomainService stockDomainService) {
        return new StockService(sm, pm, sr, pr, stockDomainService);
    }
}
