package fr.univlille.sra1.groupeD.promotion_services.application.mapper;

import org.mapstruct.Mapper;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.SecondAtPercentagePromotion;
import fr.univlille.sra1.groupeD.promotion_services.infra.dto.request.SecondAtPercentagePromotionRequestDto;

@Mapper(componentModel = "spring")
public interface SecondAtPercentagePromotionDtoMapper {

    SecondAtPercentagePromotion toDomain(SecondAtPercentagePromotionRequestDto dto);
    
}
