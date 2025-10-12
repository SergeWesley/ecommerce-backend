package fr.univlille.sra1.groupeD.promotion_services.application.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.ProductPromotion;
import fr.univlille.sra1.groupeD.promotion_services.infra.dto.request.ProductPromotionRequestDto;

@Mapper(componentModel = "spring")
public interface ProductPromotionDtoMapper {

    @Mapping(source = "referenceProduit", target = "productId")
    @Mapping(source = "dateDebut", target = "startDate")
    @Mapping(source = "dateFin", target = "endDate")
    @Mapping(source = "reductionPourcentage", target = "discountPercentage")
    @Mapping(source = "reductionValeur", target = "discountValue")
    ProductPromotion toDomain(ProductPromotionRequestDto dto);
}
