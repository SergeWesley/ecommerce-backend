package fr.univlille.sra1.groupeD.promotion_services.infra.client.mapper;

import org.mapstruct.Mapper;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Product;
import fr.univlille.sra1.groupeD.promotion_services.infra.client.dto.ProductSearchResponseDto;
import fr.univlille.sra1.groupeD.promotion_services.infra.dto.response.ProductResponseDto;

@Mapper(componentModel = "spring")
public interface SearchDtoMapper {

    Product toDomain(ProductSearchResponseDto dto);
    Product toDomain(ProductResponseDto dto);

    ProductResponseDto toDto(Product domain);
}
