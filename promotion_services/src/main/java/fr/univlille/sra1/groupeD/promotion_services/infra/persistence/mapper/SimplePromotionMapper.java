package fr.univlille.sra1.groupeD.promotion_services.infra.persistence.mapper;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.marketing.SimplePromotion;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.entity.SimplePromotionEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SimplePromotionMapper {

    SimplePromotion toDomain(SimplePromotionEntity entity);
    SimplePromotionEntity toEntity(SimplePromotion domain);
}
