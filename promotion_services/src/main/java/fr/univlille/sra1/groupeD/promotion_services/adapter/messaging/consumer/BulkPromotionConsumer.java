package fr.univlille.sra1.groupeD.promotion_services.adapter.messaging.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import fr.univlille.sra1.groupeD.promotion_services.application.mapper.BulkPromotionDtoMapper;
import fr.univlille.sra1.groupeD.promotion_services.application.service.BulkPromotionService;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.BulkPromotion;
import fr.univlille.sra1.groupeD.promotion_services.application.dto.request.BulkPromotionRequestDto;
import fr.univlille.sra1.groupeD.promotion_services.adapter.messaging.dto.PromotionDeletedEvent;

@Component
public class BulkPromotionConsumer {

    private final BulkPromotionService bulkPromotionService;
    private final BulkPromotionDtoMapper mapper;

    public BulkPromotionConsumer(
        BulkPromotionService bulkPromotionService, 
        BulkPromotionDtoMapper mapper
    ) {
        this.bulkPromotionService = bulkPromotionService;
        this.mapper = mapper;
    }

    @KafkaListener(topics = "promotion.bulk.create", groupId = "promotion-service", containerFactory = "bulkKafkaListenerContainerFactory")
    public void consumeCreate(BulkPromotionRequestDto dto) {
        BulkPromotion promotion = mapper.toDomain(dto);
        bulkPromotionService.createBulkPromotion(promotion);
    }

    @KafkaListener(topics = "promotion.bulk.delete", groupId = "promotion-service", containerFactory = "promotionDeletedKafkaListenerContainerFactory")
    public void consumeDelete(PromotionDeletedEvent dto) {
        bulkPromotionService.deleteBulkPromotion(dto.getPromotionId());
    }
}
