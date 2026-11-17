package fr.univlille.sra1.groupeD.promotion_services.adapter.repository.mapper;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.SimplePromotion;
import fr.univlille.sra1.groupeD.promotion_services.adapter.repository.entity.SimplePromotionEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SimplePromotionMapper {

    SimplePromotion toDomain(SimplePromotionEntity entity);
    SimplePromotionEntity toEntity(SimplePromotion domain);
}
