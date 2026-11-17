package fr.univlille.sra1.groupeD.promotion_services.adapter.repository.mapper;

import org.mapstruct.Mapper;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.ProductPromotion;
import fr.univlille.sra1.groupeD.promotion_services.adapter.repository.entity.ProductPromotionEntity;

@Mapper(componentModel = "spring")
public interface ProductPromotionMapper {

    ProductPromotion toDomain(ProductPromotionEntity entity);
    ProductPromotionEntity toEntity(ProductPromotion domain);
}
