package fr.univlille.sra1.groupeD.promotion_services.infra.messaging.mapper;

import java.math.BigDecimal;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.ProductPromotion;
import fr.univlille.sra1.groupeD.promotion_services.infra.messaging.dto.PromotionCreatedEvent;

@Mapper(componentModel = "spring")
public interface PromotionCreatedEventMapper {
    
    @Mapping(source = "id", target = "promotionId")
    @Mapping(source = "discountPercentage", target = "discountPercentage", qualifiedByName = "zeroToNull")
    @Mapping(source = "discountValue", target = "discountValue", qualifiedByName = "zeroToNull")
    PromotionCreatedEvent toEvent(ProductPromotion domain);

    @Named("zeroToNull")
    default BigDecimal zeroToNull(BigDecimal value) {
        if (value != null && BigDecimal.ZERO.compareTo(value) == 0) {
            return null;
        }
        return value;
    }
}
