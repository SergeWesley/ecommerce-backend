package fr.univlille.sra1.groupeD.promotion_services.infra.messaging.adapter.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import fr.univlille.sra1.groupeD.promotion_services.application.mapper.SimplePromotionDtoMapper;
import fr.univlille.sra1.groupeD.promotion_services.application.service.SimplePromotionService;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.marketing.SimplePromotion;
import fr.univlille.sra1.groupeD.promotion_services.infra.dto.request.SimplePromotionDto;

@Component
public class SimplePromotionConsumer {

    private final SimplePromotionService simplePromotionService;
    private final SimplePromotionDtoMapper simplePromotionMapper;

    public SimplePromotionConsumer(
        SimplePromotionService simplePromotionService,
        SimplePromotionDtoMapper simplePromotionMapper
    ) {
        this.simplePromotionService = simplePromotionService;
        this.simplePromotionMapper = simplePromotionMapper;
    }

    @KafkaListener(topics = "promotion.simple.create", groupId = "promotion-service", containerFactory = "simplePromotionKafkaListenerContainerFactory")
    public void consumeCreate(SimplePromotionDto dto) {
        SimplePromotion promotion = simplePromotionMapper.toDomain(dto);
        simplePromotionService.createSimplePromotion(promotion);
    }
}
