package fr.univlille.sra1.groupeD.referencement_services.application.service;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ServiceConfig {

    @Bean
    public OrderService orderService() {
        return new OrderService();
    }

    @Bean
    public ProductService productService() {
        return new ProductService();
    }

    @Bean
    public StockService stockService() {
        return new StockService();
    }
}
