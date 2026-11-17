package fr.univlille.sra1.groupeD.promotion_services.adapter.repository.mapper;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.XPlusOneFreePromotion;
import fr.univlille.sra1.groupeD.promotion_services.adapter.repository.entity.XPlusOneFreePromotionEntity;
import org.mapstruct.Builder;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", builder = @Builder(disableBuilder = true))
public interface XPlusOneFreePromotionMapper {
    XPlusOneFreePromotion toDomain(XPlusOneFreePromotionEntity entity);
    XPlusOneFreePromotionEntity toEntity(XPlusOneFreePromotion domain);

}

