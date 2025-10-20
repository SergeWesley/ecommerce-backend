package fr.univlille.sra1.groupeD.promotion_services.infra.client;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Product;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.external.ProductServicePort;
import fr.univlille.sra1.groupeD.promotion_services.infra.client.dto.ProductSearchResponseDto;
import fr.univlille.sra1.groupeD.promotion_services.infra.client.dto.RestResponsePage;
import fr.univlille.sra1.groupeD.promotion_services.infra.client.mapper.SearchDtoMapper;

@Component
public class ProductServiceClient implements ProductServicePort {

    private final WebClient webClient;
   
    @Autowired
    private SearchDtoMapper mapper;

    public ProductServiceClient(@Value("${product.service.base-url}") String productServiceBaseUrl) {
        this.webClient = WebClient.builder()
            .baseUrl(productServiceBaseUrl)
            .build();
    }

    @Override
    public boolean existsByReference(String productReference) {
        Boolean exists = webClient.get()
        .uri("/api/product/exists/reference/{reference}", productReference)
        .retrieve()
        .bodyToMono(Boolean.class)
        .block();

        return Boolean.TRUE.equals(exists);
    }


    @Override
    public List<Product> getProductsByPromotionId(Long promotionId) {
        try {
            RestResponsePage<ProductSearchResponseDto> page = webClient.get()
                .uri(uriBuilder -> uriBuilder
                    .path("/api/product/search")
                    .queryParam("promotionId", promotionId)
                    .queryParam("page", 100)
                    .build()
                )
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<RestResponsePage<ProductSearchResponseDto>>() {})
                .block();
            
            if (page == null || page.getContent() == null) {
                return Collections.emptyList();
            }
            
            List<Product> products = page.getContent().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
            
            return products;
        } catch (Exception e) {
            return Collections.emptyList();
        }
    }

    @Override
    public List<Product> getProductsByCriteria(List<String> categories, List<String> brands, String reference, boolean nearExpiration) {
        try {
            RestResponsePage<ProductSearchResponseDto> page = webClient.get()
                .uri(uriBuilder -> uriBuilder
                    .path("/api/product/search")
                    .queryParamIfPresent("categories", Optional.ofNullable(categories))
                    .queryParamIfPresent("brands", Optional.ofNullable(brands))
                    .queryParamIfPresent("reference", Optional.ofNullable(reference))
                    .queryParam("nearExpiration", nearExpiration)
                    .queryParam("page", 100)
                    .build()
                )
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<RestResponsePage<ProductSearchResponseDto>>() {})
                .block();
            
            if (page == null || page.getContent() == null) {
                return Collections.emptyList();
            }
            
            List<Product> products = page.getContent().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
            
            return products;
        } catch (Exception e) {
            return Collections.emptyList();
        }
    }

    @Override
    public List<Product> searchProductByRefOnly(List<String> refs){
        try {
            RestResponsePage<ProductSearchResponseDto> page = webClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/api/product/searchRefOnly")
                            .queryParam("references", refs)
                            .build()
                    )
                    .retrieve()
                    .bodyToMono(new ParameterizedTypeReference<RestResponsePage<ProductSearchResponseDto>>() {})
                    .block();


            if (page == null || page.getContent() == null) {
                return Collections.emptyList();
            }

            List<Product> products = page.getContent().stream()
                    .map(mapper::toDomain)
                    .collect(Collectors.toList());

            return products;
        } catch (Exception e) {
            return Collections.emptyList();
        }
    }
}
