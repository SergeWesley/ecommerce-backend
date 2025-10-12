package fr.univlille.sra1.groupeD.referencement_services.adapter.repository;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import fr.univlille.sra1.groupeD.referencement_services.application.port.ProductRepository;
import fr.univlille.sra1.groupeD.referencement_services.application.port.StockRepository;

@Configuration
public class RepositoryConfig {
	
	@Bean 
	public ProductRepository productRepository() {
		return new ProductRepositoryImpl();
	}
	
	@Bean 
	public StockRepository stockRepository() {
		return new StockRepositoryImpl();
	}

}
