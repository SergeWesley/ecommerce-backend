package fr.univlille.sra1.groupeD.promotion_services.application;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan("fr.univlille.sra1.groupeD.promotion_services.domain.model")
@EnableJpaRepositories(basePackages = "fr.univlille.sra1.groupeD.promotion_services.infra.adapters.repository")
public class PromotionServicesApplication {

	public static void main(String[] args) {
		SpringApplication.run(PromotionServicesApplication.class, args);
	}
}
