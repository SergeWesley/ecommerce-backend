package fr.univlille.sra1.groupeD.referencement_services.application;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import fr.univlille.sra1.groupeD.referencement_services.domain.service.OrderService;
import fr.univlille.sra1.groupeD.referencement_services.domain.service.ProductService;
import fr.univlille.sra1.groupeD.referencement_services.domain.service.StockService;

@Configuration
public class DomainConfiguration {
	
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
