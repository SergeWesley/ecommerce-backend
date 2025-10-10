package fr.univlille.sra1.groupeD.promotion_services.infra.messaging;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import fr.univlille.sra1.groupeD.promotion_services.domain.model.ProductPromotion;
import fr.univlille.sra1.groupeD.promotion_services.domain.port.PromotionEventPublisherPort;

@Component
public class PromotionEventPublisherAdapter implements PromotionEventPublisherPort {

    private final KafkaTemplate<String, ProductPromotion> kafkaTemplate;
    private final String topic = "promotion-created";

    public PromotionEventPublisherAdapter(KafkaTemplate<String, ProductPromotion> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void publishPromotionCreated(ProductPromotion promotion) {
        kafkaTemplate.send(topic, promotion);
    }
    
}
