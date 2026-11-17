package fr.univlille.sra1.groupeD.promotion_services.adapter.messaging.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import fr.univlille.sra1.groupeD.promotion_services.application.mapper.ProductPromotionDtoMapper;
import fr.univlille.sra1.groupeD.promotion_services.application.service.ProductPromotionService;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.ProductPromotion;
import fr.univlille.sra1.groupeD.promotion_services.application.dto.request.ProductPromotionRequestDto;
import fr.univlille.sra1.groupeD.promotion_services.adapter.messaging.dto.PromotionDeletedEvent;

@Component
public class ProductPromotionConsumer {

    private final ProductPromotionService productPromotionService;
    private final ProductPromotionDtoMapper mapper;

    public ProductPromotionConsumer(
        ProductPromotionService productPromotionService,
        ProductPromotionDtoMapper mapper
    ) {
        this.productPromotionService = productPromotionService;
        this.mapper = mapper;
    }

    @KafkaListener(topics = "promotion.product.create", groupId = "promotion-service", containerFactory = "productKafkaListenerContainerFactory")
    public void consumeCreate(ProductPromotionRequestDto dto) {
        ProductPromotion promotion = mapper.toDomain(dto);
        productPromotionService.createProductPromotion(promotion);
    }

    @KafkaListener(topics = "promotion.product.delete", groupId = "promotion-service", containerFactory = "promotionDeletedKafkaListenerContainerFactory")
    public void consumeDelete(PromotionDeletedEvent dto) {
        productPromotionService.deleteProductPromotion(dto.getPromotionId());
    }
}
