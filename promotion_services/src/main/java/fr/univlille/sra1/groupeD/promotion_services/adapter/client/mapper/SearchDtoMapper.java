package fr.univlille.sra1.groupeD.promotion_services.adapter.client.mapper;

import org.mapstruct.Mapper;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Product;
import fr.univlille.sra1.groupeD.promotion_services.adapter.client.dto.ProductSearchResponseDto;

@Mapper(componentModel = "spring")
public interface SearchDtoMapper {

    Product toDomain(ProductSearchResponseDto dto);
}
