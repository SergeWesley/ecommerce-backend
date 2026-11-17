package fr.univlille.sra1.groupeD.promotion_services.adapter.messaging.producer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.Promotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.PromotionEventPublisherPort;
import fr.univlille.sra1.groupeD.promotion_services.adapter.messaging.dto.PromotionCreatedEvent;
import fr.univlille.sra1.groupeD.promotion_services.adapter.messaging.dto.PromotionDeletedEvent;
import fr.univlille.sra1.groupeD.promotion_services.adapter.messaging.mapper.PromotionCreatedEventMapper;

@Component
public class PromotionEventPublisherAdapter implements PromotionEventPublisherPort {

    private final KafkaTemplate<String, PromotionCreatedEvent> kafkaTemplateCreated;
    private final KafkaTemplate<String, PromotionDeletedEvent> kafkaTemplateDeleted;

    @Autowired
    private PromotionCreatedEventMapper mapper;

    private final String createdTopic = "promotion-created";
    private final String deletedTopic = "promotion-deleted";

    public PromotionEventPublisherAdapter(
        KafkaTemplate<String, PromotionCreatedEvent> kafkaTemplateCreated,
        KafkaTemplate<String, PromotionDeletedEvent> kafkaTemplateDeleted
    ) {
        this.kafkaTemplateCreated = kafkaTemplateCreated;
        this.kafkaTemplateDeleted = kafkaTemplateDeleted;
    }

    @Override
    public void publishPromotionCreated(Promotion promotion) {
        PromotionCreatedEvent event = mapper.toEvent(promotion);
        kafkaTemplateCreated.send(createdTopic, event);
    }

    @Override
    public void publishPromotionDeleted(Promotion promotion) {
        PromotionDeletedEvent event = new PromotionDeletedEvent(promotion.getId());
        kafkaTemplateDeleted.send(deletedTopic, event);
    }
}
