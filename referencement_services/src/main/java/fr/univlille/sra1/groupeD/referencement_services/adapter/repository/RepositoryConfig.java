package fr.univlille.sra1.groupeD.referencement_services.adapter.repository;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.jpaRepository.CategoryJPARepository;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.jpaRepository.ProductJPARepository;
import fr.univlille.sra1.groupeD.referencement_services.adapter.repository.jpaRepository.StockJPARepository;
import fr.univlille.sra1.groupeD.referencement_services.application.port.ProductRepository;
import fr.univlille.sra1.groupeD.referencement_services.application.port.StockRepository;

@Configuration
public class RepositoryConfig {
	
	@Bean 
	public ProductRepository productRepository(ProductJPARepository jpaRepo) {
		return new ProductRepositoryImpl(jpaRepo);
	}
	
	@Bean 
	public StockRepository stockRepository(StockJPARepository jpaRepo) {
		return new StockRepositoryImpl(jpaRepo);
	}
	
	@Bean 
	public CategoryRepositoryImpl categoryRepository(CategoryJPARepository  jpaRepo) {
		return new CategoryRepositoryImpl(jpaRepo);
	}

}
