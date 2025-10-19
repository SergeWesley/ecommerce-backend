package fr.univlille.sra1.groupeD.referencement_services.application;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import fr.univlille.sra1.groupeD.referencement_services.domain.service.OrderDomainService;
import fr.univlille.sra1.groupeD.referencement_services.domain.service.ProductDomainService;
import fr.univlille.sra1.groupeD.referencement_services.domain.service.StockDomainService;

@Configuration
public class DomainConfiguration {
	
	@Bean 
	public ProductDomainService productDomainService() {
		return new ProductDomainService();
	}
	
	@Bean 
	public StockDomainService stockDomainService() {
		return new StockDomainService();
	}
	
	@Bean
	public OrderDomainService orderDomainService() {
		return new OrderDomainService();
	}

}
