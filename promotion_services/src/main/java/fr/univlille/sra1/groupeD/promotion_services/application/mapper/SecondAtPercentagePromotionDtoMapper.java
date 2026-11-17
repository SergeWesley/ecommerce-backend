package fr.univlille.sra1.groupeD.promotion_services.application.mapper;

import org.mapstruct.Builder;
import org.mapstruct.Mapper;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.SecondAtPercentagePromotion;
import fr.univlille.sra1.groupeD.promotion_services.application.dto.request.SecondAtPercentagePromotionRequestDto;

@Mapper(componentModel = "spring", builder = @Builder(disableBuilder = true))
public interface SecondAtPercentagePromotionDtoMapper {

    SecondAtPercentagePromotion toDomain(SecondAtPercentagePromotionRequestDto dto);
    
}
