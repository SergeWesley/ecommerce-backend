package fr.univlille.sra1.groupeD.promotion_services.infra.persistence.mapper;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.XforYAmountPromotion;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.entity.XforYAmountPromotionEntity;
import org.mapstruct.Builder;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", builder = @Builder(disableBuilder = true))
public interface XforYAmountPromotionMapper {
    XforYAmountPromotion toDomain(XforYAmountPromotionEntity entity);
    XforYAmountPromotionEntity toEntity(XforYAmountPromotion domain);

}

