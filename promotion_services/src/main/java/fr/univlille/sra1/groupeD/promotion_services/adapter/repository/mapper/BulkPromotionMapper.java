package fr.univlille.sra1.groupeD.promotion_services.adapter.repository.mapper;

import org.mapstruct.Mapper;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.BulkPromotion;
import fr.univlille.sra1.groupeD.promotion_services.adapter.repository.entity.BulkPromotionEntity;

@Mapper(componentModel = "spring")
public interface BulkPromotionMapper {

    BulkPromotion toDomain(BulkPromotionEntity entity);
    BulkPromotionEntity toEntity(BulkPromotion domain);
}
