package fr.univlille.sra1.groupeD.promotion_services.infra.client;

import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Optional;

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
    public boolean existsByReference(String productReference) {
        Boolean exists = webClient.get()
        .uri("product/exists/reference/{reference}", productReference)
        .retrieve()
        .bodyToMono(Boolean.class)
        .block();

        return Boolean.TRUE.equals(exists);
    }

    @Override
    public List<Product> getProductsByPromotionId(Long promotionId) {
        try {
            List<ProductResponseDto> responseDtos = webClient.get()
            .uri("/produits?promotionId={id}", promotionId)
            .retrieve()
            .bodyToFlux(ProductResponseDto.class)
            .collectList()
            .block();

            if (responseDtos == null) {
                return Collections.emptyList();
            }

            return responseDtos.stream()
                .map(productResponseMapper::toDomain)
                .toList();
        } catch (Exception e) {
            return Collections.emptyList();
        }
    }

    @Override
    public List<Product> getProductsByCriteria(List<String> categories, List<String> brands, boolean nearExpiration) {
        String categoriesParam = (categories != null && !categories.isEmpty()) ? String.join(",", categories) : null;
        String brandsParam = (brands != null && !brands.isEmpty()) ? String.join(",", brands) : null;

        return webClient.get()
            .uri(uriBuilder -> uriBuilder
                .path("/products")
                .queryParamIfPresent("categories", Optional.ofNullable(categoriesParam))
                .queryParamIfPresent("brands", Optional.ofNullable(brandsParam))
                .queryParam("nearExpiration", nearExpiration)
                .build()
            )
            .retrieve()
            .bodyToFlux(ProductResponseDto.class)
            .map(productResponseMapper::toDomain)
            .collectList()
            .block();
    }
}
