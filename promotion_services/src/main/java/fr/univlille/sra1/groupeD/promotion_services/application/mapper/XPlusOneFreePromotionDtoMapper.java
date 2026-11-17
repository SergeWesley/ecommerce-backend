package fr.univlille.sra1.groupeD.promotion_services.application.mapper;

import org.mapstruct.Mapper;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.XPlusOneFreePromotion;
import fr.univlille.sra1.groupeD.promotion_services.application.dto.request.XPlusOneFreeRequestPromotionDto;

@Mapper(componentModel = "spring")
public interface XPlusOneFreePromotionDtoMapper {

    XPlusOneFreePromotion toDomain(XPlusOneFreeRequestPromotionDto dto);
    
}
