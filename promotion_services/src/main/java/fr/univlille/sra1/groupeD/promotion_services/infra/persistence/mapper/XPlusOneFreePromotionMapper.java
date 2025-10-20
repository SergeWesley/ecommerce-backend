package fr.univlille.sra1.groupeD.promotion_services.infra.persistence.mapper;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.ProductPromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.XPlusOneFreePromotion;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.entity.ProductPromotionEntity;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.entity.XPlusOneFreePromotionEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface XPlusOneFreePromotionMapper {
    XPlusOneFreePromotion toDomain(XPlusOneFreePromotionEntity entity);
    XPlusOneFreePromotionEntity toEntity(XPlusOneFreePromotion domain);

}

