package fr.univlille.sra1.groupeD.promotion_services.application.mapper;

import org.mapstruct.Mapper;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.AdvancedPromotion;
import fr.univlille.sra1.groupeD.promotion_services.infra.dto.request.AdvancedPromotionRequestDto;

@Mapper(componentModel = "spring")
public interface AdvancedPromotionDtoMapper {

    AdvancedPromotion toDomain(AdvancedPromotionRequestDto dto);
    
}
