package fr.univlille.sra1.groupeD.promotion_services.application.mapper;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.SimplePromotion;
import fr.univlille.sra1.groupeD.promotion_services.application.dto.request.SimplePromotionDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SimplePromotionDtoMapper {

    SimplePromotion toDomain(SimplePromotionDto dto);
}
