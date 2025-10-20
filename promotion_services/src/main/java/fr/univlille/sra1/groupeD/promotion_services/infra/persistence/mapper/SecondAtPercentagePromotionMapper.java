package fr.univlille.sra1.groupeD.promotion_services.infra.persistence.mapper;

import org.mapstruct.Mapper;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.SecondAtPercentagePromotion;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.entity.SecondAtPercentagePromotionEntity;

@Mapper(componentModel = "spring")
public interface SecondAtPercentagePromotionMapper {

    SecondAtPercentagePromotion toDomain(SecondAtPercentagePromotionEntity entity);
    SecondAtPercentagePromotionEntity toEntity(SecondAtPercentagePromotion domain);
    
}