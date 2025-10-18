package fr.univlille.sra1.groupeD.promotion_services.infra.messaging.adapter.producer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.ProductPromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.model.Promotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.PromotionEventPublisherPort;
import fr.univlille.sra1.groupeD.promotion_services.infra.messaging.dto.PromotionCreatedEvent;
import fr.univlille.sra1.groupeD.promotion_services.infra.messaging.mapper.PromotionCreatedEventMapper;

@Component
public class PromotionEventPublisherAdapter implements PromotionEventPublisherPort {

    private final KafkaTemplate<String, PromotionCreatedEvent> kafkaTemplate;

    @Autowired
    private PromotionCreatedEventMapper mapper;

    private final String topic = "promotion-created";

    public PromotionEventPublisherAdapter(KafkaTemplate<String, PromotionCreatedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void publishPromotionCreated(Promotion promotion) {
        PromotionCreatedEvent event = mapper.toEvent(promotion);
        kafkaTemplate.send(topic, event);
    }
}
