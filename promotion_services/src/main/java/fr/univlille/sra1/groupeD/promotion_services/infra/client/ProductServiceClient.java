package fr.univlille.sra1.groupeD.promotion_services.infra.client;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import fr.univlille.sra1.groupeD.promotion_services.application.mapper.ProductResponseMapper;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.Product;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.external.ProductServicePort;
import fr.univlille.sra1.groupeD.promotion_services.infra.dto.response.ProductResponseDto;

@Component
public class ProductServiceClient implements ProductServicePort {

    private final WebClient webClient;
   
    @Autowired
    private ProductResponseMapper productResponseMapper;

    public ProductServiceClient(@Value("${product.service.base-url}") String productServiceBaseUrl) {
        this.webClient = WebClient.builder()
            .baseUrl(productServiceBaseUrl)
            .build();
    }

    @Override
    public boolean existsByReference(Long productReference) {
        return true;
        // Boolean exists = webClient.get()
        //     .uri("/products/exists/{reference}", productReference)
        //     .retrieve()
        //     .bodyToMono(Boolean.class)
        //     .block();

        // return Boolean.TRUE.equals(exists);
    }

    @Override
    public List<Product> getProductsByPromotionId(Long promotionId) {

        return List.of();

        // List<ProductResponseDto> responseDtos = webClient.get()
        //     .uri("/produits?promotionId={id}", promotionId)
        //     .retrieve()
        //     .bodyToFlux(ProductResponseDto.class)
        //     .collectList()
        //     .block();

        // return responseDtos.stream()
        //     .map(productResponseMapper::toDomain)
        //     .toList();
        
    }
}
