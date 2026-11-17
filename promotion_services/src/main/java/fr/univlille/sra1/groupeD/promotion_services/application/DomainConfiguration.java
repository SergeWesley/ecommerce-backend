package fr.univlille.sra1.groupeD.promotion_services.application;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import fr.univlille.sra1.groupeD.promotion_services.domain.service.CartPricingDomainService;

@Configuration
public class DomainConfiguration {

    @Bean
    public CartPricingDomainService cartPricingDomainService() {
        return new CartPricingDomainService();
    }
}

