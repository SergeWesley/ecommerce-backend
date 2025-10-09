package fr.univlille.sra1.groupeD.promotion_services.infra.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import fr.univlille.sra1.groupeD.promotion_services.domain.port.external.ProductServicePort;

@Component
public class ProductServiceClient implements ProductServicePort {

    private final WebClient webClient;

    public ProductServiceClient(@Value("${product.service.base-url}") String productServiceBaseUrl) {
        this.webClient = WebClient.builder()
            .baseUrl(productServiceBaseUrl)
            .build();
    }

    @Override
    public boolean existsByReference(Long productReference) {
        return false;
        // Boolean exists = webClient.get()
        //     .uri("/products/exists/{reference}", productReference)
        //     .retrieve()
        //     .bodyToMono(Boolean.class)
        //     .block();

        // return Boolean.TRUE.equals(exists);
    }
}
