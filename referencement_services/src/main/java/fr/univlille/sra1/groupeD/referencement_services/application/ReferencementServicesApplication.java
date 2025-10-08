package fr.univlille.sra1.groupeD.referencement_services.application;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

// Scan EVERYTHING under the root package
@SpringBootApplication(scanBasePackages = "fr.univlille.sra1.groupeD.referencement_services")
@EntityScan(basePackages = "fr.univlille.sra1.groupeD.referencement_services")          // pick up @Entity classes
@EnableJpaRepositories(basePackages = "fr.univlille.sra1.groupeD.referencement_services") // future Spring Data repos
public class ReferencementServicesApplication {
    public static void main(String[] args) {
        SpringApplication.run(ReferencementServicesApplication.class, args);
    }
}
