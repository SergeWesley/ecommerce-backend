package fr.univlille.sra1.groupeD.promotion_services.infra.messaging.mapper;

import org.mapstruct.Mapper;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.ProductPromotion;
import fr.univlille.sra1.groupeD.promotion_services.infra.messaging.dto.PromotionCreatedEvent;

@Mapper(componentModel = "spring")
public interface PromotionCreatedEventMapper {
    
    PromotionCreatedEvent toEvent(ProductPromotion domain);
}
