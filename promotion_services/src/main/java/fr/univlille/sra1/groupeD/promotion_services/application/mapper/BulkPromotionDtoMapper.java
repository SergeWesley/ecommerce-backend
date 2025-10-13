package fr.univlille.sra1.groupeD.promotion_services.application.mapper;

import org.mapstruct.Mapper;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.BulkPromotion;
import fr.univlille.sra1.groupeD.promotion_services.infra.dto.request.BulkPromotionRequestDto;

@Mapper(componentModel = "spring")
public interface BulkPromotionDtoMapper {

    BulkPromotion toDomain(BulkPromotionRequestDto dto);
}
