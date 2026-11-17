package fr.univlille.sra1.groupeD.promotion_services.application.mapper;

import org.mapstruct.Mapper;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.ProductPromotion;
import fr.univlille.sra1.groupeD.promotion_services.application.dto.request.ProductPromotionRequestDto;

@Mapper(componentModel = "spring")
public interface ProductPromotionDtoMapper {
    
    ProductPromotion toDomain(ProductPromotionRequestDto dto);
}
