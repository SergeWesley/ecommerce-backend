package fr.univlille.sra1.groupeD.promotion_services.infra.persistence.mapper;

import org.mapstruct.Mapper;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.AdvancedPromotion;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.entity.AdvancedPromotionEntity;

@Mapper(componentModel = "spring")
public interface AdvancedPromotionMapper {

    AdvancedPromotion toDomain(AdvancedPromotionEntity entity);
    AdvancedPromotionEntity toEntity(AdvancedPromotion domain);
}
