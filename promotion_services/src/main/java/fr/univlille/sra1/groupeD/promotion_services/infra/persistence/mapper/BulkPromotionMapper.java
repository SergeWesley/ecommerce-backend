package fr.univlille.sra1.groupeD.promotion_services.infra.persistence.mapper;

import org.mapstruct.Mapper;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.BulkPromotion;
import fr.univlille.sra1.groupeD.promotion_services.infra.persistence.entity.BulkPromotionEntity;

@Mapper(componentModel = "spring")
public interface BulkPromotionMapper {

    BulkPromotion toDomain(BulkPromotionEntity entity);
    BulkPromotionEntity toEntity(BulkPromotion domain);
}
