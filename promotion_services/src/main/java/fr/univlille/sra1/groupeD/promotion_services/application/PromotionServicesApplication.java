package fr.univlille.sra1.groupeD.promotion_services.application;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = "fr.univlille.sra1.groupeD.promotion_services")
@EntityScan("fr.univlille.sra1.groupeD.promotion_services.adapter.repository.entity")
@EnableJpaRepositories(basePackages = "fr.univlille.sra1.groupeD.promotion_services")
public class PromotionServicesApplication {

	public static void main(String[] args) {
		SpringApplication.run(PromotionServicesApplication.class, args);
	}
}
