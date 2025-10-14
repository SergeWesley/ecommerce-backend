package fr.univlille.sra1.groupeD.promotion_services.application.mapper;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.ProductPromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.marketing.SimplePromotion;
import fr.univlille.sra1.groupeD.promotion_services.infra.dto.request.ProductPromotionRequestDto;
import fr.univlille.sra1.groupeD.promotion_services.infra.dto.request.SimplePromotionDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface SimplePromotionDtoMapper {

    SimplePromotion toDomain(SimplePromotionDto dto);
}
